package rxhttp;

import android.os.Build;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import rxhttp.wrapper.utils.l;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45343a = a();

    /* JADX INFO: renamed from: rxhttp.b$b, reason: collision with other inner class name */
    public static final class C0653b extends b {
        public C0653b() {
            super();
        }

        public final void b(int i10, String str, String str2) {
            while (str2.getBytes().length > 3072) {
                String strSubstring = new String(str2.getBytes(), 0, 3072).substring(0, r0.length() - 1);
                Log.println(i10, str, strSubstring);
                if (!l.isSegmentPrint()) {
                    return;
                } else {
                    str2 = str2.substring(strSubstring.length());
                }
            }
            if (str2.length() > 0) {
                Log.println(i10, str, str2);
            }
        }

        public final void c(Throwable th2, String str) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            int length = string.length();
            int i10 = 0;
            while (i10 < length) {
                int iIndexOf = string.indexOf(10, i10);
                if (iIndexOf == -1) {
                    iIndexOf = length;
                }
                b(6, str, string.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }

        @Override // rxhttp.b
        public boolean isAndroid() {
            return true;
        }

        @Override // rxhttp.b
        public void logd(String str, String str2) {
            b(3, str, str2);
        }

        @Override // rxhttp.b
        public void loge(String str, String str2) {
            b(6, str, str2);
        }

        @Override // rxhttp.b
        public void logi(String str, String str2) {
            b(4, str, str2);
        }

        @Override // rxhttp.b
        public boolean sdkLessThan(int i10) {
            return Build.VERSION.SDK_INT < i10;
        }

        @Override // rxhttp.b
        public void loge(String str, String str2, Throwable th2) {
            b(6, str, str2);
            c(th2, str);
        }

        @Override // rxhttp.b
        public void loge(String str, Throwable th2) {
            c(th2, str);
        }
    }

    public static b a() {
        try {
            Class.forName("android.os.Build");
            return new C0653b();
        } catch (ClassNotFoundException unused) {
            return new b();
        }
    }

    public static b get() {
        return f45343a;
    }

    public boolean isAndroid() {
        return false;
    }

    public void logd(String str, String str2) {
        System.out.println(str + ": " + str2);
    }

    public void loge(String str, String str2) {
        System.out.println(str + ": " + str2);
    }

    public void logi(String str, String str2) {
        System.out.println(str + ": " + str2);
    }

    public boolean sdkLessThan(int i10) {
        return false;
    }

    public b() {
    }

    public void loge(String str, String str2, Throwable th2) {
        System.err.println(str + ": " + str2);
        th2.printStackTrace();
    }

    public void loge(String str, Throwable th2) {
        th2.printStackTrace();
    }
}
