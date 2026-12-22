package q2;

import androidx.camera.core.impl.d3;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static List a(d3 d3Var) {
        ArrayList arrayList = new ArrayList();
        if (d3Var.shouldEnableQuirk(ImageCaptureRotationOptionQuirk.class, ImageCaptureRotationOptionQuirk.e())) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (d3Var.shouldEnableQuirk(SurfaceOrderQuirk.class, SurfaceOrderQuirk.a())) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        if (d3Var.shouldEnableQuirk(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.a())) {
            arrayList.add(new CaptureFailedRetryQuirk());
        }
        if (d3Var.shouldEnableQuirk(LowMemoryQuirk.class, LowMemoryQuirk.a())) {
            arrayList.add(new LowMemoryQuirk());
        }
        if (d3Var.shouldEnableQuirk(LargeJpegImageQuirk.class, LargeJpegImageQuirk.d())) {
            arrayList.add(new LargeJpegImageQuirk());
        }
        if (d3Var.shouldEnableQuirk(IncorrectJpegMetadataQuirk.class, IncorrectJpegMetadataQuirk.d())) {
            arrayList.add(new IncorrectJpegMetadataQuirk());
        }
        if (d3Var.shouldEnableQuirk(ImageCaptureFailedForSpecificCombinationQuirk.class, ImageCaptureFailedForSpecificCombinationQuirk.d())) {
            arrayList.add(new ImageCaptureFailedForSpecificCombinationQuirk());
        }
        if (d3Var.shouldEnableQuirk(PreviewGreenTintQuirk.class, PreviewGreenTintQuirk.load())) {
            arrayList.add(PreviewGreenTintQuirk.INSTANCE);
        }
        return arrayList;
    }
}
