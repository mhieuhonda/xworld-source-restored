package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.t2;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements t2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f2999d;

    public w0(long j10, int i10, Throwable th2) {
        this.f2998c = SystemClock.elapsedRealtime() - j10;
        this.f2997b = i10;
        if (th2 instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f2996a = 2;
            this.f2999d = th2;
            return;
        }
        if (!(th2 instanceof InitializationException)) {
            this.f2996a = 0;
            this.f2999d = th2;
            return;
        }
        Throwable cause = th2.getCause();
        th2 = cause != null ? cause : th2;
        this.f2999d = th2;
        if (th2 instanceof CameraUnavailableException) {
            this.f2996a = 2;
        } else if (th2 instanceof IllegalArgumentException) {
            this.f2996a = 1;
        } else {
            this.f2996a = 0;
        }
    }

    @Override // androidx.camera.core.t2.b
    public Throwable getCause() {
        return this.f2999d;
    }

    @Override // androidx.camera.core.t2.b
    public long getExecutedTimeInMillis() {
        return this.f2998c;
    }

    @Override // androidx.camera.core.t2.b
    public int getNumOfAttempts() {
        return this.f2997b;
    }

    @Override // androidx.camera.core.t2.b
    public int getStatus() {
        return this.f2996a;
    }
}
