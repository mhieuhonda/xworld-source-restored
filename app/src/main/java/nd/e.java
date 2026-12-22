package nd;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.appevents.AppEventsConstants;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    public static final int LEVEL_DEBUG = 2;
    public static final int LEVEL_ERROR = 16;
    public static final int LEVEL_INFO = 4;
    public static final String LEVEL_NAME_DEBUG = "DEBUG";
    public static final String LEVEL_NAME_ERROR = "ERROR";
    public static final String LEVEL_NAME_INFO = "INFO";
    public static final String LEVEL_NAME_NONE = "NONE";
    public static final String LEVEL_NAME_VERBOSE = "VERBOSE";
    public static final String LEVEL_NAME_WARNING = "WARNING";
    public static final int LEVEL_NONE = 32;
    public static final int LEVEL_VERBOSE = 1;
    public static final int LEVEL_WARNING = 8;
    public static final int TYPE_CACHE = 131072;
    public static final int TYPE_FLOW = 65536;
    public static final int TYPE_TIME = 262144;
    public static final int TYPE_ZOOM = 524288;
    public static final int TYPE_ZOOM_BLOCK_DISPLAY = 1048576;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f33483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f33484b = new c();

    public interface b {
        int d(String str, String str2);

        int d(String str, String str2, Throwable th2);

        int e(String str, String str2);

        int e(String str, String str2, Throwable th2);

        int i(String str, String str2);

        int i(String str, String str2, Throwable th2);

        void onReplaced();

        int v(String str, String str2);

        int v(String str, String str2, Throwable th2);

        int w(String str, String str2);

        int w(String str, String str2, Throwable th2);

        int w(String str, Throwable th2);
    }

    public static class c implements b {
        public c() {
        }

        @Override // nd.e.b
        public int d(String str, String str2) {
            return Log.d(str, str2);
        }

        @Override // nd.e.b
        public int e(String str, String str2) {
            return Log.e(str, str2);
        }

        @Override // nd.e.b
        public int i(String str, String str2) {
            return Log.i(str, str2);
        }

        @Override // nd.e.b
        public int v(String str, String str2) {
            return Log.v(str, str2);
        }

        @Override // nd.e.b
        public int w(String str, String str2) {
            return Log.w(str, str2);
        }

        @Override // nd.e.b
        public int d(String str, String str2, Throwable th2) {
            return Log.d(str, str2, th2);
        }

        @Override // nd.e.b
        public int e(String str, String str2, Throwable th2) {
            return Log.e(str, str2, th2);
        }

        @Override // nd.e.b
        public int i(String str, String str2, Throwable th2) {
            return Log.i(str, str2, th2);
        }

        @Override // nd.e.b
        public int v(String str, String str2, Throwable th2) {
            return Log.v(str, str2, th2);
        }

        @Override // nd.e.b
        public int w(String str, String str2, Throwable th2) {
            return Log.w(str, str2, th2);
        }

        @Override // nd.e.b
        public int w(String str, Throwable th2) {
            return Log.w(str, th2);
        }

        @Override // nd.e.b
        public void onReplaced() {
        }
    }

    static {
        setLevel(4);
    }

    public static String a(String str, String str2, Object... objArr) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (objArr == null || objArr.length <= 0) {
            if (TextUtils.isEmpty(str)) {
                return str2;
            }
            return str + ". " + str2;
        }
        if (TextUtils.isEmpty(str)) {
            return String.format(str2, objArr);
        }
        return str + ". " + String.format(str2, objArr);
    }

    public static int b(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1");
        int length = Integer.toBinaryString(65535 & i10).length() - 1;
        for (int i11 = 1; i11 <= length; i11++) {
            sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
        return i10 & (parseUnsignedInt(sb2.toString(), 2) | y4.a.CATEGORY_MASK);
    }

    public static void closeType(int i10) {
        int i11 = i10 & y4.a.CATEGORY_MASK;
        String typeNames = getTypeNames();
        f33483a = (~i11) & f33483a;
        Log.w("Sketch", String.format("%s. closeType: %s -> %s", "SLog", typeNames, getTypeNames()));
    }

    public static int d(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (isLoggable(2)) {
            return f33484b.d("Sketch", a(str, str2, objArr));
        }
        return 0;
    }

    public static int e(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (isLoggable(16)) {
            return f33484b.e("Sketch", a(str, str2, objArr));
        }
        return 0;
    }

    @SuppressLint({"WrongConstant"})
    public static int getLevel() {
        if (isLoggable(1)) {
            return 1;
        }
        if (isLoggable(2)) {
            return 2;
        }
        if (isLoggable(4)) {
            return 4;
        }
        if (isLoggable(8)) {
            return 8;
        }
        if (isLoggable(16)) {
            return 16;
        }
        return isLoggable(32) ? 32 : 0;
    }

    public static String getLevelName() {
        if (isLoggable(1)) {
            return LEVEL_NAME_VERBOSE;
        }
        if (isLoggable(2)) {
            return LEVEL_NAME_DEBUG;
        }
        if (isLoggable(4)) {
            return LEVEL_NAME_INFO;
        }
        if (isLoggable(8)) {
            return LEVEL_NAME_WARNING;
        }
        if (isLoggable(16)) {
            return "ERROR";
        }
        if (isLoggable(32)) {
            return LEVEL_NAME_NONE;
        }
        return "UNKNOWN(" + getLevel() + ")";
    }

    public static String getTypeNames() {
        StringBuilder sb2 = new StringBuilder();
        if (isLoggable(65536)) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append("FLOW");
        }
        if (isLoggable(131072)) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append("CACHE");
        }
        if (isLoggable(524288)) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append("ZOOM");
        }
        if (isLoggable(1048576)) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append("ZOOM_BLOCK_DISPLAY");
        }
        if (isLoggable(262144)) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append("TIME");
        }
        if (sb2.length() == 0) {
            sb2.append(LEVEL_NAME_NONE);
        }
        return sb2.toString();
    }

    public static int i(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (isLoggable(4)) {
            return f33484b.i("Sketch", a(str, str2, objArr));
        }
        return 0;
    }

    public static boolean isLoggable(int i10) {
        int iB = b(i10 & 65535);
        int i11 = i10 & y4.a.CATEGORY_MASK;
        int i12 = f33483a;
        int i13 = 65535 & i12;
        return (iB == 0 || (i13 != 0 && iB >= i13)) && (i11 == 0 || ((i12 & y4.a.CATEGORY_MASK) != 0 && ((i10 & i12) & y4.a.CATEGORY_MASK) == i11));
    }

    public static void openType(int i10) {
        int i11 = i10 & y4.a.CATEGORY_MASK;
        int i12 = f33483a;
        if (i11 != 0) {
            i12 |= i11;
        }
        String typeNames = getTypeNames();
        f33483a = i12;
        Log.w("Sketch", String.format("%s. openType: %s -> %s", "SLog", typeNames, getTypeNames()));
    }

    public static int parseUnsignedInt(@NonNull String str, int i10) throws NumberFormatException {
        if (str == null) {
            throw new NumberFormatException(kotlinx.serialization.json.internal.b.NULL);
        }
        int length = str.length();
        if (length <= 0) {
            throw new NumberFormatException("For input string: \"" + str + "\"");
        }
        if (str.charAt(0) == '-') {
            throw new NumberFormatException(String.format("Illegal leading minus sign on unsigned string %s.", str));
        }
        if (length <= 5 || (i10 == 10 && length <= 9)) {
            return Integer.parseInt(str, i10);
        }
        long j10 = Long.parseLong(str, i10);
        if (((-4294967296L) & j10) == 0) {
            return (int) j10;
        }
        throw new NumberFormatException(String.format("String value %s exceeds range of unsigned int.", str));
    }

    public static void setLevel(int i10) {
        int iB = b(i10 & 65535);
        int i11 = f33483a;
        if (iB != 0) {
            i11 = (i11 & y4.a.CATEGORY_MASK) | iB;
        }
        String levelName = getLevelName();
        f33483a = i11;
        Log.w("Sketch", String.format("%s. setLevel. %s -> %s", "SLog", levelName, getLevelName()));
    }

    public static void setProxy(b bVar) {
        b bVar2 = f33484b;
        if (bVar2 != bVar) {
            bVar2.onReplaced();
            if (bVar == null) {
                bVar = new c();
            }
            f33484b = bVar;
        }
    }

    public static int v(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (isLoggable(1)) {
            return f33484b.v("Sketch", a(str, str2, objArr));
        }
        return 0;
    }

    public static int w(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (isLoggable(8)) {
            return f33484b.w("Sketch", a(str, str2, objArr));
        }
        return 0;
    }

    public static int d(String str, @NonNull String str2) {
        if (isLoggable(2)) {
            return f33484b.d("Sketch", a(str, str2, null));
        }
        return 0;
    }

    public static int e(String str, @NonNull String str2) {
        if (isLoggable(16)) {
            return f33484b.e("Sketch", a(str, str2, null));
        }
        return 0;
    }

    public static int i(String str, @NonNull String str2) {
        if (isLoggable(4)) {
            return f33484b.i("Sketch", a(str, str2, null));
        }
        return 0;
    }

    public static int v(String str, @NonNull String str2) {
        if (isLoggable(1)) {
            return f33484b.v("Sketch", a(str, str2, null));
        }
        return 0;
    }

    public static int w(String str, @NonNull String str2) {
        if (isLoggable(8)) {
            return f33484b.w("Sketch", a(str, str2, null));
        }
        return 0;
    }

    public static int d(String str, @NonNull Throwable th2, @NonNull String str2) {
        if (isLoggable(2)) {
            return f33484b.d("Sketch", a(str, str2, null), th2);
        }
        return 0;
    }

    public static int e(String str, @NonNull Throwable th2, @NonNull String str2) {
        if (isLoggable(16)) {
            return f33484b.e("Sketch", a(str, str2, null), th2);
        }
        return 0;
    }

    public static int w(String str, @NonNull Throwable th2, @NonNull String str2) {
        if (isLoggable(8)) {
            return f33484b.w("Sketch", a(str, str2, null), th2);
        }
        return 0;
    }
}
