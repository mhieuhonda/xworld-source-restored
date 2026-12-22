package z5;

import android.os.Build;
import android.os.ext.SdkExtensions;
import kotlin.time.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: z5.a$a, reason: collision with other inner class name */
    public static final class C0716a {

        @NotNull
        public static final C0716a INSTANCE = new C0716a();

        public final int getAdExtServicesVersionS() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    public static final class b {

        @NotNull
        public static final b INSTANCE = new b();

        public final int getAdServicesVersion() {
            return SdkExtensions.getExtensionVersion(g.NANOS_IN_MILLIS);
        }
    }

    public final int adServicesVersion() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.INSTANCE.getAdServicesVersion();
        }
        return 0;
    }

    public final int extServicesVersionS() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 31 || i10 == 32) {
            return C0716a.INSTANCE.getAdExtServicesVersionS();
        }
        return 0;
    }
}
