package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.q;
import androidx.constraintlayout.core.motion.utils.s;
import androidx.constraintlayout.core.motion.utils.t;
import androidx.constraintlayout.motion.widget.p;

/* JADX INFO: loaded from: classes3.dex */
public class b extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f11476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f11477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s f11478c;

    public b() {
        t tVar = new t();
        this.f11476a = tVar;
        this.f11478c = tVar;
    }

    public void config(float f10, float f11, float f12, float f13, float f14, float f15) {
        t tVar = this.f11476a;
        this.f11478c = tVar;
        tVar.config(f10, f11, f12, f13, f14, f15);
    }

    public String debug(String str, float f10) {
        return this.f11478c.debug(str, f10);
    }

    @Override // androidx.constraintlayout.motion.widget.p, android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return this.f11478c.getInterpolation(f10);
    }

    public float getVelocity(float f10) {
        return this.f11478c.getVelocity(f10);
    }

    public boolean isStopped() {
        return this.f11478c.isStopped();
    }

    public void springConfig(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        if (this.f11477b == null) {
            this.f11477b = new q();
        }
        q qVar = this.f11477b;
        this.f11478c = qVar;
        qVar.springConfig(f10, f11, f12, f13, f14, f15, f16, i10);
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public float getVelocity() {
        return this.f11478c.getVelocity();
    }
}
