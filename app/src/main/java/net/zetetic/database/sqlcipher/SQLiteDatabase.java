package net.zetetic.database.sqlcipher;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.Looper;
import android.text.TextUtils;
import android.util.EventLog;
import android.util.Log;
import android.util.Pair;
import android.util.Printer;
import com.tapjoy.TJAdUnitConstants;
import f6.d;
import f6.e;
import f6.h;
import java.io.File;
import java.io.FileFilter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.DefaultDatabaseErrorHandler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteDatabase extends SQLiteClosable implements e {
    public static final int CONFLICT_ABORT = 2;
    public static final int CONFLICT_FAIL = 3;
    public static final int CONFLICT_IGNORE = 4;
    public static final int CONFLICT_NONE = 0;
    public static final int CONFLICT_REPLACE = 5;
    public static final int CONFLICT_ROLLBACK = 1;
    public static final int CREATE_IF_NECESSARY = 268435456;
    public static final int ENABLE_WRITE_AHEAD_LOGGING = 536870912;
    public static final int MAX_SQL_CACHE_SIZE = 100;
    public static final int NO_LOCALIZED_COLLATORS = 16;
    public static final int OPEN_READONLY = 1;
    public static final int OPEN_READWRITE = 0;
    public static final int SQLITE_MAX_LIKE_PATTERN_LENGTH = 50000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static WeakHashMap f33853j = new WeakHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f33854k = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CursorFactory f33856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DatabaseErrorHandler f33857d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SQLiteDatabaseConfiguration f33860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SQLiteConnectionPool f33861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33862i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f33855b = new ThreadLocal<SQLiteSession>() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.1
        @Override // java.lang.ThreadLocal
        public SQLiteSession initialValue() {
            return SQLiteDatabase.this.d();
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f33858e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CloseGuard f33859f = CloseGuard.get();

    public interface CursorFactory {
        Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery);
    }

    public interface CustomFunction {
        void callback(String[] strArr);
    }

    public SQLiteDatabase(String str, byte[] bArr, int i10, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        this.f33856c = cursorFactory;
        this.f33857d = databaseErrorHandler == null ? new DefaultDatabaseErrorHandler() : databaseErrorHandler;
        this.f33860g = new SQLiteDatabaseConfiguration(str, i10, bArr, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase create(CursorFactory cursorFactory) {
        return openDatabase(SQLiteDatabaseConfiguration.MEMORY_DB_PATH, cursorFactory, CREATE_IF_NECESSARY);
    }

    public static boolean deleteDatabase(File file) {
        if (file == null) {
            throw new IllegalArgumentException("file must not be null");
        }
        boolean zDelete = file.delete() | new File(file.getPath() + "-journal").delete() | new File(file.getPath() + "-shm").delete() | new File(file.getPath() + "-wal").delete();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            final String str = file.getName() + "-mj";
            File[] fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.4
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().startsWith(str);
                }
            });
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    zDelete |= file2.delete();
                }
            }
        }
        return zDelete;
    }

    public static String findEditTable(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalStateException("Invalid tables");
        }
        int iIndexOf = str.indexOf(32);
        int iIndexOf2 = str.indexOf(44);
        return (iIndexOf <= 0 || (iIndexOf >= iIndexOf2 && iIndexOf2 >= 0)) ? iIndexOf2 > 0 ? (iIndexOf2 < iIndexOf || iIndexOf < 0) ? str.substring(0, iIndexOf2) : str : str : str.substring(0, iIndexOf);
    }

    public static void g(Printer printer, boolean z10) {
        Iterator it = i().iterator();
        while (it.hasNext()) {
            ((SQLiteDatabase) it.next()).f(printer, z10);
        }
    }

    public static boolean hasCodec() {
        return SQLiteConnection.hasCodec();
    }

    public static ArrayList i() {
        ArrayList arrayList = new ArrayList();
        synchronized (f33853j) {
            arrayList.addAll(f33853j.keySet());
        }
        return arrayList;
    }

    public static byte[] j(String str) {
        return (str == null || str.length() == 0) ? new byte[0] : str.getBytes(Charset.forName("UTF-8"));
    }

    public static ArrayList k() {
        ArrayList arrayList = new ArrayList();
        Iterator it = i().iterator();
        while (it.hasNext()) {
            ((SQLiteDatabase) it.next()).b(arrayList);
        }
        return arrayList;
    }

    public static boolean o() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null && looperMyLooper == Looper.getMainLooper();
    }

    public static SQLiteDatabase openDatabase(String str, CursorFactory cursorFactory, int i10) {
        return openDatabase(str, cursorFactory, i10, null);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, CursorFactory cursorFactory) {
        return openOrCreateDatabase(file.getPath(), cursorFactory);
    }

    public static int releaseMemory() {
        return SQLiteGlobal.releaseMemory();
    }

    public final void a(SQLiteTransactionListener sQLiteTransactionListener, boolean z10) {
        acquireReference();
        try {
            n().beginTransaction(z10 ? 2 : 1, sQLiteTransactionListener, m(false), null);
        } finally {
            releaseReference();
        }
    }

    public void addCustomFunction(String str, int i10, CustomFunction customFunction) {
        SQLiteCustomFunction sQLiteCustomFunction = new SQLiteCustomFunction(str, i10, customFunction);
        synchronized (this.f33858e) {
            try {
                s();
                this.f33860g.customFunctions.add(sQLiteCustomFunction);
                try {
                    this.f33861h.reconfigure(this.f33860g);
                } catch (RuntimeException e10) {
                    this.f33860g.customFunctions.remove(sQLiteCustomFunction);
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(ArrayList arrayList) {
        synchronized (this.f33858e) {
            try {
                SQLiteConnectionPool sQLiteConnectionPool = this.f33861h;
                if (sQLiteConnectionPool != null) {
                    sQLiteConnectionPool.collectDbStats(arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f6.e
    public void beginTransaction() {
        a(null, true);
    }

    @Override // f6.e
    public void beginTransactionNonExclusive() {
        a(null, false);
    }

    @Override // f6.e
    public void beginTransactionWithListener(final android.database.sqlite.SQLiteTransactionListener sQLiteTransactionListener) {
        a(new SQLiteTransactionListener() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.2
            @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
            public void onBegin() {
                sQLiteTransactionListener.onBegin();
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
            public void onCommit() {
                sQLiteTransactionListener.onCommit();
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
            public void onRollback() {
                sQLiteTransactionListener.onRollback();
            }
        }, true);
    }

    @Override // f6.e
    public void beginTransactionWithListenerNonExclusive(final android.database.sqlite.SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransactionWithListenerNonExclusive(new SQLiteTransactionListener() { // from class: net.zetetic.database.sqlcipher.SQLiteDatabase.3
            @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
            public void onBegin() {
                sQLiteTransactionListener.onBegin();
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
            public void onCommit() {
                sQLiteTransactionListener.onCommit();
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteTransactionListener
            public void onRollback() {
                sQLiteTransactionListener.onRollback();
            }
        });
    }

    public void changePassword(String str) {
        changePassword(j(str));
    }

    public SQLiteSession d() {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.f33858e) {
            s();
            sQLiteConnectionPool = this.f33861h;
        }
        return new SQLiteSession(sQLiteConnectionPool);
    }

    @Override // f6.e
    public int delete(String str, String str2, Object[] objArr) {
        String[] strArr = new String[objArr.length];
        for (int i10 = 0; i10 < objArr.length; i10++) {
            strArr[i10] = objArr[i10].toString();
        }
        return delete(str, str2, strArr);
    }

    @Override // f6.e
    public void disableWriteAheadLogging() {
        synchronized (this.f33858e) {
            try {
                s();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                int i10 = sQLiteDatabaseConfiguration.openFlags;
                if ((i10 & ENABLE_WRITE_AHEAD_LOGGING) == 0) {
                    return;
                }
                sQLiteDatabaseConfiguration.openFlags = i10 & (-536870913);
                try {
                    this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e10) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.f33860g;
                    sQLiteDatabaseConfiguration2.openFlags = 536870912 | sQLiteDatabaseConfiguration2.openFlags;
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(boolean z10) {
        SQLiteConnectionPool sQLiteConnectionPool;
        synchronized (this.f33858e) {
            try {
                CloseGuard closeGuard = this.f33859f;
                if (closeGuard != null) {
                    if (z10) {
                        closeGuard.warnIfOpen();
                    }
                    this.f33859f.close();
                }
                sQLiteConnectionPool = this.f33861h;
                this.f33861h = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return;
        }
        synchronized (f33853j) {
            f33853j.remove(this);
        }
        if (sQLiteConnectionPool != null) {
            sQLiteConnectionPool.close();
        }
    }

    public void enableLocalizedCollators() {
        this.f33861h.enableLocalizedCollators();
    }

    @Override // f6.e
    public boolean enableWriteAheadLogging() {
        synchronized (this.f33858e) {
            try {
                s();
                if ((this.f33860g.openFlags & ENABLE_WRITE_AHEAD_LOGGING) != 0) {
                    return true;
                }
                if (p()) {
                    return false;
                }
                if (this.f33860g.isInMemoryDb()) {
                    Log.i("SQLiteDatabase", "can't enable WAL for memory databases.");
                    return false;
                }
                if (this.f33862i) {
                    if (Log.isLoggable("SQLiteDatabase", 3)) {
                        String str = this.f33860g.label;
                    }
                    return false;
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                sQLiteDatabaseConfiguration.openFlags = 536870912 | sQLiteDatabaseConfiguration.openFlags;
                try {
                    this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                    return true;
                } catch (RuntimeException e10) {
                    this.f33860g.openFlags &= -536870913;
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f6.e
    public void endTransaction() {
        acquireReference();
        try {
            n().endTransaction(null);
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public /* bridge */ /* synthetic */ void execPerConnectionSQL(@NotNull String str, @SuppressLint({"ArrayReturn"}) Object[] objArr) {
        d.a(this, str, objArr);
    }

    @Override // f6.e
    public void execSQL(String str) throws SQLException {
        h(str, null);
    }

    public final void f(Printer printer, boolean z10) {
        synchronized (this.f33858e) {
            try {
                if (this.f33861h != null) {
                    printer.println("");
                    this.f33861h.dump(printer, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void finalize() throws Throwable {
        try {
            e(true);
        } finally {
            super.finalize();
        }
    }

    @Override // f6.e
    public List<Pair<String, String>> getAttachedDbs() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f33858e) {
            try {
                Cursor cursorRawQuery = null;
                if (this.f33861h == null) {
                    return null;
                }
                if (!this.f33862i) {
                    arrayList.add(new Pair("main", this.f33860g.path));
                    return arrayList;
                }
                acquireReference();
                try {
                    try {
                        cursorRawQuery = rawQuery("pragma database_list;", (String[]) null);
                        while (cursorRawQuery.moveToNext()) {
                            arrayList.add(new Pair(cursorRawQuery.getString(1), cursorRawQuery.getString(2)));
                        }
                        cursorRawQuery.close();
                        return arrayList;
                    } catch (Throwable th2) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th2;
                    }
                } finally {
                    releaseReference();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // f6.e
    public long getMaximumSize() {
        return DatabaseUtils.longForQuery(this, "PRAGMA max_page_count;", null) * getPageSize();
    }

    @Override // f6.e
    public long getPageSize() {
        return DatabaseUtils.longForQuery(this, "PRAGMA page_size;", null);
    }

    @Override // f6.e
    public final String getPath() {
        String str;
        synchronized (this.f33858e) {
            str = this.f33860g.path;
        }
        return str;
    }

    @Deprecated
    public Map<String, String> getSyncedTables() {
        return new HashMap(0);
    }

    @Override // f6.e
    public int getVersion() {
        return Long.valueOf(DatabaseUtils.longForQuery(this, "PRAGMA user_version;", null)).intValue();
    }

    public final int h(String str, Object[] objArr) {
        boolean z10;
        acquireReference();
        try {
            if (DatabaseUtils.getSqlStatementType(str) == 3) {
                synchronized (this.f33858e) {
                    try {
                        if (this.f33862i) {
                            z10 = false;
                        } else {
                            z10 = true;
                            this.f33862i = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z10) {
                    disableWriteAheadLogging();
                }
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, str, objArr);
            try {
                return sQLiteStatement.executeUpdateDelete();
            } finally {
                sQLiteStatement.close();
            }
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public boolean inTransaction() {
        acquireReference();
        try {
            return n().hasTransaction();
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public long insert(String str, int i10, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, null, contentValues, i10);
    }

    public long insertOrThrow(String str, String str2, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, str2, contentValues, 0);
    }

    public long insertWithOnConflict(String str, String str2, ContentValues contentValues, int i10) {
        Object[] objArr;
        acquireReference();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("INSERT");
            sb2.append(f33854k[i10]);
            sb2.append(" INTO ");
            sb2.append(str);
            sb2.append('(');
            int i11 = 0;
            int size = (contentValues == null || contentValues.size() <= 0) ? 0 : contentValues.size();
            if (size > 0) {
                objArr = new Object[size];
                int i12 = 0;
                for (String str3 : contentValues.keySet()) {
                    sb2.append(i12 > 0 ? "," : "");
                    sb2.append(str3);
                    objArr[i12] = contentValues.get(str3);
                    i12++;
                }
                sb2.append(')');
                sb2.append(" VALUES (");
                while (i11 < size) {
                    sb2.append(i11 > 0 ? ",?" : "?");
                    i11++;
                }
            } else {
                sb2.append(str2 + ") VALUES (NULL");
                objArr = null;
            }
            sb2.append(')');
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, sb2.toString(), objArr);
            try {
                long jExecuteInsert = sQLiteStatement.executeInsert();
                releaseReference();
                return jExecuteInsert;
            } finally {
                sQLiteStatement.close();
            }
        } catch (Throwable th2) {
            releaseReference();
            throw th2;
        }
    }

    @Override // f6.e
    public boolean isDatabaseIntegrityOk() {
        List<Pair<String, String>> arrayList;
        acquireReference();
        try {
            try {
                arrayList = getAttachedDbs();
            } catch (SQLiteException unused) {
                arrayList = new ArrayList<>();
                arrayList.add(new Pair<>("main", getPath()));
            }
            if (arrayList == null) {
                throw new IllegalStateException("databaselist for: " + getPath() + " couldn't be retrieved. probably because the database is closed");
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Pair<String, String> pair = arrayList.get(i10);
                SQLiteStatement sQLiteStatementCompileStatement = null;
                try {
                    sQLiteStatementCompileStatement = compileStatement("PRAGMA " + ((String) pair.first) + ".integrity_check(1);");
                    String strSimpleQueryForString = sQLiteStatementCompileStatement.simpleQueryForString();
                    if (!strSimpleQueryForString.equalsIgnoreCase("ok")) {
                        Log.e("SQLiteDatabase", "PRAGMA integrity_check on " + ((String) pair.second) + " returned: " + strSimpleQueryForString);
                        sQLiteStatementCompileStatement.close();
                        return false;
                    }
                    sQLiteStatementCompileStatement.close();
                } catch (Throwable th2) {
                    if (sQLiteStatementCompileStatement != null) {
                        sQLiteStatementCompileStatement.close();
                    }
                    throw th2;
                }
            }
            releaseReference();
            return true;
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public boolean isDbLockedByCurrentThread() {
        acquireReference();
        try {
            return n().hasConnection();
        } finally {
            releaseReference();
        }
    }

    @Deprecated
    public boolean isDbLockedByOtherThreads() {
        return false;
    }

    @Override // f6.e
    public /* bridge */ /* synthetic */ boolean isExecPerConnectionSQLSupported() {
        return d.b(this);
    }

    public boolean isInMemoryDatabase() {
        boolean zIsInMemoryDb;
        synchronized (this.f33858e) {
            zIsInMemoryDb = this.f33860g.isInMemoryDb();
        }
        return zIsInMemoryDb;
    }

    @Override // f6.e
    public boolean isOpen() {
        boolean z10;
        synchronized (this.f33858e) {
            z10 = this.f33861h != null;
        }
        return z10;
    }

    @Override // f6.e
    public boolean isReadOnly() {
        boolean zP;
        synchronized (this.f33858e) {
            zP = p();
        }
        return zP;
    }

    @Override // f6.e
    public boolean isWriteAheadLoggingEnabled() {
        boolean z10;
        synchronized (this.f33858e) {
            s();
            z10 = (this.f33860g.openFlags & ENABLE_WRITE_AHEAD_LOGGING) != 0;
        }
        return z10;
    }

    public String l() {
        String str;
        synchronized (this.f33858e) {
            str = this.f33860g.label;
        }
        return str;
    }

    public int m(boolean z10) {
        int i10 = z10 ? 1 : 2;
        return o() ? i10 | 4 : i10;
    }

    @Deprecated
    public void markTableSyncable(String str, String str2) {
    }

    public SQLiteSession n() {
        return (SQLiteSession) this.f33855b.get();
    }

    @Override // f6.e
    public boolean needUpgrade(int i10) {
        return i10 > getVersion();
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    public void onAllReferencesReleased() {
        e(false);
    }

    public void onCorruption() {
        EventLog.writeEvent(75004, l());
        this.f33857d.onCorruption(this);
    }

    public final boolean p() {
        return (this.f33860g.openFlags & 1) == 1;
    }

    public final void q() {
        try {
            try {
                r();
            } catch (SQLiteDatabaseCorruptException unused) {
                onCorruption();
                r();
            }
        } catch (SQLiteException e10) {
            Log.e("SQLiteDatabase", "Failed to open database '" + l() + "'.", e10);
            close();
            throw e10;
        }
    }

    @Override // f6.e
    public Cursor query(String str) {
        return rawQuery(str, new Object[0]);
    }

    public Cursor queryWithFactory(CursorFactory cursorFactory, boolean z10, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return queryWithFactory(cursorFactory, z10, str, strArr, str2, strArr2, str3, str4, str5, str6, null);
    }

    public final void r() {
        synchronized (this.f33858e) {
            this.f33861h = SQLiteConnectionPool.open(this.f33860g);
            this.f33859f.open(TJAdUnitConstants.String.CLOSE);
        }
        synchronized (f33853j) {
            f33853j.put(this, null);
        }
    }

    public void rawExecSQL(String str, Object... objArr) throws SQLException {
        acquireReference();
        try {
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, str, objArr);
            try {
                sQLiteStatement.executeRaw();
            } finally {
                sQLiteStatement.close();
            }
        } finally {
            releaseReference();
        }
    }

    public Cursor rawQuery(String str, String[] strArr) {
        return rawQueryWithFactory(null, str, strArr, null, null);
    }

    public Cursor rawQueryWithFactory(CursorFactory cursorFactory, String str, String[] strArr, String str2) {
        return rawQueryWithFactory(cursorFactory, str, strArr, str2, null);
    }

    public void reopenReadWrite() {
        synchronized (this.f33858e) {
            try {
                s();
                if (p()) {
                    SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                    int i10 = sQLiteDatabaseConfiguration.openFlags;
                    sQLiteDatabaseConfiguration.openFlags = i10 & (-2);
                    try {
                        this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                    } catch (RuntimeException e10) {
                        this.f33860g.openFlags = i10;
                        throw e10;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long replace(String str, String str2, ContentValues contentValues) {
        try {
            return insertWithOnConflict(str, str2, contentValues, 5);
        } catch (SQLException e10) {
            Log.e("SQLiteDatabase", "Error inserting", e10);
            return -1L;
        }
    }

    public long replaceOrThrow(String str, String str2, ContentValues contentValues) throws SQLException {
        return insertWithOnConflict(str, str2, contentValues, 5);
    }

    public final void s() {
        if (this.f33861h != null) {
            return;
        }
        throw new IllegalStateException("The database '" + this.f33860g.label + "' is not open.");
    }

    @Override // f6.e
    public void setForeignKeyConstraintsEnabled(boolean z10) {
        synchronized (this.f33858e) {
            try {
                s();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                if (sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled == z10) {
                    return;
                }
                sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled = z10;
                try {
                    this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e10) {
                    this.f33860g.foreignKeyConstraintsEnabled = !z10;
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f6.e
    public void setLocale(Locale locale) {
        if (locale == null) {
            throw new IllegalArgumentException("locale must not be null.");
        }
        synchronized (this.f33858e) {
            try {
                s();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                Locale locale2 = sQLiteDatabaseConfiguration.locale;
                sQLiteDatabaseConfiguration.locale = locale;
                try {
                    this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e10) {
                    this.f33860g.locale = locale2;
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    public void setLockingEnabled(boolean z10) {
    }

    @Override // f6.e
    public void setMaxSqlCacheSize(int i10) {
        if (i10 > 100 || i10 < 0) {
            throw new IllegalStateException("expected value between 0 and 100");
        }
        synchronized (this.f33858e) {
            try {
                s();
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                int i11 = sQLiteDatabaseConfiguration.maxSqlCacheSize;
                sQLiteDatabaseConfiguration.maxSqlCacheSize = i10;
                try {
                    this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e10) {
                    this.f33860g.maxSqlCacheSize = i11;
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f6.e
    public long setMaximumSize(long j10) {
        long pageSize = getPageSize();
        long j11 = j10 / pageSize;
        if (j10 % pageSize != 0) {
            j11++;
        }
        return DatabaseUtils.longForQuery(this, "PRAGMA max_page_count = " + j11, null) * pageSize;
    }

    @Override // f6.e
    public void setPageSize(long j10) {
        execSQL("PRAGMA page_size = " + j10);
    }

    @Override // f6.e
    public void setTransactionSuccessful() {
        acquireReference();
        try {
            n().setTransactionSuccessful();
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public void setVersion(int i10) {
        execSQL("PRAGMA user_version = " + i10);
    }

    public final boolean t(boolean z10, long j10) {
        acquireReference();
        try {
            return n().yieldTransaction(j10, z10, null);
        } finally {
            releaseReference();
        }
    }

    public String toString() {
        return "SQLiteDatabase: " + getPath();
    }

    @Override // f6.e
    public int update(String str, int i10, ContentValues contentValues, String str2, Object[] objArr) {
        String[] strArr = new String[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            strArr[i11] = objArr[i11].toString();
        }
        return updateWithOnConflict(str, contentValues, str2, strArr, i10);
    }

    public int updateWithOnConflict(String str, ContentValues contentValues, String str2, String[] strArr, int i10) {
        if (contentValues == null || contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        acquireReference();
        try {
            StringBuilder sb2 = new StringBuilder(120);
            sb2.append("UPDATE ");
            sb2.append(f33854k[i10]);
            sb2.append(str);
            sb2.append(" SET ");
            int size = contentValues.size();
            int length = strArr == null ? size : strArr.length + size;
            Object[] objArr = new Object[length];
            int i11 = 0;
            for (String str3 : contentValues.keySet()) {
                sb2.append(i11 > 0 ? "," : "");
                sb2.append(str3);
                objArr[i11] = contentValues.get(str3);
                sb2.append("=?");
                i11++;
            }
            if (strArr != null) {
                for (int i12 = size; i12 < length; i12++) {
                    objArr[i12] = strArr[i12 - size];
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb2.append(" WHERE ");
                sb2.append(str2);
            }
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, sb2.toString(), objArr);
            try {
                int iExecuteUpdateDelete = sQLiteStatement.executeUpdateDelete();
                releaseReference();
                return iExecuteUpdateDelete;
            } finally {
                sQLiteStatement.close();
            }
        } catch (Throwable th2) {
            releaseReference();
            throw th2;
        }
    }

    public void validateSql(String str, CancellationSignal cancellationSignal) {
        n().prepare(str, m(true), cancellationSignal, null);
    }

    @Deprecated
    public boolean yieldIfContended() {
        return t(false, -1L);
    }

    @Override // f6.e
    public boolean yieldIfContendedSafely() {
        return t(true, -1L);
    }

    public static SQLiteDatabase openDatabase(String str, String str2, CursorFactory cursorFactory, int i10, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, j(str2), cursorFactory, i10, (DatabaseErrorHandler) null, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, CursorFactory cursorFactory) {
        return openDatabase(str, cursorFactory, CREATE_IF_NECESSARY, null);
    }

    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        a(sQLiteTransactionListener, true);
    }

    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        a(sQLiteTransactionListener, false);
    }

    public void changePassword(byte[] bArr) {
        synchronized (this.f33858e) {
            try {
                s();
                if (p()) {
                    throw new IllegalStateException("Can't change password for readonly databases.");
                }
                if (this.f33860g.isInMemoryDb()) {
                    throw new IllegalStateException("Can't change password for in-memory databases.");
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33860g;
                byte[] bArr2 = sQLiteDatabaseConfiguration.password;
                sQLiteDatabaseConfiguration.password = bArr;
                try {
                    this.f33861h.reconfigure(sQLiteDatabaseConfiguration);
                } catch (RuntimeException e10) {
                    this.f33860g.password = bArr2;
                    throw e10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f6.e
    public SQLiteStatement compileStatement(String str) throws SQLException {
        acquireReference();
        try {
            return new SQLiteStatement(this, str, null);
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public void execSQL(String str, Object[] objArr) throws SQLException {
        if (objArr == null) {
            throw new IllegalArgumentException("Empty bindArgs");
        }
        h(str, objArr);
    }

    public long insert(String str, String str2, ContentValues contentValues) {
        try {
            return insertWithOnConflict(str, str2, contentValues, 0);
        } catch (SQLException e10) {
            Log.e("SQLiteDatabase", "Error inserting", e10);
            return -1L;
        }
    }

    @Deprecated
    public void markTableSyncable(String str, String str2, String str3) {
    }

    @Override // f6.e
    public Cursor query(String str, Object[] objArr) {
        return rawQuery(str, objArr);
    }

    public Cursor queryWithFactory(CursorFactory cursorFactory, boolean z10, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        acquireReference();
        try {
            return rawQueryWithFactory(cursorFactory, SQLiteQueryBuilder.buildQueryString(z10, str, strArr, str2, str3, str4, str5, str6), strArr2, findEditTable(str), cancellationSignal);
        } finally {
            releaseReference();
        }
    }

    public Cursor rawQuery(String str, Object... objArr) {
        acquireReference();
        try {
            return new SQLiteDirectCursorDriver(this, str, null, null).query(this.f33856c, objArr);
        } finally {
            releaseReference();
        }
    }

    public Cursor rawQueryWithFactory(CursorFactory cursorFactory, String str, String[] strArr, String str2, CancellationSignal cancellationSignal) {
        acquireReference();
        try {
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, str, str2, cancellationSignal);
            if (cursorFactory == null) {
                cursorFactory = this.f33856c;
            }
            return sQLiteDirectCursorDriver.query(cursorFactory, strArr);
        } finally {
            releaseReference();
        }
    }

    @Override // f6.e
    public boolean yieldIfContendedSafely(long j10) {
        return t(true, j10);
    }

    public static SQLiteDatabase openDatabase(String str, byte[] bArr, CursorFactory cursorFactory, int i10, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, bArr, cursorFactory, i10, (DatabaseErrorHandler) null, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler);
    }

    @Override // f6.e
    public Cursor query(h hVar) {
        return query(hVar, (CancellationSignal) null);
    }

    public static SQLiteDatabase openDatabase(String str, CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, new byte[0], cursorFactory, i10, databaseErrorHandler, (SQLiteDatabaseHook) null);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, String str, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(file.getAbsolutePath(), str, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, (SQLiteDatabaseHook) null);
    }

    @Override // f6.e
    public Cursor query(h hVar, CancellationSignal cancellationSignal) {
        acquireReference();
        try {
            String sql = hVar.getSql();
            SQLiteDirectCursorDriver sQLiteDirectCursorDriver = new SQLiteDirectCursorDriver(this, sql, "", cancellationSignal);
            SQLiteQuery sQLiteQuery = new SQLiteQuery(this, sql, cancellationSignal);
            hVar.bindTo(sQLiteQuery);
            return new SQLiteCursor(sQLiteDirectCursorDriver, "", sQLiteQuery);
        } finally {
            releaseReference();
        }
    }

    public static SQLiteDatabase openDatabase(String str, String str2, CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, j(str2), cursorFactory, i10, databaseErrorHandler, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, byte[] bArr, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(file.getAbsolutePath(), bArr, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, (SQLiteDatabaseHook) null);
    }

    public int delete(String str, String str2, String[] strArr) {
        String str3;
        acquireReference();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("DELETE FROM ");
            sb2.append(str);
            if (TextUtils.isEmpty(str2)) {
                str3 = "";
            } else {
                str3 = " WHERE " + str2;
            }
            sb2.append(str3);
            SQLiteStatement sQLiteStatement = new SQLiteStatement(this, sb2.toString(), strArr);
            try {
                int iExecuteUpdateDelete = sQLiteStatement.executeUpdateDelete();
                releaseReference();
                return iExecuteUpdateDelete;
            } finally {
                sQLiteStatement.close();
            }
        } catch (Throwable th2) {
            releaseReference();
            throw th2;
        }
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        return updateWithOnConflict(str, contentValues, str2, strArr, 0);
    }

    public static SQLiteDatabase openDatabase(String str, byte[] bArr, CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(str, bArr, i10, cursorFactory, databaseErrorHandler, sQLiteDatabaseHook);
        sQLiteDatabase.q();
        return sQLiteDatabase;
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, String str2, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, str2, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, (SQLiteDatabaseHook) null);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, byte[] bArr, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, bArr, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, (SQLiteDatabaseHook) null);
    }

    public Cursor rawQuery(String str, String[] strArr, CancellationSignal cancellationSignal) {
        return rawQueryWithFactory(null, str, strArr, null, cancellationSignal);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, String str, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(file.getAbsolutePath(), str, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(File file, byte[] bArr, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(file.getAbsolutePath(), bArr, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, String str2, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, str2, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, sQLiteDatabaseHook);
    }

    public static SQLiteDatabase openOrCreateDatabase(String str, byte[] bArr, CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook) {
        return openDatabase(str, bArr, cursorFactory, CREATE_IF_NECESSARY, databaseErrorHandler, sQLiteDatabaseHook);
    }

    public Cursor query(boolean z10, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return queryWithFactory(null, z10, str, strArr, str2, strArr2, str3, str4, str5, str6, null);
    }

    public Cursor query(boolean z10, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        return queryWithFactory(null, z10, str, strArr, str2, strArr2, str3, str4, str5, str6, cancellationSignal);
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return query(false, str, strArr, str2, strArr2, str3, str4, str5, null);
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return query(false, str, strArr, str2, strArr2, str3, str4, str5, str6);
    }
}
