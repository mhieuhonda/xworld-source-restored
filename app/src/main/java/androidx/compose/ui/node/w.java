package androidx.compose.ui.node;

import androidx.compose.ui.graphics.h6;
import androidx.compose.ui.graphics.m4;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9680g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9674a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9675b = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9681h = 8.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9682i = h6.Companion.m2525getCenterSzJe1aQ();

    public final void copyFrom(@NotNull w wVar) {
        this.f9674a = wVar.f9674a;
        this.f9675b = wVar.f9675b;
        this.f9676c = wVar.f9676c;
        this.f9677d = wVar.f9677d;
        this.f9678e = wVar.f9678e;
        this.f9679f = wVar.f9679f;
        this.f9680g = wVar.f9680g;
        this.f9681h = wVar.f9681h;
        this.f9682i = wVar.f9682i;
    }

    public final boolean hasSameValuesAs(@NotNull w wVar) {
        return this.f9674a == wVar.f9674a && this.f9675b == wVar.f9675b && this.f9676c == wVar.f9676c && this.f9677d == wVar.f9677d && this.f9678e == wVar.f9678e && this.f9679f == wVar.f9679f && this.f9680g == wVar.f9680g && this.f9681h == wVar.f9681h && h6.m2519equalsimpl0(this.f9682i, wVar.f9682i);
    }

    public final void copyFrom(@NotNull m4 m4Var) {
        this.f9674a = m4Var.getScaleX();
        this.f9675b = m4Var.getScaleY();
        this.f9676c = m4Var.getTranslationX();
        this.f9677d = m4Var.getTranslationY();
        this.f9678e = m4Var.getRotationX();
        this.f9679f = m4Var.getRotationY();
        this.f9680g = m4Var.getRotationZ();
        this.f9681h = m4Var.getCameraDistance();
        this.f9682i = m4Var.mo2656getTransformOriginSzJe1aQ();
    }
}
