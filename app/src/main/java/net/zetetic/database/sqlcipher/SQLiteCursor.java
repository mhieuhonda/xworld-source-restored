package net.zetetic.database.sqlcipher;

import android.database.AbstractWindowedCursor;
import android.database.CursorWindow;
import android.os.Build;
import android.util.Log;
import app.cash.sqldelight.driver.android.d;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import net.zetetic.database.DatabaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class SQLiteCursor extends AbstractWindowedCursor {
    public static int PREFERRED_CURSOR_WINDOW_SIZE = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f33844h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f33845i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f33847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SQLiteQuery f33848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SQLiteCursorDriver f33849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map f33852g;

    static {
        int iPow = (int) (Math.pow(1024.0d, 2.0d) * 8.0d);
        f33845i = iPow;
        PREFERRED_CURSOR_WINDOW_SIZE = iPow;
    }

    @Deprecated
    public SQLiteCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        this(sQLiteCursorDriver, str, sQLiteQuery);
    }

    public static void resetCursorWindowSize() {
        PREFERRED_CURSOR_WINDOW_SIZE = f33845i;
        f33844h = true;
    }

    public static void setCursorWindowSize(int i10) {
        PREFERRED_CURSOR_WINDOW_SIZE = i10;
        f33844h = true;
    }

    public final void b(String str) {
        CursorWindow cursorWindow;
        int i10 = PREFERRED_CURSOR_WINDOW_SIZE + 512;
        if (f33844h) {
            d();
            f33844h = false;
        }
        CursorWindow window = getWindow();
        if (window != null) {
            window.clear();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            a.a();
            cursorWindow = d.a(str, i10);
        } else {
            try {
                Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    declaredField.set(null, Integer.valueOf(i10));
                    Log.i("SQLiteCursor", String.format("Set CursorWindow allocation size to %s", Integer.valueOf(i10)));
                }
            } catch (Exception e10) {
                Log.e("SQLiteCursor", "Failed to override CursorWindow allocation size", e10);
            }
            cursorWindow = new CursorWindow(str);
        }
        setWindow(cursorWindow);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        synchronized (this) {
            this.f33848c.close();
            this.f33849d.cursorClosed();
        }
    }

    public final void d() {
        setWindow(null);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void deactivate() {
        super.deactivate();
        this.f33849d.cursorDeactivated();
    }

    public final void e(int i10) {
        b(getDatabase().getPath());
        try {
            if (this.f33850e != -1) {
                this.f33848c.g(((AbstractWindowedCursor) this).mWindow, DatabaseUtils.cursorPickFillWindowStartPosition(i10, this.f33851f), i10, false);
            } else {
                this.f33850e = this.f33848c.g(((AbstractWindowedCursor) this).mWindow, DatabaseUtils.cursorPickFillWindowStartPosition(i10, 0), i10, true);
                this.f33851f = ((AbstractWindowedCursor) this).mWindow.getNumRows();
                Log.isLoggable("SQLiteCursor", 3);
            }
        } catch (RuntimeException e10) {
            d();
            throw e10;
        }
    }

    @Override // android.database.AbstractCursor
    public void finalize() {
        try {
            if (((AbstractWindowedCursor) this).mWindow != null) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getColumnIndex(String str) {
        if (this.f33852g == null) {
            String[] strArr = this.f33847b;
            int length = strArr.length;
            HashMap map = new HashMap(length, 1.0f);
            for (int i10 = 0; i10 < length; i10++) {
                map.put(strArr[i10], Integer.valueOf(i10));
            }
            this.f33852g = map;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            Log.e("SQLiteCursor", "requesting column name with table name -- " + str, new Exception());
            str = str.substring(iLastIndexOf + 1);
        }
        Integer num = (Integer) this.f33852g.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f33847b;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        if (this.f33850e == -1) {
            e(0);
        }
        return this.f33850e;
    }

    public SQLiteDatabase getDatabase() {
        return this.f33848c.e();
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int i10, int i11) {
        CursorWindow cursorWindow = ((AbstractWindowedCursor) this).mWindow;
        if (cursorWindow != null && i11 >= cursorWindow.getStartPosition() && i11 < ((AbstractWindowedCursor) this).mWindow.getStartPosition() + ((AbstractWindowedCursor) this).mWindow.getNumRows()) {
            return true;
        }
        e(i11);
        return true;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean requery() {
        if (isClosed()) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f33848c.e().isOpen()) {
                    return false;
                }
                CursorWindow cursorWindow = ((AbstractWindowedCursor) this).mWindow;
                if (cursorWindow != null) {
                    cursorWindow.clear();
                }
                ((AbstractWindowedCursor) this).mPos = -1;
                this.f33850e = -1;
                this.f33849d.cursorRequeried(this);
                try {
                    return super.requery();
                } catch (IllegalStateException e10) {
                    Log.w("SQLiteCursor", "requery() failed " + e10.getMessage(), e10);
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setSelectionArguments(String[] strArr) {
        this.f33849d.setBindArguments(strArr);
    }

    @Override // android.database.AbstractWindowedCursor
    public void setWindow(CursorWindow cursorWindow) {
        super.setWindow(cursorWindow);
        this.f33850e = -1;
    }

    public SQLiteCursor(SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        this.f33850e = -1;
        if (sQLiteQuery == null) {
            throw new IllegalArgumentException("query object cannot be null");
        }
        this.f33849d = sQLiteCursorDriver;
        this.f33846a = str;
        this.f33852g = null;
        this.f33848c = sQLiteQuery;
        this.f33847b = sQLiteQuery.getColumnNames();
    }
}
