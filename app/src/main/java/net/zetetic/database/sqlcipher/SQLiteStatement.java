package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.ParcelFileDescriptor;
import f6.i;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteStatement extends SQLiteProgram implements i {
    public SQLiteStatement(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        super(sQLiteDatabase, str, objArr, null);
    }

    @Override // f6.i
    public void execute() {
        acquireReference();
        try {
            try {
                getSession().execute(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    @Override // f6.i
    public long executeInsert() {
        acquireReference();
        try {
            try {
                return getSession().executeForLastInsertedRowId(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    public void executeRaw() {
        acquireReference();
        try {
            try {
                getSession().executeRaw(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    @Override // f6.i
    public int executeUpdateDelete() {
        acquireReference();
        try {
            try {
                return getSession().executeForChangedRowCount(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    public ParcelFileDescriptor simpleQueryForBlobFileDescriptor() {
        acquireReference();
        try {
            try {
                return getSession().executeForBlobFileDescriptor(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    @Override // f6.i
    public long simpleQueryForLong() {
        acquireReference();
        try {
            try {
                return getSession().executeForLong(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    @Override // f6.i
    public String simpleQueryForString() {
        acquireReference();
        try {
            try {
                return getSession().executeForString(f(), d(), getConnectionFlags(), null);
            } catch (SQLiteDatabaseCorruptException e10) {
                onCorruption();
                throw e10;
            }
        } finally {
            releaseReference();
        }
    }

    public String toString() {
        return "SQLiteProgram: " + f();
    }
}
