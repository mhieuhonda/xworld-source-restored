package net.zetetic.database.sqlcipher;

import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteQuery extends SQLiteProgram {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CancellationSignal f33896i;

    public SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, null, cancellationSignal);
        this.f33896i = cancellationSignal;
    }

    public int g(CursorWindow cursorWindow, int i10, int i11, boolean z10) {
        acquireReference();
        try {
            try {
                cursorWindow.acquireReference();
            } catch (Throwable th2) {
                releaseReference();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
        } catch (SQLiteDatabaseCorruptException e10) {
            e = e10;
        } catch (SQLiteException e11) {
            e = e11;
        } catch (Throwable th4) {
            th = th4;
            Throwable th5 = th;
            cursorWindow.releaseReference();
            throw th5;
        }
        try {
            int iExecuteForCursorWindow = getSession().executeForCursorWindow(f(), d(), cursorWindow, i10, i11, z10, getConnectionFlags(), this.f33896i);
            cursorWindow.releaseReference();
            releaseReference();
            return iExecuteForCursorWindow;
        } catch (SQLiteDatabaseCorruptException e12) {
            e = e12;
            SQLiteDatabaseCorruptException sQLiteDatabaseCorruptException = e;
            onCorruption();
            throw sQLiteDatabaseCorruptException;
        } catch (SQLiteException e13) {
            e = e13;
            SQLiteException sQLiteException = e;
            Log.e("SQLiteQuery", "exception: " + sQLiteException.getMessage() + "; query: " + f());
            throw sQLiteException;
        }
    }

    public String toString() {
        return "SQLiteQuery: " + f();
    }
}
