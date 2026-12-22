package v2;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes.dex */
public class l implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f46991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s3 f46992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f46993c;

    public l(s3 s3Var, u uVar) {
        this(uVar, s3Var, -1L);
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AeMode getAeMode() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getAeMode() : CameraCaptureMetaData$AeMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AeState getAeState() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getAeState() : CameraCaptureMetaData$AeState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AfMode getAfMode() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getAfMode() : CameraCaptureMetaData$AfMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AfState getAfState() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getAfState() : CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AwbMode getAwbMode() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getAwbMode() : CameraCaptureMetaData$AwbMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AwbState getAwbState() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getAwbState() : CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public /* bridge */ /* synthetic */ CaptureResult getCaptureResult() {
        return t.a(this);
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$FlashState getFlashState() {
        u uVar = this.f46991a;
        return uVar != null ? uVar.getFlashState() : CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public s3 getTagBundle() {
        return this.f46992b;
    }

    @Override // androidx.camera.core.impl.u
    public long getTimestamp() {
        u uVar = this.f46991a;
        if (uVar != null) {
            return uVar.getTimestamp();
        }
        long j10 = this.f46993c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // androidx.camera.core.impl.u
    public /* bridge */ /* synthetic */ void populateExifData(ExifData.b bVar) {
        t.b(this, bVar);
    }

    public l(s3 s3Var, long j10) {
        this(null, s3Var, j10);
    }

    public l(u uVar, s3 s3Var, long j10) {
        this.f46991a = uVar;
        this.f46992b = s3Var;
        this.f46993c = j10;
    }
}
