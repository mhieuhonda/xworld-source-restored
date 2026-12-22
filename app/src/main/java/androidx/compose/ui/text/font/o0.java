package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements l {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f10458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0.e f10460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10461e;

    public /* synthetic */ o0(int i10, b0 b0Var, int i11, a0.e eVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, b0Var, i11, eVar, i12);
    }

    /* JADX INFO: renamed from: copy-F3nL8kk$default, reason: not valid java name */
    public static /* synthetic */ o0 m3403copyF3nL8kk$default(o0 o0Var, int i10, b0 b0Var, int i11, int i12, a0.e eVar, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = o0Var.f10457a;
        }
        if ((i13 & 2) != 0) {
            b0Var = o0Var.getWeight();
        }
        if ((i13 & 4) != 0) {
            i11 = o0Var.mo3393getStyle_LCdwA();
        }
        if ((i13 & 8) != 0) {
            i12 = o0Var.mo3392getLoadingStrategyPKNRLFQ();
        }
        if ((i13 & 16) != 0) {
            eVar = o0Var.f10460d;
        }
        a0.e eVar2 = eVar;
        int i14 = i11;
        return o0Var.m3406copyF3nL8kk(i10, b0Var, i14, i12, eVar2);
    }

    /* JADX INFO: renamed from: copy-RetOiIg$default, reason: not valid java name */
    public static /* synthetic */ o0 m3404copyRetOiIg$default(o0 o0Var, int i10, b0 b0Var, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = o0Var.f10457a;
        }
        if ((i12 & 2) != 0) {
            b0Var = o0Var.getWeight();
        }
        if ((i12 & 4) != 0) {
            i11 = o0Var.mo3393getStyle_LCdwA();
        }
        return o0Var.m3407copyRetOiIg(i10, b0Var, i11);
    }

    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ$annotations, reason: not valid java name */
    public static /* synthetic */ void m3405getLoadingStrategyPKNRLFQ$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: copy-F3nL8kk, reason: not valid java name */
    public final o0 m3406copyF3nL8kk(int i10, @NotNull b0 b0Var, int i11, int i12, @NotNull a0.e eVar) {
        return new o0(i10, b0Var, i11, eVar, i12, null);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-RetOiIg, reason: not valid java name */
    public final o0 m3407copyRetOiIg(int i10, @NotNull b0 b0Var, int i11) {
        return m3403copyF3nL8kk$default(this, i10, b0Var, i11, mo3392getLoadingStrategyPKNRLFQ(), null, 16, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f10457a == o0Var.f10457a && Intrinsics.areEqual(getWeight(), o0Var.getWeight()) && x.m3437equalsimpl0(mo3393getStyle_LCdwA(), o0Var.mo3393getStyle_LCdwA()) && Intrinsics.areEqual(this.f10460d, o0Var.f10460d) && v.m3424equalsimpl0(mo3392getLoadingStrategyPKNRLFQ(), o0Var.mo3392getLoadingStrategyPKNRLFQ());
    }

    @Override // androidx.compose.ui.text.font.l
    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ */
    public int mo3392getLoadingStrategyPKNRLFQ() {
        return this.f10461e;
    }

    public final int getResId() {
        return this.f10457a;
    }

    @Override // androidx.compose.ui.text.font.l
    /* JADX INFO: renamed from: getStyle-_-LCdwA */
    public int mo3393getStyle_LCdwA() {
        return this.f10459c;
    }

    @NotNull
    public final a0.e getVariationSettings() {
        return this.f10460d;
    }

    @Override // androidx.compose.ui.text.font.l
    @NotNull
    public b0 getWeight() {
        return this.f10458b;
    }

    public int hashCode() {
        return (((((((this.f10457a * 31) + getWeight().hashCode()) * 31) + x.m3438hashCodeimpl(mo3393getStyle_LCdwA())) * 31) + v.m3425hashCodeimpl(mo3392getLoadingStrategyPKNRLFQ())) * 31) + this.f10460d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceFont(resId=" + this.f10457a + ", weight=" + getWeight() + ", style=" + ((Object) x.m3439toStringimpl(mo3393getStyle_LCdwA())) + ", loadingStrategy=" + ((Object) v.m3426toStringimpl(mo3392getLoadingStrategyPKNRLFQ())) + ')';
    }

    public o0(int i10, b0 b0Var, int i11, a0.e eVar, int i12) {
        this.f10457a = i10;
        this.f10458b = b0Var;
        this.f10459c = i11;
        this.f10460d = eVar;
        this.f10461e = i12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ o0(int i10, b0 b0Var, int i11, a0.e eVar, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        b0 normal = (i13 & 2) != 0 ? b0.Companion.getNormal() : b0Var;
        int iM3444getNormal_LCdwA = (i13 & 4) != 0 ? x.Companion.m3444getNormal_LCdwA() : i11;
        this(i10, normal, iM3444getNormal_LCdwA, (i13 & 8) != 0 ? a0.INSTANCE.m3394Settings6EWAqTQ(normal, iM3444getNormal_LCdwA, new a0.a[0]) : eVar, (i13 & 16) != 0 ? v.Companion.m3428getAsyncPKNRLFQ() : i12, null);
    }
}
