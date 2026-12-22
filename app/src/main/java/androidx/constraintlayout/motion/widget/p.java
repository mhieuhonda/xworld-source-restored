package androidx.constraintlayout.motion.widget;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public abstract float getInterpolation(float f10);

    public abstract float getVelocity();
}
