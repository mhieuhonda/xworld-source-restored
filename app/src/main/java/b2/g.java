package b2;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.impl.d3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static List a(d3 d3Var) {
        ArrayList arrayList = new ArrayList();
        if (d3Var.shouldEnableQuirk(ImageCapturePixelHDRPlusQuirk.class, ImageCapturePixelHDRPlusQuirk.a())) {
            arrayList.add(new ImageCapturePixelHDRPlusQuirk());
        }
        if (d3Var.shouldEnableQuirk(ExtraCroppingQuirk.class, ExtraCroppingQuirk.b())) {
            arrayList.add(new ExtraCroppingQuirk());
        }
        if (d3Var.shouldEnableQuirk(Nexus4AndroidLTargetAspectRatioQuirk.class, Nexus4AndroidLTargetAspectRatioQuirk.a())) {
            arrayList.add(new Nexus4AndroidLTargetAspectRatioQuirk());
        }
        if (d3Var.shouldEnableQuirk(ExcludedSupportedSizesQuirk.class, ExcludedSupportedSizesQuirk.q())) {
            arrayList.add(new ExcludedSupportedSizesQuirk());
        }
        if (d3Var.shouldEnableQuirk(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class, CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.a())) {
            arrayList.add(new CrashWhenTakingPhotoWithAutoFlashAEModeQuirk());
        }
        if (d3Var.shouldEnableQuirk(PreviewPixelHDRnetQuirk.class, PreviewPixelHDRnetQuirk.a())) {
            arrayList.add(new PreviewPixelHDRnetQuirk());
        }
        if (d3Var.shouldEnableQuirk(StillCaptureFlashStopRepeatingQuirk.class, StillCaptureFlashStopRepeatingQuirk.a())) {
            arrayList.add(new StillCaptureFlashStopRepeatingQuirk());
        }
        if (d3Var.shouldEnableQuirk(ExtraSupportedSurfaceCombinationsQuirk.class, ExtraSupportedSurfaceCombinationsQuirk.e())) {
            arrayList.add(new ExtraSupportedSurfaceCombinationsQuirk());
        }
        if (d3Var.shouldEnableQuirk(FlashAvailabilityBufferUnderflowQuirk.class, FlashAvailabilityBufferUnderflowQuirk.b())) {
            arrayList.add(new FlashAvailabilityBufferUnderflowQuirk());
        }
        if (d3Var.shouldEnableQuirk(RepeatingStreamConstraintForVideoRecordingQuirk.class, RepeatingStreamConstraintForVideoRecordingQuirk.a())) {
            arrayList.add(new RepeatingStreamConstraintForVideoRecordingQuirk());
        }
        if (d3Var.shouldEnableQuirk(TextureViewIsClosedQuirk.class, TextureViewIsClosedQuirk.a())) {
            arrayList.add(new TextureViewIsClosedQuirk());
        }
        if (d3Var.shouldEnableQuirk(CaptureSessionOnClosedNotCalledQuirk.class, CaptureSessionOnClosedNotCalledQuirk.a())) {
            arrayList.add(new CaptureSessionOnClosedNotCalledQuirk());
        }
        if (d3Var.shouldEnableQuirk(TorchIsClosedAfterImageCapturingQuirk.class, TorchIsClosedAfterImageCapturingQuirk.a())) {
            arrayList.add(new TorchIsClosedAfterImageCapturingQuirk());
        }
        if (d3Var.shouldEnableQuirk(ZslDisablerQuirk.class, ZslDisablerQuirk.d())) {
            arrayList.add(new ZslDisablerQuirk());
        }
        if (d3Var.shouldEnableQuirk(ExtraSupportedOutputSizeQuirk.class, ExtraSupportedOutputSizeQuirk.c())) {
            arrayList.add(new ExtraSupportedOutputSizeQuirk());
        }
        if (d3Var.shouldEnableQuirk(InvalidVideoProfilesQuirk.class, InvalidVideoProfilesQuirk.n())) {
            arrayList.add(new InvalidVideoProfilesQuirk());
        }
        if (d3Var.shouldEnableQuirk(Preview3AThreadCrashQuirk.class, Preview3AThreadCrashQuirk.a())) {
            arrayList.add(new Preview3AThreadCrashQuirk());
        }
        if (d3Var.shouldEnableQuirk(SmallDisplaySizeQuirk.class, SmallDisplaySizeQuirk.a())) {
            arrayList.add(new SmallDisplaySizeQuirk());
        }
        if (d3Var.shouldEnableQuirk(PreviewUnderExposureQuirk.class, PreviewUnderExposureQuirk.load())) {
            arrayList.add(PreviewUnderExposureQuirk.INSTANCE);
        }
        if (d3Var.shouldEnableQuirk(CaptureSessionShouldUseMrirQuirk.class, CaptureSessionShouldUseMrirQuirk.a())) {
            arrayList.add(new CaptureSessionShouldUseMrirQuirk());
        }
        return arrayList;
    }
}
