package net.zetetic.database.sqlcipher;

import android.database.CursorWindow;
import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import android.util.Printer;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.AnalyticsEvents;
import com.tapjoy.TJAdUnitConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import kotlinx.serialization.json.internal.b;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.sqlcipher.SQLiteDebug;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteConnection implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f33811m = new String[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f33812n = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CloseGuard f33813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteConnectionPool f33814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SQLiteDatabaseConfiguration f33815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PreparedStatementCache f33819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PreparedStatement f33820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OperationLog f33821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f33822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f33823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33824l;

    public static final class Operation {
        public ArrayList<Object> mBindArgs;
        public int mCookie;
        public long mEndTime;
        public Exception mException;
        public boolean mFinished;
        public String mKind;
        public String mSql;
        public long mStartTime;
        public long mStartWallTime;

        public Operation() {
        }

        public final String b() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(this.mStartWallTime));
        }

        public final String c() {
            return !this.mFinished ? "running" : this.mException != null ? "failed" : AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED;
        }

        public void describe(StringBuilder sb2, boolean z10) {
            ArrayList<Object> arrayList;
            sb2.append(this.mKind);
            if (this.mFinished) {
                sb2.append(" took ");
                sb2.append(this.mEndTime - this.mStartTime);
                sb2.append("ms");
            } else {
                sb2.append(" started ");
                sb2.append(System.currentTimeMillis() - this.mStartWallTime);
                sb2.append("ms ago");
            }
            sb2.append(" - ");
            sb2.append(c());
            if (this.mSql != null) {
                sb2.append(", sql=\"");
                sb2.append(SQLiteConnection.K(this.mSql));
                sb2.append("\"");
            }
            if (z10 && (arrayList = this.mBindArgs) != null && arrayList.size() != 0) {
                sb2.append(", bindArgs=[");
                int size = this.mBindArgs.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = this.mBindArgs.get(i10);
                    if (i10 != 0) {
                        sb2.append(", ");
                    }
                    if (obj == null) {
                        sb2.append(b.NULL);
                    } else if (obj instanceof byte[]) {
                        sb2.append("<byte[]>");
                    } else if (obj instanceof String) {
                        sb2.append("\"");
                        sb2.append((String) obj);
                        sb2.append("\"");
                    } else {
                        sb2.append(obj);
                    }
                }
                sb2.append("]");
            }
            if (this.mException != null) {
                sb2.append(", exception=\"");
                sb2.append(this.mException.getMessage());
                sb2.append("\"");
            }
        }
    }

    public static final class OperationLog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Operation[] f33825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33827c;

        public OperationLog() {
            this.f33825a = new Operation[20];
        }

        public final boolean a(int i10) {
            Operation operationB = b(i10);
            if (operationB != null) {
                operationB.mEndTime = SystemClock.uptimeMillis();
                operationB.mFinished = true;
            }
            return false;
        }

        public final Operation b(int i10) {
            Operation operation = this.f33825a[i10 & 255];
            if (operation.mCookie == i10) {
                return operation;
            }
            return null;
        }

        public int beginOperation(String str, String str2, Object[] objArr) {
            int iD;
            synchronized (this.f33825a) {
                try {
                    int i10 = (this.f33826b + 1) % 20;
                    Operation operation = this.f33825a[i10];
                    if (operation == null) {
                        operation = new Operation();
                        this.f33825a[i10] = operation;
                    } else {
                        operation.mFinished = false;
                        operation.mException = null;
                        ArrayList<Object> arrayList = operation.mBindArgs;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                    }
                    operation.mStartWallTime = System.currentTimeMillis();
                    operation.mStartTime = SystemClock.uptimeMillis();
                    operation.mKind = str;
                    operation.mSql = str2;
                    if (objArr != null) {
                        ArrayList<Object> arrayList2 = operation.mBindArgs;
                        if (arrayList2 == null) {
                            operation.mBindArgs = new ArrayList<>();
                        } else {
                            arrayList2.clear();
                        }
                        for (Object obj : objArr) {
                            if (obj == null || !(obj instanceof byte[])) {
                                operation.mBindArgs.add(obj);
                            } else {
                                operation.mBindArgs.add(SQLiteConnection.f33812n);
                            }
                        }
                    }
                    iD = d(i10);
                    operation.mCookie = iD;
                    this.f33826b = i10;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iD;
        }

        public final void c(int i10, String str) {
            Operation operationB = b(i10);
            StringBuilder sb2 = new StringBuilder();
            operationB.describe(sb2, false);
            if (str != null) {
                sb2.append(", ");
                sb2.append(str);
            }
        }

        public final int d(int i10) {
            int i11 = this.f33827c;
            this.f33827c = i11 + 1;
            return i10 | (i11 << 8);
        }

        public String describeCurrentOperation() {
            synchronized (this.f33825a) {
                try {
                    Operation operation = this.f33825a[this.f33826b];
                    if (operation == null || operation.mFinished) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    operation.describe(sb2, false);
                    return sb2.toString();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void dump(Printer printer, boolean z10) {
            synchronized (this.f33825a) {
                try {
                    printer.println("  Most recently executed operations:");
                    int i10 = this.f33826b;
                    Operation operation = this.f33825a[i10];
                    if (operation != null) {
                        int i11 = 0;
                        do {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("    ");
                            sb2.append(i11);
                            sb2.append(": [");
                            sb2.append(operation.b());
                            sb2.append("] ");
                            operation.describe(sb2, z10);
                            printer.println(sb2.toString());
                            i10 = i10 > 0 ? i10 - 1 : 19;
                            i11++;
                            operation = this.f33825a[i10];
                            if (operation == null) {
                                break;
                            }
                        } while (i11 < 20);
                    } else {
                        printer.println("    <none>");
                    }
                } finally {
                }
            }
        }

        public void endOperation(int i10) {
            synchronized (this.f33825a) {
                try {
                    if (a(i10)) {
                        c(i10, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean endOperationDeferLog(int i10) {
            boolean zA;
            synchronized (this.f33825a) {
                zA = a(i10);
            }
            return zA;
        }

        public void failOperation(int i10, Exception exc) {
            synchronized (this.f33825a) {
                try {
                    Operation operationB = b(i10);
                    if (operationB != null) {
                        operationB.mException = exc;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void logOperation(int i10, String str) {
            synchronized (this.f33825a) {
                c(i10, str);
            }
        }
    }

    public static final class PreparedStatement {
        public boolean mInCache;
        public boolean mInUse;
        public int mNumParameters;
        public PreparedStatement mPoolNext;
        public boolean mReadOnly;
        public String mSql;
        public long mStatementPtr;
        public int mType;

        public PreparedStatement() {
        }
    }

    public final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i10) {
            super(i10);
        }

        public void dump(Printer printer) {
            printer.println("  Prepared statement cache:");
            Map<String, PreparedStatement> mapSnapshot = snapshot();
            if (mapSnapshot.isEmpty()) {
                printer.println("    <none>");
                return;
            }
            int i10 = 0;
            for (Map.Entry<String, PreparedStatement> entry : mapSnapshot.entrySet()) {
                PreparedStatement value = entry.getValue();
                if (value.mInCache) {
                    printer.println("    " + i10 + ": statementPtr=0x" + Long.toHexString(value.mStatementPtr) + ", numParameters=" + value.mNumParameters + ", type=" + value.mType + ", readOnly=" + value.mReadOnly + ", sql=\"" + SQLiteConnection.K(entry.getKey()) + "\"");
                }
                i10++;
            }
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z10, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            preparedStatement.mInCache = false;
            if (preparedStatement.mInUse) {
                return;
            }
            SQLiteConnection.this.q(preparedStatement);
        }
    }

    public SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i10, boolean z10) {
        CloseGuard closeGuard = CloseGuard.get();
        this.f33813a = closeGuard;
        this.f33821i = new OperationLog();
        this.f33814b = sQLiteConnectionPool;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.f33815c = sQLiteDatabaseConfiguration2;
        this.f33816d = i10;
        this.f33817e = z10;
        this.f33818f = (sQLiteDatabaseConfiguration.openFlags & 1) != 0;
        this.f33819g = new PreparedStatementCache(sQLiteDatabaseConfiguration2.maxSqlCacheSize);
        closeGuard.open(TJAdUnitConstants.String.CLOSE);
    }

    public static String K(String str) {
        return str.replaceAll("[\\s]*\\n+[\\s]*", " ");
    }

    public static String h(String str) {
        return str.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) ? "OFF" : str.equals("1") ? "NORMAL" : str.equals("2") ? "FULL" : str;
    }

    public static boolean hasCodec() {
        return nativeHasCodec();
    }

    private static native void nativeBindBlob(long j10, long j11, int i10, byte[] bArr);

    private static native void nativeBindDouble(long j10, long j11, int i10, double d10);

    private static native void nativeBindLong(long j10, long j11, int i10, long j12);

    private static native void nativeBindNull(long j10, long j11, int i10);

    private static native void nativeBindString(long j10, long j11, int i10, String str);

    private static native void nativeCancel(long j10);

    private static native void nativeClose(long j10);

    private static native void nativeExecute(long j10, long j11);

    private static native int nativeExecuteForBlobFileDescriptor(long j10, long j11);

    private static native int nativeExecuteForChangedRowCount(long j10, long j11);

    private static native long nativeExecuteForCursorWindow(long j10, long j11, CursorWindow cursorWindow, int i10, int i11, boolean z10);

    private static native long nativeExecuteForLastInsertedRowId(long j10, long j11);

    private static native long nativeExecuteForLong(long j10, long j11);

    private static native String nativeExecuteForString(long j10, long j11);

    private static native void nativeExecuteRaw(long j10, long j11);

    private static native void nativeFinalizeStatement(long j10, long j11);

    private static native int nativeGetColumnCount(long j10, long j11);

    private static native String nativeGetColumnName(long j10, long j11, int i10);

    private static native int nativeGetDbLookaside(long j10);

    private static native int nativeGetParameterCount(long j10, long j11);

    private static native boolean nativeHasCodec();

    private static native boolean nativeIsReadOnly(long j10, long j11);

    private static native int nativeKey(long j10, byte[] bArr);

    private static native long nativeOpen(String str, int i10, String str2, boolean z10, boolean z11);

    private static native long nativePrepareStatement(long j10, String str);

    private static native int nativeReKey(long j10, byte[] bArr);

    private static native void nativeRegisterCustomFunction(long j10, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterLocalizedCollators(long j10, String str);

    private static native void nativeResetCancel(long j10, boolean z10);

    private static native void nativeResetStatementAndClearBindings(long j10, long j11);

    public static boolean s(int i10) {
        return i10 == 2 || i10 == 1;
    }

    public static SQLiteConnection v(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i10, boolean z10) {
        SQLiteConnection sQLiteConnection = new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i10, z10);
        try {
            sQLiteConnection.w();
            return sQLiteConnection;
        } catch (SQLiteException e10) {
            sQLiteConnection.o(false);
            throw e10;
        }
    }

    public final void A() {
        if (this.f33815c.isInMemoryDb() || this.f33818f) {
            return;
        }
        long wALAutoCheckpoint = SQLiteGlobal.getWALAutoCheckpoint();
        if (executeForLong("PRAGMA wal_autocheckpoint", null, null) != wALAutoCheckpoint) {
            executeForLong("PRAGMA wal_autocheckpoint=" + wALAutoCheckpoint, null, null);
        }
    }

    public final void B() {
        if (this.f33818f) {
            return;
        }
        long j10 = this.f33815c.foreignKeyConstraintsEnabled ? 1L : 0L;
        if (executeForLong("PRAGMA foreign_keys", null, null) != j10) {
            execute("PRAGMA foreign_keys=" + j10, null, null);
        }
    }

    public final void C(String str) {
        String strExecuteForString = executeForString("PRAGMA journal_mode", null, null);
        if (strExecuteForString.equalsIgnoreCase(str)) {
            return;
        }
        try {
            if (executeForString("PRAGMA journal_mode=" + str, null, null).equalsIgnoreCase(str)) {
                return;
            }
        } catch (SQLiteDatabaseLockedException unused) {
        }
        Log.w("SQLiteConnection", "Could not change the database journal mode of '" + this.f33815c.label + "' from '" + strExecuteForString + "' to '" + str + "' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
    }

    public final void D() {
        if (this.f33815c.isInMemoryDb() || this.f33818f) {
            return;
        }
        long journalSizeLimit = SQLiteGlobal.getJournalSizeLimit();
        if (executeForLong("PRAGMA journal_size_limit", null, null) != journalSizeLimit) {
            executeForLong("PRAGMA journal_size_limit=" + journalSizeLimit, null, null);
        }
    }

    public final void E() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33815c;
        if ((sQLiteDatabaseConfiguration.openFlags & 16) != 0) {
            return;
        }
        String string = sQLiteDatabaseConfiguration.locale.toString();
        nativeRegisterLocalizedCollators(this.f33822j, string);
        if (this.f33818f) {
            return;
        }
        try {
            execute("CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)", null, null);
            String strExecuteForString = executeForString("SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1", null, null);
            if (strExecuteForString == null || !strExecuteForString.equals(string)) {
                execute("BEGIN", null, null);
                try {
                    execute("DELETE FROM android_metadata", null, null);
                    execute("INSERT INTO android_metadata (locale) VALUES(?)", new Object[]{string}, null);
                    execute("REINDEX LOCALIZED", null, null);
                    execute("COMMIT", null, null);
                } catch (Throwable th2) {
                    execute("ROLLBACK", null, null);
                    throw th2;
                }
            }
        } catch (RuntimeException e10) {
            throw new SQLiteException("Failed to change locale for db '" + this.f33815c.label + "' to '" + string + "'.", e10);
        }
    }

    public void F(boolean z10) {
        this.f33823k = z10;
    }

    public final void G() {
        if (this.f33815c.isInMemoryDb() || this.f33818f || SQLiteDatabase.hasCodec()) {
            return;
        }
        long defaultPageSize = SQLiteGlobal.getDefaultPageSize();
        if (executeForLong("PRAGMA page_size", null, null) != defaultPageSize) {
            execute("PRAGMA page_size=" + defaultPageSize, null, null);
        }
    }

    public final void H(String str) {
        if (h(executeForString("PRAGMA synchronous", null, null)).equalsIgnoreCase(h(str))) {
            return;
        }
        execute("PRAGMA synchronous=" + str, null, null);
    }

    public final void I() {
        if (this.f33815c.isInMemoryDb() || this.f33818f) {
            return;
        }
        if ((this.f33815c.openFlags & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0) {
            C("WAL");
            H(SQLiteGlobal.getWALSyncMode());
        } else {
            C(SQLiteGlobal.getDefaultJournalMode());
            H(SQLiteGlobal.getDefaultSyncMode());
        }
    }

    public final void J(PreparedStatement preparedStatement) {
        if (this.f33823k && !preparedStatement.mReadOnly) {
            throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
        }
    }

    public final PreparedStatement d(String str) {
        boolean z10;
        SQLiteConnection sQLiteConnection;
        int iNativeGetParameterCount;
        int sqlStatementType;
        PreparedStatement preparedStatementU = this.f33819g.get(str);
        if (preparedStatementU == null) {
            z10 = false;
        } else {
            if (!preparedStatementU.mInUse) {
                return preparedStatementU;
            }
            z10 = true;
        }
        long jNativePrepareStatement = nativePrepareStatement(this.f33822j, str);
        try {
            iNativeGetParameterCount = nativeGetParameterCount(this.f33822j, jNativePrepareStatement);
            sqlStatementType = DatabaseUtils.getSqlStatementType(str);
            sQLiteConnection = this;
        } catch (RuntimeException e10) {
            e = e10;
            sQLiteConnection = this;
        }
        try {
            preparedStatementU = sQLiteConnection.u(str, jNativePrepareStatement, iNativeGetParameterCount, sqlStatementType, nativeIsReadOnly(this.f33822j, jNativePrepareStatement));
            if (!z10 && s(sqlStatementType)) {
                sQLiteConnection.f33819g.put(str, preparedStatementU);
                preparedStatementU.mInCache = true;
            }
            preparedStatementU.mInUse = true;
            return preparedStatementU;
        } catch (RuntimeException e11) {
            e = e11;
            RuntimeException runtimeException = e;
            if (preparedStatementU != null && preparedStatementU.mInCache) {
                throw runtimeException;
            }
            nativeFinalizeStatement(sQLiteConnection.f33822j, jNativePrepareStatement);
            throw runtimeException;
        }
    }

    public void dump(Printer printer, boolean z10) {
        p(printer, z10);
    }

    public final void e(PreparedStatement preparedStatement) {
    }

    public void enableLocalizedCollators() {
        if (nativeHasCodec()) {
            E();
        }
    }

    public void execute(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("execute", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        nativeExecute(this.f33822j, preparedStatementD.mStatementPtr);
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } catch (RuntimeException e10) {
                this.f33821i.failOperation(iBeginOperation, e10);
                throw e10;
            }
        } finally {
            this.f33821i.endOperation(iBeginOperation);
        }
    }

    public ParcelFileDescriptor executeForBlobFileDescriptor(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("executeForBlobFileDescriptor", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        int iNativeExecuteForBlobFileDescriptor = nativeExecuteForBlobFileDescriptor(this.f33822j, preparedStatementD.mStatementPtr);
                        return iNativeExecuteForBlobFileDescriptor >= 0 ? ParcelFileDescriptor.adoptFd(iNativeExecuteForBlobFileDescriptor) : null;
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } finally {
                this.f33821i.endOperation(iBeginOperation);
            }
        } catch (RuntimeException e10) {
            this.f33821i.failOperation(iBeginOperation, e10);
            throw e10;
        }
    }

    public int executeForChangedRowCount(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("executeForChangedRowCount", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        int iNativeExecuteForChangedRowCount = nativeExecuteForChangedRowCount(this.f33822j, preparedStatementD.mStatementPtr);
                        if (this.f33821i.endOperationDeferLog(iBeginOperation)) {
                            this.f33821i.logOperation(iBeginOperation, "changedRows=" + iNativeExecuteForChangedRowCount);
                        }
                        return iNativeExecuteForChangedRowCount;
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } catch (Throwable th2) {
                if (this.f33821i.endOperationDeferLog(iBeginOperation)) {
                    this.f33821i.logOperation(iBeginOperation, "changedRows=0");
                }
                throw th2;
            }
        } catch (RuntimeException e10) {
            this.f33821i.failOperation(iBeginOperation, e10);
            throw e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0126 A[Catch: all -> 0x0098, TryCatch #11 {all -> 0x0098, blocks: (B:21:0x005f, B:23:0x0067, B:65:0x011e, B:67:0x0126, B:68:0x0152), top: B:93:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int executeForCursorWindow(java.lang.String r20, java.lang.Object[] r21, android.database.CursorWindow r22, int r23, int r24, boolean r25, android.os.CancellationSignal r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: net.zetetic.database.sqlcipher.SQLiteConnection.executeForCursorWindow(java.lang.String, java.lang.Object[], android.database.CursorWindow, int, int, boolean, android.os.CancellationSignal):int");
    }

    public long executeForLastInsertedRowId(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("executeForLastInsertedRowId", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        return nativeExecuteForLastInsertedRowId(this.f33822j, preparedStatementD.mStatementPtr);
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } catch (RuntimeException e10) {
                this.f33821i.failOperation(iBeginOperation, e10);
                throw e10;
            }
        } finally {
            this.f33821i.endOperation(iBeginOperation);
        }
    }

    public long executeForLong(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("executeForLong", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        return nativeExecuteForLong(this.f33822j, preparedStatementD.mStatementPtr);
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } catch (RuntimeException e10) {
                this.f33821i.failOperation(iBeginOperation, e10);
                throw e10;
            }
        } finally {
            this.f33821i.endOperation(iBeginOperation);
        }
    }

    public String executeForString(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("executeForString", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        return nativeExecuteForString(this.f33822j, preparedStatementD.mStatementPtr);
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } catch (RuntimeException e10) {
                this.f33821i.failOperation(iBeginOperation, e10);
                throw e10;
            }
        } finally {
            this.f33821i.endOperation(iBeginOperation);
        }
    }

    public void executeRaw(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("executeRaw", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                try {
                    J(preparedStatementD);
                    g(preparedStatementD, objArr);
                    e(preparedStatementD);
                    f(cancellationSignal);
                    try {
                        nativeExecuteRaw(this.f33822j, preparedStatementD.mStatementPtr);
                    } finally {
                        n(cancellationSignal);
                    }
                } finally {
                    z(preparedStatementD);
                }
            } finally {
                if (this.f33821i.endOperationDeferLog(iBeginOperation)) {
                    this.f33821i.logOperation(iBeginOperation, "");
                }
            }
        } catch (RuntimeException e10) {
            this.f33821i.failOperation(iBeginOperation, e10);
            throw e10;
        }
    }

    public final void f(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            int i10 = this.f33824l + 1;
            this.f33824l = i10;
            if (i10 == 1) {
                nativeResetCancel(this.f33822j, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    public void finalize() throws Throwable {
        try {
            SQLiteConnectionPool sQLiteConnectionPool = this.f33814b;
            if (sQLiteConnectionPool != null && this.f33822j != 0) {
                sQLiteConnectionPool.p();
            }
            o(true);
            super.finalize();
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    public final void g(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.mNumParameters) {
            throw new SQLiteBindOrColumnIndexOutOfRangeException("Expected " + preparedStatement.mNumParameters + " bind arguments but " + length + " were provided.");
        }
        if (length == 0) {
            return;
        }
        long j10 = preparedStatement.mStatementPtr;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            int typeOfObject = DatabaseUtils.getTypeOfObject(obj);
            if (typeOfObject == 0) {
                nativeBindNull(this.f33822j, j10, i10 + 1);
            } else if (typeOfObject == 1) {
                nativeBindLong(this.f33822j, j10, i10 + 1, ((Number) obj).longValue());
            } else if (typeOfObject == 2) {
                nativeBindDouble(this.f33822j, j10, i10 + 1, ((Number) obj).doubleValue());
            } else if (typeOfObject == 4) {
                nativeBindBlob(this.f33822j, j10, i10 + 1, (byte[]) obj);
            } else if (obj instanceof Boolean) {
                nativeBindLong(this.f33822j, j10, i10 + 1, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                nativeBindString(this.f33822j, j10, i10 + 1, obj.toString());
            }
        }
    }

    public int getConnectionId() {
        return this.f33816d;
    }

    public void i(byte[] bArr) {
        int iNativeReKey = nativeReKey(this.f33822j, bArr);
        Log.i("SQLiteConnection", String.format("Database rekey operation returned:%s", Integer.valueOf(iNativeReKey)));
        if (iNativeReKey != 0) {
            throw new SQLiteException(String.format("Failed to rekey database, result code:%s", Integer.valueOf(iNativeReKey)));
        }
    }

    public boolean isPrimaryConnection() {
        return this.f33817e;
    }

    public void j() {
        o(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a A[Catch: all -> 0x007d, SQLiteException -> 0x00c3, TryCatch #0 {SQLiteException -> 0x00c3, blocks: (B:11:0x0035, B:12:0x003a, B:14:0x0040, B:23:0x0083, B:25:0x009a, B:26:0x00ae), top: B:38:0x0035 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(java.util.ArrayList r24) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: net.zetetic.database.sqlcipher.SQLiteConnection.k(java.util.ArrayList):void");
    }

    public void l(ArrayList arrayList) {
        arrayList.add(r(0, 0L, 0L));
    }

    public String m() {
        return this.f33821i.describeCurrentOperation();
    }

    public final void n(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            int i10 = this.f33824l - 1;
            this.f33824l = i10;
            if (i10 == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.f33822j, false);
            }
        }
    }

    public final void o(boolean z10) {
        CloseGuard closeGuard = this.f33813a;
        if (closeGuard != null) {
            if (z10) {
                closeGuard.warnIfOpen();
            }
            this.f33813a.close();
        }
        if (this.f33822j != 0) {
            int iBeginOperation = this.f33821i.beginOperation(TJAdUnitConstants.String.CLOSE, null, null);
            try {
                this.f33819g.evictAll();
                nativeClose(this.f33822j);
                this.f33822j = 0L;
            } finally {
                this.f33821i.endOperation(iBeginOperation);
            }
        }
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public void onCancel() {
        nativeCancel(this.f33822j);
    }

    public void p(Printer printer, boolean z10) {
        printer.println("Connection #" + this.f33816d + ":");
        if (z10) {
            printer.println("  connectionPtr: 0x" + Long.toHexString(this.f33822j));
        }
        printer.println("  isPrimaryConnection: " + this.f33817e);
        printer.println("  onlyAllowReadOnlyOperations: " + this.f33823k);
        this.f33821i.dump(printer, z10);
        if (z10) {
            this.f33819g.dump(printer);
        }
    }

    public void prepare(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.f33821i.beginOperation("prepare", str, null);
        try {
            try {
                PreparedStatement preparedStatementD = d(str);
                if (sQLiteStatementInfo != null) {
                    try {
                        sQLiteStatementInfo.numParameters = preparedStatementD.mNumParameters;
                        sQLiteStatementInfo.readOnly = preparedStatementD.mReadOnly;
                        int iNativeGetColumnCount = nativeGetColumnCount(this.f33822j, preparedStatementD.mStatementPtr);
                        if (iNativeGetColumnCount == 0) {
                            sQLiteStatementInfo.columnNames = f33811m;
                        } else {
                            sQLiteStatementInfo.columnNames = new String[iNativeGetColumnCount];
                            for (int i10 = 0; i10 < iNativeGetColumnCount; i10++) {
                                sQLiteStatementInfo.columnNames[i10] = nativeGetColumnName(this.f33822j, preparedStatementD.mStatementPtr, i10);
                            }
                        }
                    } catch (Throwable th2) {
                        z(preparedStatementD);
                        throw th2;
                    }
                }
                z(preparedStatementD);
                this.f33821i.endOperation(iBeginOperation);
            } catch (RuntimeException e10) {
                this.f33821i.failOperation(iBeginOperation, e10);
                throw e10;
            }
        } catch (Throwable th3) {
            this.f33821i.endOperation(iBeginOperation);
            throw th3;
        }
    }

    public final void q(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.f33822j, preparedStatement.mStatementPtr);
        y(preparedStatement);
    }

    public final SQLiteDebug.DbStats r(int i10, long j10, long j11) {
        String str = this.f33815c.path;
        if (!this.f33817e) {
            str = str + " (" + this.f33816d + ")";
        }
        return new SQLiteDebug.DbStats(str, j10, j11, i10, this.f33819g.hitCount(), this.f33819g.missCount(), this.f33819g.size());
    }

    public boolean t(String str) {
        return this.f33819g.get(str) != null;
    }

    public String toString() {
        return "SQLiteConnection: " + this.f33815c.path + " (" + this.f33816d + ")";
    }

    public final PreparedStatement u(String str, long j10, int i10, int i11, boolean z10) {
        PreparedStatement preparedStatement = this.f33820h;
        if (preparedStatement != null) {
            this.f33820h = preparedStatement.mPoolNext;
            preparedStatement.mPoolNext = null;
            preparedStatement.mInCache = false;
        } else {
            preparedStatement = new PreparedStatement();
        }
        preparedStatement.mSql = str;
        preparedStatement.mStatementPtr = j10;
        preparedStatement.mNumParameters = i10;
        preparedStatement.mType = i11;
        preparedStatement.mReadOnly = z10;
        return preparedStatement;
    }

    public final void w() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.f33815c;
        this.f33822j = nativeOpen(sQLiteDatabaseConfiguration.path, sQLiteDatabaseConfiguration.openFlags, sQLiteDatabaseConfiguration.label, SQLiteDebug.DEBUG_SQL_STATEMENTS, SQLiteDebug.DEBUG_SQL_TIME);
        SQLiteDatabaseHook sQLiteDatabaseHook = this.f33815c.databaseHook;
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.preKey(this);
        }
        byte[] bArr = this.f33815c.password;
        if (bArr != null && bArr.length > 0) {
            Log.i("SQLiteConnection", String.format("Database keying operation returned:%s", Integer.valueOf(nativeKey(this.f33822j, bArr))));
        }
        SQLiteDatabaseHook sQLiteDatabaseHook2 = this.f33815c.databaseHook;
        if (sQLiteDatabaseHook2 != null) {
            sQLiteDatabaseHook2.postKey(this);
        }
        byte[] bArr2 = this.f33815c.password;
        if (bArr2 != null && bArr2.length > 0) {
            executeForLong("SELECT COUNT(*) FROM sqlite_schema;", null, null);
        }
        G();
        B();
        D();
        A();
        I();
        if (!nativeHasCodec()) {
            E();
        }
        int size = this.f33815c.customFunctions.size();
        for (int i10 = 0; i10 < size; i10++) {
            nativeRegisterCustomFunction(this.f33822j, this.f33815c.customFunctions.get(i10));
        }
    }

    public void x(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.f33823k = false;
        int size = sQLiteDatabaseConfiguration.customFunctions.size();
        for (int i10 = 0; i10 < size; i10++) {
            SQLiteCustomFunction sQLiteCustomFunction = sQLiteDatabaseConfiguration.customFunctions.get(i10);
            if (!this.f33815c.customFunctions.contains(sQLiteCustomFunction)) {
                nativeRegisterCustomFunction(this.f33822j, sQLiteCustomFunction);
            }
        }
        boolean z10 = sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.f33815c;
        boolean z11 = z10 != sQLiteDatabaseConfiguration2.foreignKeyConstraintsEnabled;
        boolean z12 = ((sQLiteDatabaseConfiguration.openFlags ^ sQLiteDatabaseConfiguration2.openFlags) & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0;
        boolean zEquals = sQLiteDatabaseConfiguration.locale.equals(sQLiteDatabaseConfiguration2.locale);
        this.f33815c.updateParametersFrom(sQLiteDatabaseConfiguration);
        if (z11) {
            B();
        }
        if (z12) {
            I();
        }
        if (zEquals) {
            return;
        }
        E();
    }

    public final void y(PreparedStatement preparedStatement) {
        preparedStatement.mSql = null;
        preparedStatement.mPoolNext = this.f33820h;
        this.f33820h = preparedStatement;
    }

    public final void z(PreparedStatement preparedStatement) {
        preparedStatement.mInUse = false;
        if (!preparedStatement.mInCache) {
            q(preparedStatement);
            return;
        }
        try {
            nativeResetStatementAndClearBindings(this.f33822j, preparedStatement.mStatementPtr);
        } catch (SQLiteException unused) {
            this.f33819g.remove(preparedStatement.mSql);
        }
    }
}
