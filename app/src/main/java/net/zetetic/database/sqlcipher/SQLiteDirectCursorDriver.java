package net.zetetic.database.sqlcipher;

import android.database.Cursor;
import android.os.CancellationSignal;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes7.dex */
public final class SQLiteDirectCursorDriver implements SQLiteCursorDriver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f33870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CancellationSignal f33873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SQLiteQuery f33874e;

    public SQLiteDirectCursorDriver(SQLiteDatabase sQLiteDatabase, String str, String str2, CancellationSignal cancellationSignal) {
        this.f33870a = sQLiteDatabase;
        this.f33871b = str2;
        this.f33872c = str;
        this.f33873d = cancellationSignal;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void cursorClosed() {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void cursorDeactivated() {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void cursorRequeried(Cursor cursor) {
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public Cursor query(SQLiteDatabase.CursorFactory cursorFactory, String[] strArr) {
        SQLiteQuery sQLiteQuery = new SQLiteQuery(this.f33870a, this.f33872c, this.f33873d);
        try {
            sQLiteQuery.bindAllArgsAsStrings(strArr);
            Cursor sQLiteCursor = cursorFactory == null ? new SQLiteCursor(this, this.f33871b, sQLiteQuery) : cursorFactory.newCursor(this.f33870a, this, this.f33871b, sQLiteQuery);
            this.f33874e = sQLiteQuery;
            return sQLiteCursor;
        } catch (RuntimeException e10) {
            sQLiteQuery.close();
            throw e10;
        }
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteCursorDriver
    public void setBindArguments(String[] strArr) {
        this.f33874e.bindAllArgsAsStrings(strArr);
    }

    public String toString() {
        return "SQLiteDirectCursorDriver: " + this.f33872c;
    }

    public Cursor query(SQLiteDatabase.CursorFactory cursorFactory, Object... objArr) {
        Cursor cursorNewCursor;
        SQLiteQuery sQLiteQuery = new SQLiteQuery(this.f33870a, this.f33872c, this.f33873d);
        try {
            sQLiteQuery.bindAllArgs(objArr);
            if (cursorFactory == null) {
                cursorNewCursor = new SQLiteCursor(this, this.f33871b, sQLiteQuery);
            } else {
                cursorNewCursor = cursorFactory.newCursor(this.f33870a, this, this.f33871b, sQLiteQuery);
            }
            this.f33874e = sQLiteQuery;
            return cursorNewCursor;
        } catch (RuntimeException e10) {
            sQLiteQuery.close();
            throw e10;
        }
    }
}
