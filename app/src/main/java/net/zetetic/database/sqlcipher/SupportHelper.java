package net.zetetic.database.sqlcipher;

import f6.e;
import f6.f;

/* JADX INFO: loaded from: classes7.dex */
public class SupportHelper implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SQLiteOpenHelper f33910a;

    public SupportHelper(f.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        this(bVar, bArr, sQLiteDatabaseHook, z10, 0);
    }

    @Override // f6.f, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f33910a.close();
    }

    @Override // f6.f
    public String getDatabaseName() {
        return this.f33910a.getDatabaseName();
    }

    @Override // f6.f
    public e getReadableDatabase() {
        return this.f33910a.getReadableDatabase();
    }

    @Override // f6.f
    public e getWritableDatabase() {
        return this.f33910a.getWritableDatabase();
    }

    @Override // f6.f
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f33910a.setWriteAheadLoggingEnabled(z10);
    }

    public SupportHelper(final f.b bVar, byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10, int i10) {
        this.f33910a = new SQLiteOpenHelper(bVar.context, bVar.name, bArr, null, bVar.callback.version, i10, null, sQLiteDatabaseHook, z10) { // from class: net.zetetic.database.sqlcipher.SupportHelper.1
            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void onConfigure(SQLiteDatabase sQLiteDatabase) {
                bVar.callback.onConfigure(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void onCreate(SQLiteDatabase sQLiteDatabase) {
                bVar.callback.onCreate(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
                bVar.callback.onDowngrade(sQLiteDatabase, i11, i12);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void onOpen(SQLiteDatabase sQLiteDatabase) {
                bVar.callback.onOpen(sQLiteDatabase);
            }

            @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
            public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
                bVar.callback.onUpgrade(sQLiteDatabase, i11, i12);
            }
        };
    }
}
