package net.zetetic.database.sqlcipher;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import f6.f;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SQLiteOpenHelper implements f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f33877l = "SQLiteOpenHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SQLiteDatabase.CursorFactory f33880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SQLiteDatabase f33883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f33884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DatabaseErrorHandler f33887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SQLiteDatabaseHook f33888k;

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        this(context, str, cursorFactory, i10, null);
    }

    public static byte[] b(String str) {
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteBuffer byteBufferEncode = Charset.forName("UTF-8").encode(CharBuffer.wrap(str));
        byte[] bArr = new byte[byteBufferEncode.limit()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public final SQLiteDatabase c(boolean z10) {
        SQLiteDatabase sQLiteDatabase = this.f33883f;
        if (sQLiteDatabase != null) {
            if (!sQLiteDatabase.isOpen()) {
                this.f33883f = null;
            } else if (!z10 || !this.f33883f.isReadOnly()) {
                return this.f33883f;
            }
        }
        if (this.f33885h) {
            throw new IllegalStateException("getDatabase called recursively");
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = this.f33883f;
        try {
            this.f33885h = true;
            if (sQLiteDatabaseOpenDatabase == null) {
                String path = this.f33879b;
                if (path == null) {
                    sQLiteDatabaseOpenDatabase = SQLiteDatabase.create(null);
                } else {
                    try {
                        if (!path.startsWith("file:")) {
                            path = this.f33878a.getDatabasePath(path).getPath();
                        }
                        String str = path;
                        File file = new File(new File(str).getParent());
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, this.f33884g, this.f33880c, this.f33886i ? 805306368 : SQLiteDatabase.CREATE_IF_NECESSARY, this.f33887j, this.f33888k);
                    } catch (SQLiteException e10) {
                        if (z10) {
                            throw e10;
                        }
                        Log.e(f33877l, "Couldn't open " + this.f33879b + " for writing (will try read-only):", e10);
                        sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(this.f33878a.getDatabasePath(this.f33879b).getPath(), this.f33884g, this.f33880c, 1, this.f33887j, this.f33888k);
                    }
                }
            } else if (z10 && sQLiteDatabaseOpenDatabase.isReadOnly()) {
                sQLiteDatabaseOpenDatabase.reopenReadWrite();
            }
            onConfigure(sQLiteDatabaseOpenDatabase);
            int version = sQLiteDatabaseOpenDatabase.getVersion();
            if (version != this.f33881d) {
                if (sQLiteDatabaseOpenDatabase.isReadOnly()) {
                    throw new SQLiteException("Can't upgrade read-only database from version " + sQLiteDatabaseOpenDatabase.getVersion() + " to " + this.f33881d + ": " + this.f33879b);
                }
                if (version > 0 && version < this.f33882e) {
                    File file2 = new File(sQLiteDatabaseOpenDatabase.getPath());
                    onBeforeDelete(sQLiteDatabaseOpenDatabase);
                    sQLiteDatabaseOpenDatabase.close();
                    if (SQLiteDatabase.deleteDatabase(file2)) {
                        this.f33885h = false;
                        SQLiteDatabase sQLiteDatabaseC = c(z10);
                        this.f33885h = false;
                        if (sQLiteDatabaseOpenDatabase != this.f33883f) {
                            sQLiteDatabaseOpenDatabase.close();
                        }
                        return sQLiteDatabaseC;
                    }
                    throw new IllegalStateException("Unable to delete obsolete database " + this.f33879b + " with version " + version);
                }
                sQLiteDatabaseOpenDatabase.beginTransaction();
                try {
                    if (version == 0) {
                        onCreate(sQLiteDatabaseOpenDatabase);
                    } else {
                        int i10 = this.f33881d;
                        if (version > i10) {
                            onDowngrade(sQLiteDatabaseOpenDatabase, version, i10);
                        } else {
                            onUpgrade(sQLiteDatabaseOpenDatabase, version, i10);
                        }
                    }
                    sQLiteDatabaseOpenDatabase.setVersion(this.f33881d);
                    sQLiteDatabaseOpenDatabase.setTransactionSuccessful();
                    sQLiteDatabaseOpenDatabase.endTransaction();
                } catch (Throwable th2) {
                    sQLiteDatabaseOpenDatabase.endTransaction();
                    throw th2;
                }
            }
            onOpen(sQLiteDatabaseOpenDatabase);
            if (sQLiteDatabaseOpenDatabase.isReadOnly()) {
                Log.w(f33877l, "Opened " + this.f33879b + " in read-only mode");
            }
            this.f33883f = sQLiteDatabaseOpenDatabase;
            this.f33885h = false;
            return sQLiteDatabaseOpenDatabase;
        } finally {
        }
    }

    @Override // f6.f, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f33885h) {
            throw new IllegalStateException("Closed during initialization");
        }
        SQLiteDatabase sQLiteDatabase = this.f33883f;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.f33883f.close();
            this.f33883f = null;
        }
    }

    @Override // f6.f
    public String getDatabaseName() {
        return this.f33879b;
    }

    public void onBeforeDelete(SQLiteDatabase sQLiteDatabase) {
    }

    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void onCreate(SQLiteDatabase sQLiteDatabase);

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        throw new SQLiteException("Can't downgrade database from version " + i10 + " to " + i11);
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11);

    @Override // f6.f
    public void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this) {
            try {
                if (this.f33886i != z10) {
                    SQLiteDatabase sQLiteDatabase = this.f33883f;
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && !this.f33883f.isReadOnly()) {
                        if (z10) {
                            this.f33883f.enableWriteAheadLogging();
                        } else {
                            this.f33883f.disableWriteAheadLogging();
                        }
                    }
                    this.f33886i = z10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, cursorFactory, i10, 0, databaseErrorHandler);
    }

    @Override // f6.f
    public SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase sQLiteDatabaseC;
        synchronized (this) {
            sQLiteDatabaseC = c(false);
        }
        return sQLiteDatabaseC;
    }

    @Override // f6.f
    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabaseC;
        synchronized (this) {
            sQLiteDatabaseC = c(true);
        }
        return sQLiteDatabaseC;
    }

    public SQLiteOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, new byte[0], cursorFactory, i10, i11, databaseErrorHandler, (SQLiteDatabaseHook) null, false);
    }

    public SQLiteOpenHelper(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        this(context, str, b(str2), cursorFactory, i10, i11, databaseErrorHandler, sQLiteDatabaseHook, z10);
    }

    public SQLiteOpenHelper(Context context, String str, byte[] bArr, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11, DatabaseErrorHandler databaseErrorHandler, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        if (i10 >= 1) {
            this.f33878a = context;
            this.f33879b = str;
            this.f33884g = bArr;
            this.f33880c = cursorFactory;
            this.f33881d = i10;
            this.f33887j = databaseErrorHandler;
            this.f33888k = sQLiteDatabaseHook;
            this.f33886i = z10;
            this.f33882e = Math.max(0, i11);
            return;
        }
        throw new IllegalArgumentException("Version must be >= 1, was " + i10);
    }
}
