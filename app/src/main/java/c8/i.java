package c8;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceHolder f16529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SurfaceTexture f16530b;

    public i(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalArgumentException("surfaceHolder may not be null");
        }
        this.f16529a = surfaceHolder;
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.f16529a;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.f16530b;
    }

    public void setPreview(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.f16529a;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.f16530b);
        }
    }

    public i(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            this.f16530b = surfaceTexture;
            return;
        }
        throw new IllegalArgumentException("surfaceTexture may not be null");
    }
}
