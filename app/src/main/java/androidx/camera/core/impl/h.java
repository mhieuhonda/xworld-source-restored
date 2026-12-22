package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2740b;

    public h(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f2739a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f2740b = handler;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e1) {
            e1 e1Var = (e1) obj;
            if (this.f2739a.equals(e1Var.getCameraExecutor()) && this.f2740b.equals(e1Var.getSchedulerHandler())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.e1
    public Executor getCameraExecutor() {
        return this.f2739a;
    }

    @Override // androidx.camera.core.impl.e1
    public Handler getSchedulerHandler() {
        return this.f2740b;
    }

    public int hashCode() {
        return ((this.f2739a.hashCode() ^ 1000003) * 1000003) ^ this.f2740b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f2739a + ", schedulerHandler=" + this.f2740b + "}";
    }
}
