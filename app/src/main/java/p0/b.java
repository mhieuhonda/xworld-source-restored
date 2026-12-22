package p0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final /* synthetic */ e f37344Suddo;

    public b(e eVar) {
        this.f37344Suddo = eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f37344Suddo.Suddo(0, true, ((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
    }
}
