package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f10466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f10467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10470e;

    public /* synthetic */ t0(m mVar, b0 b0Var, int i10, int i11, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, b0Var, i10, i11, obj);
    }

    /* JADX INFO: renamed from: copy-e1PVR60$default, reason: not valid java name */
    public static /* synthetic */ t0 m3416copye1PVR60$default(t0 t0Var, m mVar, b0 b0Var, int i10, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            mVar = t0Var.f10466a;
        }
        if ((i12 & 2) != 0) {
            b0Var = t0Var.f10467b;
        }
        if ((i12 & 4) != 0) {
            i10 = t0Var.f10468c;
        }
        if ((i12 & 8) != 0) {
            i11 = t0Var.f10469d;
        }
        if ((i12 & 16) != 0) {
            obj = t0Var.f10470e;
        }
        Object obj3 = obj;
        int i13 = i10;
        return t0Var.m3419copye1PVR60(mVar, b0Var, i13, i11, obj3);
    }

    public final m component1() {
        return this.f10466a;
    }

    @NotNull
    public final b0 component2() {
        return this.f10467b;
    }

    /* JADX INFO: renamed from: component3-_-LCdwA, reason: not valid java name */
    public final int m3417component3_LCdwA() {
        return this.f10468c;
    }

    /* JADX INFO: renamed from: component4-GVVA2EU, reason: not valid java name */
    public final int m3418component4GVVA2EU() {
        return this.f10469d;
    }

    public final Object component5() {
        return this.f10470e;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-e1PVR60, reason: not valid java name */
    public final t0 m3419copye1PVR60(m mVar, @NotNull b0 b0Var, int i10, int i11, Object obj) {
        return new t0(mVar, b0Var, i10, i11, obj, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.areEqual(this.f10466a, t0Var.f10466a) && Intrinsics.areEqual(this.f10467b, t0Var.f10467b) && x.m3437equalsimpl0(this.f10468c, t0Var.f10468c) && y.m3448equalsimpl0(this.f10469d, t0Var.f10469d) && Intrinsics.areEqual(this.f10470e, t0Var.f10470e);
    }

    public final m getFontFamily() {
        return this.f10466a;
    }

    /* JADX INFO: renamed from: getFontStyle-_-LCdwA, reason: not valid java name */
    public final int m3420getFontStyle_LCdwA() {
        return this.f10468c;
    }

    /* JADX INFO: renamed from: getFontSynthesis-GVVA2EU, reason: not valid java name */
    public final int m3421getFontSynthesisGVVA2EU() {
        return this.f10469d;
    }

    @NotNull
    public final b0 getFontWeight() {
        return this.f10467b;
    }

    public final Object getResourceLoaderCacheKey() {
        return this.f10470e;
    }

    public int hashCode() {
        m mVar = this.f10466a;
        int iHashCode = (((((((mVar == null ? 0 : mVar.hashCode()) * 31) + this.f10467b.hashCode()) * 31) + x.m3438hashCodeimpl(this.f10468c)) * 31) + y.m3449hashCodeimpl(this.f10469d)) * 31;
        Object obj = this.f10470e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.f10466a + ", fontWeight=" + this.f10467b + ", fontStyle=" + ((Object) x.m3439toStringimpl(this.f10468c)) + ", fontSynthesis=" + ((Object) y.m3452toStringimpl(this.f10469d)) + ", resourceLoaderCacheKey=" + this.f10470e + ')';
    }

    public t0(m mVar, b0 b0Var, int i10, int i11, Object obj) {
        this.f10466a = mVar;
        this.f10467b = b0Var;
        this.f10468c = i10;
        this.f10469d = i11;
        this.f10470e = obj;
    }
}
