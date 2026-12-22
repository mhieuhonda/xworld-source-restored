package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes.dex */
public class CameraCaptureFailure {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Reason f2608a;

    public enum Reason {
        ERROR
    }

    public CameraCaptureFailure(Reason reason) {
        this.f2608a = reason;
    }

    public Object getCaptureFailure() {
        return null;
    }

    public Reason getReason() {
        return this.f2608a;
    }
}
