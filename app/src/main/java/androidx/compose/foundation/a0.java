package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4776b;

    public a0(@NotNull Context context) {
        super(context);
        this.f4775a = o4.a.Density(context).mo29toPx0680j_4(o4.i.m5602constructorimpl(1));
    }

    @Override // android.widget.EdgeEffect
    public void onAbsorb(int i10) {
        this.f4776b = 0.0f;
        super.onAbsorb(i10);
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f10, float f11) {
        this.f4776b = 0.0f;
        super.onPull(f10, f11);
    }

    @Override // android.widget.EdgeEffect
    public void onRelease() {
        this.f4776b = 0.0f;
        super.onRelease();
    }

    public final void releaseWithOppositeDelta(float f10) {
        float f11 = this.f4776b + f10;
        this.f4776b = f11;
        if (Math.abs(f11) > this.f4775a) {
            onRelease();
        }
    }

    @Override // android.widget.EdgeEffect
    public void onPull(float f10) {
        this.f4776b = 0.0f;
        super.onPull(f10);
    }
}
