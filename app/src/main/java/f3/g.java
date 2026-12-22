package f3;

import android.os.Build;
import androidx.camera.core.e2;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.encoder.n1;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f24656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Timebase f24657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraUseInconsistentTimebaseQuirk f24658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24659d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Timebase f24660e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24661a;

        static {
            int[] iArr = new int[Timebase.values().length];
            f24661a = iArr;
            try {
                iArr[Timebase.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24661a[Timebase.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public g(n1 n1Var, Timebase timebase, CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.f24656a = n1Var;
        this.f24657b = timebase;
        this.f24658c = cameraUseInconsistentTimebaseQuirk;
    }

    public final long a() {
        long j10 = LongCompanionObject.MAX_VALUE;
        long j11 = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            long jUptimeUs = this.f24656a.uptimeUs();
            long jRealtimeUs = this.f24656a.realtimeUs();
            long jUptimeUs2 = this.f24656a.uptimeUs();
            long j12 = jUptimeUs2 - jUptimeUs;
            if (i10 == 0 || j12 < j10) {
                j11 = jRealtimeUs - ((jUptimeUs + jUptimeUs2) >> 1);
                j10 = j12;
            }
        }
        return Math.max(0L, j11);
    }

    public final boolean b() {
        return this.f24656a.realtimeUs() - this.f24656a.uptimeUs() > 3000000;
    }

    public final boolean c(long j10) {
        return Math.abs(j10 - this.f24656a.realtimeUs()) < Math.abs(j10 - this.f24656a.uptimeUs());
    }

    public long convertToUptimeUs(long j10) {
        if (this.f24660e == null) {
            this.f24660e = d(j10);
        }
        int i10 = a.f24661a[this.f24660e.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return j10;
            }
            throw new AssertionError("Unknown timebase: " + this.f24660e);
        }
        if (this.f24659d == -1) {
            this.f24659d = a();
            e2.d("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + this.f24659d);
        }
        return j10 - this.f24659d;
    }

    public final Timebase d(long j10) {
        boolean z10;
        String str;
        if (this.f24658c != null) {
            e2.w("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
            z10 = false;
        } else {
            if (!b()) {
                return this.f24657b;
            }
            z10 = true;
        }
        Timebase timebase = c(j10) ? Timebase.REALTIME : Timebase.UPTIME;
        if (!z10 || timebase == this.f24657b) {
            e2.d("VideoTimebaseConverter", "Detect input timebase = " + timebase);
            return timebase;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            str = ", SOC: " + Build.SOC_MODEL;
        } else {
            str = "";
        }
        e2.e("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(i10), str, this.f24657b, timebase));
        return timebase;
    }
}
