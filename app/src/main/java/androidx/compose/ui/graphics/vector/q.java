package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.c6;
import androidx.compose.ui.graphics.d6;
import androidx.compose.ui.graphics.e5;
import androidx.compose.ui.graphics.q1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q1 f9077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1 f9079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f9081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f9084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f9085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f9086m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f9087n;

    public /* synthetic */ q(String str, List list, int i10, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i10, q1Var, f10, q1Var2, f11, f12, i11, i12, f13, f14, f15, f16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            return Intrinsics.areEqual(this.f9074a, qVar.f9074a) && Intrinsics.areEqual(this.f9077d, qVar.f9077d) && this.f9078e == qVar.f9078e && Intrinsics.areEqual(this.f9079f, qVar.f9079f) && this.f9080g == qVar.f9080g && this.f9081h == qVar.f9081h && c6.m2378equalsimpl0(this.f9082i, qVar.f9082i) && d6.m2430equalsimpl0(this.f9083j, qVar.f9083j) && this.f9084k == qVar.f9084k && this.f9085l == qVar.f9085l && this.f9086m == qVar.f9086m && this.f9087n == qVar.f9087n && e5.m2461equalsimpl0(this.f9076c, qVar.f9076c) && Intrinsics.areEqual(this.f9075b, qVar.f9075b);
        }
        return false;
    }

    public final q1 getFill() {
        return this.f9077d;
    }

    public final float getFillAlpha() {
        return this.f9078e;
    }

    @NotNull
    public final String getName() {
        return this.f9074a;
    }

    @NotNull
    public final List<f> getPathData() {
        return this.f9075b;
    }

    /* JADX INFO: renamed from: getPathFillType-Rg-k1Os, reason: not valid java name */
    public final int m2793getPathFillTypeRgk1Os() {
        return this.f9076c;
    }

    public final q1 getStroke() {
        return this.f9079f;
    }

    public final float getStrokeAlpha() {
        return this.f9080g;
    }

    /* JADX INFO: renamed from: getStrokeLineCap-KaPHkGw, reason: not valid java name */
    public final int m2794getStrokeLineCapKaPHkGw() {
        return this.f9082i;
    }

    /* JADX INFO: renamed from: getStrokeLineJoin-LxFBmk8, reason: not valid java name */
    public final int m2795getStrokeLineJoinLxFBmk8() {
        return this.f9083j;
    }

    public final float getStrokeLineMiter() {
        return this.f9084k;
    }

    public final float getStrokeLineWidth() {
        return this.f9081h;
    }

    public final float getTrimPathEnd() {
        return this.f9086m;
    }

    public final float getTrimPathOffset() {
        return this.f9087n;
    }

    public final float getTrimPathStart() {
        return this.f9085l;
    }

    public int hashCode() {
        int iHashCode = ((this.f9074a.hashCode() * 31) + this.f9075b.hashCode()) * 31;
        q1 q1Var = this.f9077d;
        int iHashCode2 = (((iHashCode + (q1Var != null ? q1Var.hashCode() : 0)) * 31) + Float.floatToIntBits(this.f9078e)) * 31;
        q1 q1Var2 = this.f9079f;
        return ((((((((((((((((((iHashCode2 + (q1Var2 != null ? q1Var2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.f9080g)) * 31) + Float.floatToIntBits(this.f9081h)) * 31) + c6.m2379hashCodeimpl(this.f9082i)) * 31) + d6.m2431hashCodeimpl(this.f9083j)) * 31) + Float.floatToIntBits(this.f9084k)) * 31) + Float.floatToIntBits(this.f9085l)) * 31) + Float.floatToIntBits(this.f9086m)) * 31) + Float.floatToIntBits(this.f9087n)) * 31) + e5.m2462hashCodeimpl(this.f9076c);
    }

    public /* synthetic */ q(String str, List list, int i10, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? "" : str, list, i10, (i13 & 8) != 0 ? null : q1Var, (i13 & 16) != 0 ? 1.0f : f10, (i13 & 32) != 0 ? null : q1Var2, (i13 & 64) != 0 ? 1.0f : f11, (i13 & 128) != 0 ? 0.0f : f12, (i13 & 256) != 0 ? o.getDefaultStrokeLineCap() : i11, (i13 & 512) != 0 ? o.getDefaultStrokeLineJoin() : i12, (i13 & 1024) != 0 ? 4.0f : f13, (i13 & 2048) != 0 ? 0.0f : f14, (i13 & 4096) != 0 ? 1.0f : f15, (i13 & 8192) != 0 ? 0.0f : f16, null);
    }

    public q(String str, List list, int i10, q1 q1Var, float f10, q1 q1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
        super(null);
        this.f9074a = str;
        this.f9075b = list;
        this.f9076c = i10;
        this.f9077d = q1Var;
        this.f9078e = f10;
        this.f9079f = q1Var2;
        this.f9080g = f11;
        this.f9081h = f12;
        this.f9082i = i11;
        this.f9083j = i12;
        this.f9084k = f13;
        this.f9085l = f14;
        this.f9086m = f15;
        this.f9087n = f16;
    }
}
