package com.tapjoy.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public class d<E> extends i0<E> implements l0<E>, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SQLiteDatabase f22505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f22506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22507c;

    public d(File file, r0 r0Var) {
        Cursor cursorRawQuery = null;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
        this.f22505a = sQLiteDatabaseOpenOrCreateDatabase;
        this.f22506b = r0Var;
        if (sQLiteDatabaseOpenOrCreateDatabase.getVersion() != 1) {
            this.f22505a.beginTransaction();
            try {
                this.f22505a.execSQL("CREATE TABLE IF NOT EXISTS List(value BLOB)");
                this.f22505a.setVersion(1);
                this.f22505a.setTransactionSuccessful();
            } finally {
                this.f22505a.endTransaction();
            }
        }
        try {
            cursorRawQuery = this.f22505a.rawQuery("SELECT COUNT(1) FROM List", null);
            this.f22507c = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        } finally {
            a(cursorRawQuery);
        }
    }

    public static Cursor a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        cursor.close();
        return null;
    }

    @Override // com.tapjoy.internal.l0
    public void b(int i10) throws Throwable {
        int i11;
        if (i10 < 1 || i10 > (i11 = this.f22507c)) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == i11) {
            clear();
            return;
        }
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f22505a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SELECT rowid FROM List ORDER BY rowid LIMIT ");
            sb2.append(i10 - 1);
            sb2.append(",1");
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb2.toString(), null);
            try {
                if (!cursorRawQuery.moveToNext()) {
                    throw new IllegalStateException();
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                int iDelete = this.f22505a.delete("List", "rowid <= " + j10, null);
                this.f22507c = this.f22507c - iDelete;
                if (iDelete == i10) {
                    a(null);
                    return;
                }
                throw new IllegalStateException("Try to delete " + i10 + ", but deleted " + iDelete);
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorRawQuery;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        a(cursor);
        throw th;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f22505a.delete("List", "1", null);
        this.f22507c = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SQLiteDatabase sQLiteDatabase = this.f22505a;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.f22505a = null;
        }
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @Override // com.tapjoy.internal.l0
    public E get(int i10) {
        if (i10 < 0 || i10 >= this.f22507c) {
            throw new IndexOutOfBoundsException();
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f22505a.rawQuery("SELECT value FROM List ORDER BY rowid LIMIT " + i10 + ",1", null);
            if (!cursorRawQuery.moveToNext()) {
                throw new NoSuchElementException();
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(cursorRawQuery.getBlob(0));
            try {
                try {
                    return (E) this.f22506b.a(byteArrayInputStream);
                } catch (IOException e10) {
                    throw new IllegalStateException(e10);
                }
            } finally {
                i6.a(byteArrayInputStream);
            }
        } finally {
            a(cursorRawQuery);
        }
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        e10.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                this.f22506b.a(byteArrayOutputStream, e10);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                i6.a(byteArrayOutputStream);
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", byteArray);
                if (this.f22505a.insert("List", null, contentValues) == -1) {
                    return false;
                }
                this.f22507c++;
                return true;
            } catch (IOException e11) {
                throw new IllegalArgumentException(e11);
            }
        } catch (Throwable th2) {
            i6.a(byteArrayOutputStream);
            throw th2;
        }
    }

    @Override // java.util.Queue
    public E peek() {
        if (this.f22507c > 0) {
            return get(0);
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() throws Throwable {
        if (this.f22507c <= 0) {
            return null;
        }
        E ePeek = peek();
        b(1);
        return ePeek;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f22507c;
    }
}
