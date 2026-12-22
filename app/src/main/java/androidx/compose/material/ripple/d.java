package androidx.compose.material.ripple;

import org.jetbrains.annotations.NotNull;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f6722a = o4.i.m5602constructorimpl(10);

    /* JADX INFO: renamed from: getRippleEndRadius-cSwnlzA, reason: not valid java name */
    public static final float m1124getRippleEndRadiuscSwnlzA(@NotNull o4.e eVar, boolean z10, long j10) {
        float fM6845getDistanceimpl = z3.f.m6845getDistanceimpl(z3.g.Offset(l.m6916getWidthimpl(j10), l.m6913getHeightimpl(j10))) / 2.0f;
        return z10 ? fM6845getDistanceimpl + eVar.mo29toPx0680j_4(f6722a) : fM6845getDistanceimpl;
    }

    /* JADX INFO: renamed from: getRippleStartRadius-uvyYCjk, reason: not valid java name */
    public static final float m1125getRippleStartRadiusuvyYCjk(long j10) {
        return Math.max(l.m6916getWidthimpl(j10), l.m6913getHeightimpl(j10)) * 0.3f;
    }
}
