package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraInternal;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface c3 extends Closeable {

    public static abstract class a {
        public static a of(Size size, Rect rect, CameraInternal cameraInternal, int i10, boolean z10) {
            return new j(size, rect, cameraInternal, i10, z10);
        }

        public abstract CameraInternal getCameraInternal();

        public abstract Rect getInputCropRect();

        public abstract Size getInputSize();

        public abstract boolean getMirroring();

        public abstract int getRotationDegrees();
    }

    public static abstract class b {
        public static final int EVENT_REQUEST_CLOSE = 0;

        public static b of(int i10, c3 c3Var) {
            return new k(i10, c3Var);
        }

        public abstract int getEventCode();

        public abstract c3 getSurfaceOutput();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getFormat();

    Matrix getSensorToBufferTransform();

    Size getSize();

    Surface getSurface(Executor executor, androidx.core.util.b bVar);

    int getTargets();

    void updateTransformMatrix(float[] fArr, float[] fArr2);

    void updateTransformMatrix(float[] fArr, float[] fArr2, boolean z10);
}
