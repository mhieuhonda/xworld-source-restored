package androidx.camera.core.impl;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f2776a = DesugarCollections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AfState.PASSIVE_FOCUSED, CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_FOCUSED, CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f2777b = DesugarCollections.unmodifiableSet(EnumSet.of(CameraCaptureMetaData$AwbState.CONVERGED, CameraCaptureMetaData$AwbState.UNKNOWN));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f2778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f2779d;

    static {
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState = CameraCaptureMetaData$AeState.CONVERGED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState2 = CameraCaptureMetaData$AeState.FLASH_REQUIRED;
        CameraCaptureMetaData$AeState cameraCaptureMetaData$AeState3 = CameraCaptureMetaData$AeState.UNKNOWN;
        Set setUnmodifiableSet = DesugarCollections.unmodifiableSet(EnumSet.of(cameraCaptureMetaData$AeState, cameraCaptureMetaData$AeState2, cameraCaptureMetaData$AeState3));
        f2778c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(cameraCaptureMetaData$AeState2);
        enumSetCopyOf.remove(cameraCaptureMetaData$AeState3);
        f2779d = DesugarCollections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean is3AConverged(u uVar, boolean z10) {
        boolean z11 = uVar.getAfMode() == CameraCaptureMetaData$AfMode.OFF || f2776a.contains(uVar.getAfState());
        boolean z12 = uVar.getAeMode() == CameraCaptureMetaData$AeMode.OFF;
        boolean z13 = !z10 ? !(z12 || f2778c.contains(uVar.getAeState())) : !(z12 || f2779d.contains(uVar.getAeState()));
        boolean z14 = uVar.getAwbMode() == CameraCaptureMetaData$AwbMode.OFF || f2777b.contains(uVar.getAwbState());
        androidx.camera.core.e2.d("ConvergenceUtils", "checkCaptureResult, AE=" + uVar.getAeState() + " AF =" + uVar.getAfState() + " AWB=" + uVar.getAwbState());
        return z11 && z13 && z14;
    }
}
