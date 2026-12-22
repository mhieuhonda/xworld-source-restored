package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static j f15947a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15948b = 20;

    public static class a extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15949c;

        public a(int i10) {
            super(i10);
            this.f15949c = i10;
        }

        @Override // androidx.work.j
        public void debug(String str, String str2, Throwable... thArr) {
            if (this.f15949c > 3 || thArr == null || thArr.length < 1) {
                return;
            }
            Throwable th2 = thArr[0];
        }

        @Override // androidx.work.j
        public void error(String str, String str2, Throwable... thArr) {
            if (this.f15949c <= 6) {
                if (thArr == null || thArr.length < 1) {
                    Log.e(str, str2);
                } else {
                    Log.e(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.j
        public void info(String str, String str2, Throwable... thArr) {
            if (this.f15949c <= 4) {
                if (thArr == null || thArr.length < 1) {
                    Log.i(str, str2);
                } else {
                    Log.i(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.j
        public void verbose(String str, String str2, Throwable... thArr) {
            if (this.f15949c > 2 || thArr == null || thArr.length < 1) {
                return;
            }
            Throwable th2 = thArr[0];
        }

        @Override // androidx.work.j
        public void warning(String str, String str2, Throwable... thArr) {
            if (this.f15949c <= 5) {
                if (thArr == null || thArr.length < 1) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, thArr[0]);
                }
            }
        }
    }

    public j(int i10) {
    }

    public static synchronized j get() {
        try {
            if (f15947a == null) {
                f15947a = new a(3);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15947a;
    }

    public static synchronized void setLogger(j jVar) {
        f15947a = jVar;
    }

    public static String tagWithPrefix(@NonNull String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f15948b;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void debug(String str, String str2, Throwable... thArr);

    public abstract void error(String str, String str2, Throwable... thArr);

    public abstract void info(String str, String str2, Throwable... thArr);

    public abstract void verbose(String str, String str2, Throwable... thArr);

    public abstract void warning(String str, String str2, Throwable... thArr);
}
