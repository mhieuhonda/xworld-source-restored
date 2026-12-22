package c2;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.core.impl.SessionConfig;
import z1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final Rational ASPECT_RATIO_16_9 = new Rational(16, 9);

    public static boolean a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    public static void setHDRnet(Size size, SessionConfig.b bVar) {
        if (((PreviewPixelHDRnetQuirk) b2.f.get(PreviewPixelHDRnetQuirk.class)) == null || a(size, ASPECT_RATIO_16_9)) {
            return;
        }
        a.C0714a c0714a = new a.C0714a();
        c0714a.setCaptureRequestOption(CaptureRequest.TONEMAP_MODE, 2);
        bVar.addImplementationOptions(c0714a.build());
    }
}
