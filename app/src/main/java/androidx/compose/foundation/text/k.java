package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.q0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f6084f = new k(0, false, 0, 0, null, 31, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f6089e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDefault$annotations() {
        }

        @NotNull
        public final k getDefault() {
            return k.f6084f;
        }

        public a() {
        }
    }

    public /* synthetic */ k(int i10, boolean z10, int i11, int i12, q0 q0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10, i11, i12, q0Var);
    }

    /* JADX INFO: renamed from: copy-3m2b7yw$default, reason: not valid java name */
    public static /* synthetic */ k m870copy3m2b7yw$default(k kVar, int i10, boolean z10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = kVar.f6085a;
        }
        if ((i13 & 2) != 0) {
            z10 = kVar.f6086b;
        }
        if ((i13 & 4) != 0) {
            i11 = kVar.f6087c;
        }
        if ((i13 & 8) != 0) {
            i12 = kVar.f6088d;
        }
        return kVar.m872copy3m2b7yw(i10, z10, i11, i12);
    }

    /* JADX INFO: renamed from: copy-ij11fho$default, reason: not valid java name */
    public static /* synthetic */ k m871copyij11fho$default(k kVar, int i10, boolean z10, int i11, int i12, q0 q0Var, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = kVar.f6085a;
        }
        if ((i13 & 2) != 0) {
            z10 = kVar.f6086b;
        }
        if ((i13 & 4) != 0) {
            i11 = kVar.f6087c;
        }
        if ((i13 & 8) != 0) {
            i12 = kVar.f6088d;
        }
        if ((i13 & 16) != 0) {
            q0Var = kVar.f6089e;
        }
        q0 q0Var2 = q0Var;
        int i14 = i11;
        return kVar.m873copyij11fho(i10, z10, i14, i12, q0Var2);
    }

    public static /* synthetic */ androidx.compose.ui.text.input.x toImeOptions$foundation_release$default(k kVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = androidx.compose.ui.text.input.x.Companion.getDefault().getSingleLine();
        }
        return kVar.toImeOptions$foundation_release(z10);
    }

    /* JADX INFO: renamed from: copy-3m2b7yw, reason: not valid java name */
    public final /* synthetic */ k m872copy3m2b7yw(int i10, boolean z10, int i11, int i12) {
        return new k(i10, z10, i11, i12, this.f6089e, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ij11fho, reason: not valid java name */
    public final k m873copyij11fho(int i10, boolean z10, int i11, int i12, q0 q0Var) {
        return new k(i10, z10, i11, i12, q0Var, (DefaultConstructorMarker) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return androidx.compose.ui.text.input.b0.m3475equalsimpl0(this.f6085a, kVar.f6085a) && this.f6086b == kVar.f6086b && androidx.compose.ui.text.input.c0.m3490equalsimpl0(this.f6087c, kVar.f6087c) && androidx.compose.ui.text.input.w.m3518equalsimpl0(this.f6088d, kVar.f6088d) && Intrinsics.areEqual(this.f6089e, kVar.f6089e);
    }

    public final boolean getAutoCorrect() {
        return this.f6086b;
    }

    /* JADX INFO: renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m874getCapitalizationIUNYP9k() {
        return this.f6085a;
    }

    /* JADX INFO: renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m875getImeActioneUduSuo() {
        return this.f6088d;
    }

    /* JADX INFO: renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m876getKeyboardTypePjHm6EE() {
        return this.f6087c;
    }

    public final q0 getPlatformImeOptions() {
        return this.f6089e;
    }

    public int hashCode() {
        int iM3476hashCodeimpl = ((((((androidx.compose.ui.text.input.b0.m3476hashCodeimpl(this.f6085a) * 31) + androidx.compose.animation.f.a(this.f6086b)) * 31) + androidx.compose.ui.text.input.c0.m3491hashCodeimpl(this.f6087c)) * 31) + androidx.compose.ui.text.input.w.m3519hashCodeimpl(this.f6088d)) * 31;
        q0 q0Var = this.f6089e;
        return iM3476hashCodeimpl + (q0Var != null ? q0Var.hashCode() : 0);
    }

    @NotNull
    public final androidx.compose.ui.text.input.x toImeOptions$foundation_release(boolean z10) {
        return new androidx.compose.ui.text.input.x(z10, this.f6085a, this.f6086b, this.f6087c, this.f6088d, this.f6089e, (DefaultConstructorMarker) null);
    }

    @NotNull
    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) androidx.compose.ui.text.input.b0.m3477toStringimpl(this.f6085a)) + ", autoCorrect=" + this.f6086b + ", keyboardType=" + ((Object) androidx.compose.ui.text.input.c0.m3492toStringimpl(this.f6087c)) + ", imeAction=" + ((Object) androidx.compose.ui.text.input.w.m3520toStringimpl(this.f6088d)) + ", platformImeOptions=" + this.f6089e + ')';
    }

    public /* synthetic */ k(int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10, i11, i12);
    }

    public k(int i10, boolean z10, int i11, int i12, q0 q0Var) {
        this.f6085a = i10;
        this.f6086b = z10;
        this.f6087c = i11;
        this.f6088d = i12;
        this.f6089e = q0Var;
    }

    public /* synthetic */ k(int i10, boolean z10, int i11, int i12, q0 q0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? androidx.compose.ui.text.input.b0.Companion.m3484getNoneIUNYP9k() : i10, (i13 & 2) != 0 ? true : z10, (i13 & 4) != 0 ? androidx.compose.ui.text.input.c0.Companion.m3510getTextPjHm6EE() : i11, (i13 & 8) != 0 ? androidx.compose.ui.text.input.w.Companion.m3530getDefaulteUduSuo() : i12, (i13 & 16) != 0 ? null : q0Var, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ k(int i10, boolean z10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? androidx.compose.ui.text.input.b0.Companion.m3484getNoneIUNYP9k() : i10, (i13 & 2) != 0 ? true : z10, (i13 & 4) != 0 ? androidx.compose.ui.text.input.c0.Companion.m3510getTextPjHm6EE() : i11, (i13 & 8) != 0 ? androidx.compose.ui.text.input.w.Companion.m3530getDefaulteUduSuo() : i12, (DefaultConstructorMarker) null);
    }

    public k(int i10, boolean z10, int i11, int i12) {
        this(i10, z10, i11, i12, (q0) null, (DefaultConstructorMarker) null);
    }
}
