package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.utils.ExifData;
import java.nio.BufferUnderflowException;

/* JADX INFO: loaded from: classes.dex */
public class i implements androidx.camera.core.impl.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.s3 f2007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CaptureResult f2008b;

    public i(androidx.camera.core.impl.s3 s3Var, CaptureResult captureResult) {
        this.f2007a = s3Var;
        this.f2008b = captureResult;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AeMode getAeMode() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? CameraCaptureMetaData$AeMode.UNKNOWN : Build.VERSION.SDK_INT >= 28 ? CameraCaptureMetaData$AeMode.ON_EXTERNAL_FLASH : CameraCaptureMetaData$AeMode.UNKNOWN : CameraCaptureMetaData$AeMode.ON_AUTO_FLASH_REDEYE : CameraCaptureMetaData$AeMode.ON_ALWAYS_FLASH : CameraCaptureMetaData$AeMode.ON_AUTO_FLASH : CameraCaptureMetaData$AeMode.ON : CameraCaptureMetaData$AeMode.OFF;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AeState getAeState() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData$AeState.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return CameraCaptureMetaData$AeState.CONVERGED;
            }
            if (iIntValue == 3) {
                return CameraCaptureMetaData$AeState.LOCKED;
            }
            if (iIntValue == 4) {
                return CameraCaptureMetaData$AeState.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                androidx.camera.core.e2.e("C2CameraCaptureResult", "Undefined ae state: " + num);
                return CameraCaptureMetaData$AeState.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AeState.SEARCHING;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AfMode getAfMode() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return CameraCaptureMetaData$AfMode.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return CameraCaptureMetaData$AfMode.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                androidx.camera.core.e2.e("C2CameraCaptureResult", "Undefined af mode: " + num);
                return CameraCaptureMetaData$AfMode.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AfMode.OFF;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AfState getAfState() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                androidx.camera.core.e2.e("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AwbMode getAwbMode() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }
        switch (num.intValue()) {
        }
        return CameraCaptureMetaData$AwbMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$AwbState getAwbState() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData$AwbState.INACTIVE;
        }
        if (iIntValue == 1) {
            return CameraCaptureMetaData$AwbState.METERING;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData$AwbState.CONVERGED;
        }
        if (iIntValue == 3) {
            return CameraCaptureMetaData$AwbState.LOCKED;
        }
        androidx.camera.core.e2.e("C2CameraCaptureResult", "Undefined awb state: " + num);
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public CaptureResult getCaptureResult() {
        return this.f2008b;
    }

    @Override // androidx.camera.core.impl.u
    public CameraCaptureMetaData$FlashState getFlashState() {
        Integer num = (Integer) this.f2008b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return CameraCaptureMetaData$FlashState.NONE;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData$FlashState.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return CameraCaptureMetaData$FlashState.FIRED;
        }
        androidx.camera.core.e2.e("C2CameraCaptureResult", "Undefined flash state: " + num);
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.u
    public androidx.camera.core.impl.s3 getTagBundle() {
        return this.f2007a;
    }

    @Override // androidx.camera.core.impl.u
    public long getTimestamp() {
        Long l10 = (Long) this.f2008b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // androidx.camera.core.impl.u
    public void populateExifData(ExifData.b bVar) {
        Integer num;
        androidx.camera.core.impl.t.b(this, bVar);
        try {
            Integer num2 = (Integer) this.f2008b.get(CaptureResult.JPEG_ORIENTATION);
            if (num2 != null) {
                bVar.setOrientationDegrees(num2.intValue());
            }
        } catch (BufferUnderflowException unused) {
            androidx.camera.core.e2.w("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f2008b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.setExposureTimeNanos(l10.longValue());
        }
        Float f10 = (Float) this.f2008b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.setLensFNumber(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.f2008b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.f2008b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            bVar.setIso(numValueOf.intValue());
        }
        Float f11 = (Float) this.f2008b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.setFocalLength(f11.floatValue());
        }
        Integer num3 = (Integer) this.f2008b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (num3.intValue() == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            bVar.setWhiteBalanceMode(whiteBalanceMode);
        }
    }

    public i(CaptureResult captureResult) {
        this(androidx.camera.core.impl.s3.emptyBundle(), captureResult);
    }
}
