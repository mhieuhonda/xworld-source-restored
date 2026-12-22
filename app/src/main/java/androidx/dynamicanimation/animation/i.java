package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.dynamicanimation.animation.b;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f13668m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f13669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f13670o;

    public i(g gVar) {
        super(gVar);
        this.f13668m = null;
        this.f13669n = Float.MAX_VALUE;
        this.f13670o = false;
    }

    public void animateToFinalPosition(float f10) {
        if (isRunning()) {
            this.f13669n = f10;
            return;
        }
        if (this.f13668m == null) {
            this.f13668m = new j(f10);
        }
        this.f13668m.setFinalPosition(f10);
        start();
    }

    public boolean canSkipToEnd() {
        return this.f13668m.f13672b > androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
    }

    @Override // androidx.dynamicanimation.animation.b
    public void g(float f10) {
    }

    public j getSpring() {
        return this.f13668m;
    }

    @Override // androidx.dynamicanimation.animation.b
    public boolean i(long j10) {
        if (this.f13670o) {
            float f10 = this.f13669n;
            if (f10 != Float.MAX_VALUE) {
                this.f13668m.setFinalPosition(f10);
                this.f13669n = Float.MAX_VALUE;
            }
            this.f13651b = this.f13668m.getFinalPosition();
            this.f13650a = 0.0f;
            this.f13670o = false;
            return true;
        }
        if (this.f13669n != Float.MAX_VALUE) {
            this.f13668m.getFinalPosition();
            long j11 = j10 / 2;
            b.p pVarC = this.f13668m.c(this.f13651b, this.f13650a, j11);
            this.f13668m.setFinalPosition(this.f13669n);
            this.f13669n = Float.MAX_VALUE;
            b.p pVarC2 = this.f13668m.c(pVarC.f13664a, pVarC.f13665b, j11);
            this.f13651b = pVarC2.f13664a;
            this.f13650a = pVarC2.f13665b;
        } else {
            b.p pVarC3 = this.f13668m.c(this.f13651b, this.f13650a, j10);
            this.f13651b = pVarC3.f13664a;
            this.f13650a = pVarC3.f13665b;
        }
        float fMax = Math.max(this.f13651b, this.f13657h);
        this.f13651b = fMax;
        float fMin = Math.min(fMax, this.f13656g);
        this.f13651b = fMin;
        if (!j(fMin, this.f13650a)) {
            return false;
        }
        this.f13651b = this.f13668m.getFinalPosition();
        this.f13650a = 0.0f;
        return true;
    }

    public boolean j(float f10, float f11) {
        return this.f13668m.isAtEquilibrium(f10, f11);
    }

    public final void k() {
        j jVar = this.f13668m;
        if (jVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double finalPosition = jVar.getFinalPosition();
        if (finalPosition > this.f13656g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (finalPosition < this.f13657h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public i setSpring(j jVar) {
        this.f13668m = jVar;
        return this;
    }

    public void skipToEnd() {
        if (!canSkipToEnd()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f13655f) {
            this.f13670o = true;
        }
    }

    @Override // androidx.dynamicanimation.animation.b
    public void start() {
        k();
        this.f13668m.b(c());
        super.start();
    }

    public <K> i(K k10, f fVar) {
        super(k10, fVar);
        this.f13668m = null;
        this.f13669n = Float.MAX_VALUE;
        this.f13670o = false;
    }

    public <K> i(K k10, f fVar, float f10) {
        super(k10, fVar);
        this.f13668m = null;
        this.f13669n = Float.MAX_VALUE;
        this.f13670o = false;
        this.f13668m = new j(f10);
    }
}
