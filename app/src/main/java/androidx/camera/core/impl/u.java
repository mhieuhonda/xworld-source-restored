package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    public static final class a implements u {
        public static u create() {
            return new a();
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$AeMode getAeMode() {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$AeState getAeState() {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$AfMode getAfMode() {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$AfState getAfState() {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$AwbMode getAwbMode() {
            return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$AwbState getAwbState() {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public CaptureResult getCaptureResult() {
            return null;
        }

        @Override // androidx.camera.core.impl.u
        public CameraCaptureMetaData$FlashState getFlashState() {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.u
        public s3 getTagBundle() {
            return s3.emptyBundle();
        }

        @Override // androidx.camera.core.impl.u
        public long getTimestamp() {
            return -1L;
        }

        @Override // androidx.camera.core.impl.u
        public /* bridge */ /* synthetic */ void populateExifData(ExifData.b bVar) {
            t.b(this, bVar);
        }
    }

    CameraCaptureMetaData$AeMode getAeMode();

    CameraCaptureMetaData$AeState getAeState();

    CameraCaptureMetaData$AfMode getAfMode();

    CameraCaptureMetaData$AfState getAfState();

    CameraCaptureMetaData$AwbMode getAwbMode();

    CameraCaptureMetaData$AwbState getAwbState();

    CaptureResult getCaptureResult();

    CameraCaptureMetaData$FlashState getFlashState();

    s3 getTagBundle();

    long getTimestamp();

    void populateExifData(ExifData.b bVar);
}
