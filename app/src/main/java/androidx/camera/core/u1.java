package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes.dex */
public interface u1 {
    int getFlashState();

    int getRotationDegrees();

    Matrix getSensorToBufferTransformMatrix();

    s3 getTagBundle();

    long getTimestamp();

    void populateExifData(ExifData.b bVar);
}
