package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class x {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f10600g = new x(false, 0, false, 0, 0, null, 63, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f10606f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x getDefault() {
            return x.f10600g;
        }

        public a() {
        }
    }

    public /* synthetic */ x(boolean z10, int i10, boolean z11, int i11, int i12, q0 q0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12, q0Var);
    }

    /* JADX INFO: renamed from: copy-YTHSh70$default, reason: not valid java name */
    public static /* synthetic */ x m3538copyYTHSh70$default(x xVar, boolean z10, int i10, boolean z11, int i11, int i12, q0 q0Var, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = xVar.f10601a;
        }
        if ((i13 & 2) != 0) {
            i10 = xVar.f10602b;
        }
        if ((i13 & 4) != 0) {
            z11 = xVar.f10603c;
        }
        if ((i13 & 8) != 0) {
            i11 = xVar.f10604d;
        }
        if ((i13 & 16) != 0) {
            i12 = xVar.f10605e;
        }
        if ((i13 & 32) != 0) {
            q0Var = xVar.f10606f;
        }
        int i14 = i12;
        q0 q0Var2 = q0Var;
        return xVar.m3540copyYTHSh70(z10, i10, z11, i11, i14, q0Var2);
    }

    /* JADX INFO: renamed from: copy-uxg59PA$default, reason: not valid java name */
    public static /* synthetic */ x m3539copyuxg59PA$default(x xVar, boolean z10, int i10, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = xVar.f10601a;
        }
        if ((i13 & 2) != 0) {
            i10 = xVar.f10602b;
        }
        if ((i13 & 4) != 0) {
            z11 = xVar.f10603c;
        }
        if ((i13 & 8) != 0) {
            i11 = xVar.f10604d;
        }
        if ((i13 & 16) != 0) {
            i12 = xVar.f10605e;
        }
        int i14 = i12;
        boolean z12 = z11;
        return xVar.m3541copyuxg59PA(z10, i10, z12, i11, i14);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-YTHSh70, reason: not valid java name */
    public final x m3540copyYTHSh70(boolean z10, int i10, boolean z11, int i11, int i12, q0 q0Var) {
        return new x(z10, i10, z11, i11, i12, q0Var, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: copy-uxg59PA, reason: not valid java name */
    public final /* synthetic */ x m3541copyuxg59PA(boolean z10, int i10, boolean z11, int i11, int i12) {
        return new x(z10, i10, z11, i11, i12, this.f10606f, (DefaultConstructorMarker) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f10601a == xVar.f10601a && b0.m3475equalsimpl0(this.f10602b, xVar.f10602b) && this.f10603c == xVar.f10603c && c0.m3490equalsimpl0(this.f10604d, xVar.f10604d) && w.m3518equalsimpl0(this.f10605e, xVar.f10605e) && Intrinsics.areEqual(this.f10606f, xVar.f10606f);
    }

    public final boolean getAutoCorrect() {
        return this.f10603c;
    }

    /* JADX INFO: renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m3542getCapitalizationIUNYP9k() {
        return this.f10602b;
    }

    /* JADX INFO: renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m3543getImeActioneUduSuo() {
        return this.f10605e;
    }

    /* JADX INFO: renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m3544getKeyboardTypePjHm6EE() {
        return this.f10604d;
    }

    public final q0 getPlatformImeOptions() {
        return this.f10606f;
    }

    public final boolean getSingleLine() {
        return this.f10601a;
    }

    public int hashCode() {
        int iA = ((((((((androidx.compose.animation.f.a(this.f10601a) * 31) + b0.m3476hashCodeimpl(this.f10602b)) * 31) + androidx.compose.animation.f.a(this.f10603c)) * 31) + c0.m3491hashCodeimpl(this.f10604d)) * 31) + w.m3519hashCodeimpl(this.f10605e)) * 31;
        q0 q0Var = this.f10606f;
        return iA + (q0Var != null ? q0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImeOptions(singleLine=" + this.f10601a + ", capitalization=" + ((Object) b0.m3477toStringimpl(this.f10602b)) + ", autoCorrect=" + this.f10603c + ", keyboardType=" + ((Object) c0.m3492toStringimpl(this.f10604d)) + ", imeAction=" + ((Object) w.m3520toStringimpl(this.f10605e)) + ", platformImeOptions=" + this.f10606f + ')';
    }

    public /* synthetic */ x(boolean z10, int i10, boolean z11, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12);
    }

    public x(boolean z10, int i10, boolean z11, int i11, int i12, q0 q0Var) {
        this.f10601a = z10;
        this.f10602b = i10;
        this.f10603c = z11;
        this.f10604d = i11;
        this.f10605e = i12;
        this.f10606f = q0Var;
    }

    public /* synthetic */ x(boolean z10, int i10, boolean z11, int i11, int i12, q0 q0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? b0.Companion.m3484getNoneIUNYP9k() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? c0.Companion.m3510getTextPjHm6EE() : i11, (i13 & 16) != 0 ? w.Companion.m3530getDefaulteUduSuo() : i12, (i13 & 32) != 0 ? null : q0Var, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ x(boolean z10, int i10, boolean z11, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? b0.Companion.m3484getNoneIUNYP9k() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? c0.Companion.m3510getTextPjHm6EE() : i11, (i13 & 16) != 0 ? w.Companion.m3530getDefaulteUduSuo() : i12, (DefaultConstructorMarker) null);
    }

    public x(boolean z10, int i10, boolean z11, int i11, int i12) {
        this(z10, i10, z11, i11, i12, (q0) null, (DefaultConstructorMarker) null);
    }
}
