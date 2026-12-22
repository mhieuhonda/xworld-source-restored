package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.b0;
import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f6637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f6639c;

    public /* synthetic */ p(CharSequence charSequence, long j10, d0 d0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, j10, d0Var);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    @Override // androidx.compose.foundation.text2.input.n
    public boolean contentEquals(@NotNull CharSequence charSequence) {
        return z.contentEquals(this.f6637a, charSequence);
    }

    @Override // androidx.compose.foundation.text2.input.n
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return d0.m3321equalsimpl0(mo1103getSelectionInCharsd9O1mEE(), pVar.mo1103getSelectionInCharsd9O1mEE()) && Intrinsics.areEqual(mo1102getCompositionInCharsMzsxiRA(), pVar.mo1102getCompositionInCharsMzsxiRA()) && contentEquals(pVar.f6637a);
    }

    public char get(int i10) {
        return this.f6637a.charAt(i10);
    }

    @Override // androidx.compose.foundation.text2.input.n
    /* JADX INFO: renamed from: getCompositionInChars-MzsxiRA */
    public d0 mo1102getCompositionInCharsMzsxiRA() {
        return this.f6639c;
    }

    public int getLength() {
        return this.f6637a.length();
    }

    @Override // androidx.compose.foundation.text2.input.n
    /* JADX INFO: renamed from: getSelectionInChars-d9O1mEE */
    public long mo1103getSelectionInCharsd9O1mEE() {
        return this.f6638b;
    }

    @Override // androidx.compose.foundation.text2.input.n
    public int hashCode() {
        int iHashCode = ((this.f6637a.hashCode() * 31) + d0.m3329hashCodeimpl(mo1103getSelectionInCharsd9O1mEE())) * 31;
        d0 d0VarMo1102getCompositionInCharsMzsxiRA = mo1102getCompositionInCharsMzsxiRA();
        return iHashCode + (d0VarMo1102getCompositionInCharsMzsxiRA != null ? d0.m3329hashCodeimpl(d0VarMo1102getCompositionInCharsMzsxiRA.m3332unboximpl()) : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int i10, int i11) {
        return this.f6637a.subSequence(i10, i11);
    }

    public final void toCharArray(@NotNull char[] cArr, int i10, int i11, int i12) {
        b0.toCharArray(this.f6637a, cArr, i10, i11, i12);
    }

    @Override // androidx.compose.foundation.text2.input.n, java.lang.CharSequence
    @NotNull
    public String toString() {
        return this.f6637a.toString();
    }

    public p(CharSequence charSequence, long j10, d0 d0Var) {
        this.f6637a = charSequence;
        this.f6638b = e0.m3342coerceIn8ffj60Q(j10, 0, charSequence.length());
        this.f6639c = d0Var != null ? d0.m3316boximpl(e0.m3342coerceIn8ffj60Q(d0Var.m3332unboximpl(), 0, charSequence.length())) : null;
    }
}
