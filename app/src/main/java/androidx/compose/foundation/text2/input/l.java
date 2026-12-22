package androidx.compose.foundation.text2.input;

import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Appendable {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f6633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.r f6634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.foundation.text2.input.internal.d f6635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6636d;

    public interface a {
        int getChangeCount();

        /* JADX INFO: renamed from: getOriginalRange--jx7JFs */
        long mo1023getOriginalRangejx7JFs(int i10);

        /* JADX INFO: renamed from: getRange--jx7JFs */
        long mo1024getRangejx7JFs(int i10);
    }

    public l(@NotNull n nVar, androidx.compose.foundation.text2.input.internal.d dVar, @NotNull n nVar2) {
        this.f6633a = nVar2;
        this.f6634b = new androidx.compose.foundation.text2.input.internal.r(nVar);
        this.f6635c = dVar != null ? new androidx.compose.foundation.text2.input.internal.d(dVar) : null;
        this.f6636d = nVar.mo1103getSelectionInCharsd9O1mEE();
    }

    public static /* synthetic */ void replace$foundation_release$default(l lVar, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        lVar.replace$foundation_release(i10, i11, charSequence, i15, i13);
    }

    /* JADX INFO: renamed from: toTextFieldCharSequence-OEnZFl4$foundation_release$default, reason: not valid java name */
    public static /* synthetic */ n m1096toTextFieldCharSequenceOEnZFl4$foundation_release$default(l lVar, d0 d0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d0Var = null;
        }
        return lVar.m1101toTextFieldCharSequenceOEnZFl4$foundation_release(d0Var);
    }

    public final int a(int i10) {
        return i10;
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            f(getLength(), getLength(), charSequence.length());
            androidx.compose.foundation.text2.input.internal.r rVar = this.f6634b;
            androidx.compose.foundation.text2.input.internal.r.replace$default(rVar, rVar.length(), this.f6634b.length(), charSequence, 0, 0, 24, null);
        }
        return this;
    }

    @NotNull
    public final CharSequence asCharSequence() {
        return this.f6634b;
    }

    public final long b(long j10) {
        return e0.TextRange(a(d0.m3328getStartimpl(j10)), a(d0.m3323getEndimpl(j10)));
    }

    public final void c() {
        androidx.compose.foundation.text2.input.internal.d dVar = this.f6635c;
        if (dVar != null) {
            dVar.clearChanges();
        }
    }

    public final char charAt(int i10) {
        return this.f6634b.charAt(i10);
    }

    public final int d(int i10) {
        return i10;
    }

    public final long e(long j10) {
        return e0.TextRange(d(d0.m3328getStartimpl(j10)), d(d0.m3323getEndimpl(j10)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i10, int i11, int i12) {
        int i13;
        androidx.compose.foundation.text2.input.internal.d dVar = this.f6635c;
        if (dVar == null) {
            dVar = new androidx.compose.foundation.text2.input.internal.d(null, 1, 0 == true ? 1 : 0);
            this.f6635c = dVar;
        }
        dVar.trackChange(i10, i11, i12);
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int iM3326getMinimpl = d0.m3326getMinimpl(this.f6636d);
        int iM3325getMaximpl = d0.m3325getMaximpl(this.f6636d);
        if (iM3325getMaximpl < iMin) {
            return;
        }
        if (iM3326getMinimpl <= iMin && iMax <= iM3325getMaximpl) {
            i13 = i12 - (iMax - iMin);
            if (iM3326getMinimpl == iM3325getMaximpl) {
                iM3326getMinimpl += i13;
            }
            iMin = iM3325getMaximpl + i13;
        } else if (iM3326getMinimpl > iMin && iM3325getMaximpl < iMax) {
            iMin += i12;
            iM3326getMinimpl = iMin;
        } else if (iM3326getMinimpl >= iMax) {
            i13 = i12 - (iMax - iMin);
            iM3326getMinimpl += i13;
            iMin = iM3325getMaximpl + i13;
        } else if (iMin < iM3326getMinimpl) {
            iM3326getMinimpl = iMin + i12;
            i13 = i12 - (iMax - iMin);
            iMin = iM3325getMaximpl + i13;
        }
        this.f6636d = e0.TextRange(iM3326getMinimpl, iMin);
    }

    public final void g(int i10, boolean z10, boolean z11, boolean z12) {
        int iA = z10 ? 0 : -1;
        int length = z11 ? getLength() : getLength() + 1;
        if (z12) {
            iA = a(iA);
            length = a(length);
        }
        if (iA > i10 || i10 >= length) {
            throw new IllegalArgumentException(("Expected " + i10 + " to be in [" + iA + ", " + length + ") " + (z12 ? "codepoints" : "chars")).toString());
        }
    }

    @NotNull
    public final a getChanges() {
        androidx.compose.foundation.text2.input.internal.d dVar = this.f6635c;
        return dVar != null ? dVar : c.INSTANCE;
    }

    public final int getCodepointLength() {
        return Character.codePointCount(this.f6634b, 0, getLength());
    }

    public final int getLength() {
        return this.f6634b.length();
    }

    /* JADX INFO: renamed from: getSelectionInChars-d9O1mEE, reason: not valid java name */
    public final long m1097getSelectionInCharsd9O1mEE() {
        return this.f6636d;
    }

    /* JADX INFO: renamed from: getSelectionInCodepoints-d9O1mEE, reason: not valid java name */
    public final long m1098getSelectionInCodepointsd9O1mEE() {
        return b(this.f6636d);
    }

    public final void h(long j10, boolean z10) {
        long jTextRange = e0.TextRange(0, getLength());
        if (z10) {
            jTextRange = b(jTextRange);
        }
        if (d0.m3318contains5zctL8(jTextRange, j10)) {
            return;
        }
        throw new IllegalArgumentException(("Expected " + ((Object) d0.m3331toStringimpl(j10)) + " to be in " + ((Object) d0.m3331toStringimpl(jTextRange)) + " (" + (z10 ? "codepoints" : "chars") + ')').toString());
    }

    public final boolean hasSelection() {
        return !d0.m3322getCollapsedimpl(this.f6636d);
    }

    public final void placeCursorAfterCharAt(int i10) {
        g(i10, false, true, false);
        this.f6636d = e0.TextRange(kotlin.ranges.f.coerceAtMost(i10 + 1, getLength()));
    }

    public final void placeCursorAfterCodepointAt(int i10) {
        g(i10, false, true, true);
        this.f6636d = e0.TextRange(d(kotlin.ranges.f.coerceAtMost(i10 + 1, getCodepointLength())));
    }

    public final void placeCursorBeforeCharAt(int i10) {
        g(i10, true, false, false);
        this.f6636d = e0.TextRange(i10);
    }

    public final void placeCursorBeforeCodepointAt(int i10) {
        g(i10, true, false, true);
        this.f6636d = e0.TextRange(d(i10));
    }

    public final void replace(int i10, int i11, @NotNull CharSequence charSequence) {
        replace$foundation_release(i10, i11, charSequence, 0, charSequence.length());
    }

    public final void replace$foundation_release(int i10, int i11, @NotNull CharSequence charSequence, int i12, int i13) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("Expected start=" + i10 + " <= end=" + i11).toString());
        }
        if (i12 <= i13) {
            f(i10, i11, i13 - i12);
            this.f6634b.replace(i10, i11, charSequence, i12, i13);
            return;
        }
        throw new IllegalArgumentException(("Expected textStart=" + i12 + " <= textEnd=" + i13).toString());
    }

    public final void revertAllChanges() {
        replace(0, getLength(), this.f6633a.toString());
        this.f6636d = this.f6633a.mo1103getSelectionInCharsd9O1mEE();
        c();
    }

    /* JADX INFO: renamed from: selectCharsIn-5zc-tL8, reason: not valid java name */
    public final void m1099selectCharsIn5zctL8(long j10) {
        h(j10, false);
        this.f6636d = j10;
    }

    /* JADX INFO: renamed from: selectCodepointsIn-5zc-tL8, reason: not valid java name */
    public final void m1100selectCodepointsIn5zctL8(long j10) {
        h(j10, true);
        this.f6636d = e(j10);
    }

    public final void setTextIfChanged$foundation_release(@NotNull CharSequence charSequence) {
        int i10;
        int i11;
        androidx.compose.foundation.text2.input.internal.r rVar = this.f6634b;
        int length = rVar.length();
        int length2 = charSequence.length();
        boolean z10 = false;
        if (rVar.length() <= 0 || charSequence.length() <= 0) {
            i10 = 0;
            i11 = 0;
        } else {
            int i12 = 0;
            int i13 = 0;
            boolean z11 = false;
            while (true) {
                if (!z10) {
                    if (rVar.charAt(i12) == charSequence.charAt(i13)) {
                        i12++;
                        i13++;
                    } else {
                        z10 = true;
                    }
                }
                if (!z11) {
                    if (rVar.charAt(length - 1) == charSequence.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z11 = true;
                    }
                }
                if (i12 >= length || i13 >= length2 || (z10 && z11)) {
                    break;
                }
            }
            i10 = i12;
            i11 = i13;
        }
        int i14 = length;
        int i15 = length2;
        if (i10 < i14 || i11 < i15) {
            replace$foundation_release(i10, i14, charSequence, i11, i15);
        }
    }

    @NotNull
    public String toString() {
        return this.f6634b.toString();
    }

    @NotNull
    /* JADX INFO: renamed from: toTextFieldCharSequence-OEnZFl4$foundation_release, reason: not valid java name */
    public final n m1101toTextFieldCharSequenceOEnZFl4$foundation_release(d0 d0Var) {
        return o.m1104TextFieldCharSequence3r_uNRQ(this.f6634b.toString(), this.f6636d, d0Var);
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence != null) {
            f(getLength(), getLength(), i11 - i10);
            androidx.compose.foundation.text2.input.internal.r rVar = this.f6634b;
            androidx.compose.foundation.text2.input.internal.r.replace$default(rVar, rVar.length(), this.f6634b.length(), charSequence.subSequence(i10, i11), 0, 0, 24, null);
        }
        return this;
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(char c10) {
        f(getLength(), getLength(), 1);
        androidx.compose.foundation.text2.input.internal.r rVar = this.f6634b;
        androidx.compose.foundation.text2.input.internal.r.replace$default(rVar, rVar.length(), this.f6634b.length(), String.valueOf(c10), 0, 0, 24, null);
        return this;
    }

    public /* synthetic */ l(n nVar, androidx.compose.foundation.text2.input.internal.d dVar, n nVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, (i10 & 2) != 0 ? null : dVar, (i10 & 4) != 0 ? nVar : nVar2);
    }
}
