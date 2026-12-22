package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final int NOWHERE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f6536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f6537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6541f;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ l(androidx.compose.ui.text.c cVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j10);
    }

    public final void a(int i10, int i11) {
        if (i10 < 0 || i10 > this.f6536a.length()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f6536a.length());
        }
        if (i11 < 0 || i11 > this.f6536a.length()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f6536a.length());
        }
    }

    public final void b(int i10) {
        if (i10 >= 0) {
            this.f6539d = i10;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i10).toString());
    }

    public final void c(int i10) {
        if (i10 >= 0) {
            this.f6538c = i10;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i10).toString());
    }

    public final void commitComposition() {
        this.f6540e = -1;
        this.f6541f = -1;
    }

    public final void delete(int i10, int i11) {
        a(i10, i11);
        long jTextRange = e0.TextRange(i10, i11);
        this.f6537b.trackChange(i10, i11, 0);
        r.replace$default(this.f6536a, d0.m3326getMinimpl(jTextRange), d0.m3325getMaximpl(jTextRange), "", 0, 0, 24, null);
        long jM1050updateRangeAfterDeletepWDy79M = m.m1050updateRangeAfterDeletepWDy79M(e0.TextRange(this.f6538c, this.f6539d), jTextRange);
        c(d0.m3328getStartimpl(jM1050updateRangeAfterDeletepWDy79M));
        b(d0.m3323getEndimpl(jM1050updateRangeAfterDeletepWDy79M));
        if (hasComposition()) {
            long jM1050updateRangeAfterDeletepWDy79M2 = m.m1050updateRangeAfterDeletepWDy79M(e0.TextRange(this.f6540e, this.f6541f), jTextRange);
            if (d0.m3322getCollapsedimpl(jM1050updateRangeAfterDeletepWDy79M2)) {
                commitComposition();
            } else {
                this.f6540e = d0.m3326getMinimpl(jM1050updateRangeAfterDeletepWDy79M2);
                this.f6541f = d0.m3325getMaximpl(jM1050updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get(int i10) {
        return this.f6536a.charAt(i10);
    }

    @NotNull
    public final d getChangeTracker() {
        return this.f6537b;
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final d0 m1048getCompositionMzsxiRA() {
        if (hasComposition()) {
            return d0.m3316boximpl(e0.TextRange(this.f6540e, this.f6541f));
        }
        return null;
    }

    public final int getCompositionEnd() {
        return this.f6541f;
    }

    public final int getCompositionStart() {
        return this.f6540e;
    }

    public final int getCursor() {
        int i10 = this.f6538c;
        int i11 = this.f6539d;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final int getLength() {
        return this.f6536a.length();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1049getSelectiond9O1mEE() {
        return e0.TextRange(this.f6538c, this.f6539d);
    }

    public final int getSelectionEnd() {
        return this.f6539d;
    }

    public final int getSelectionStart() {
        return this.f6538c;
    }

    public final boolean hasComposition() {
        return this.f6540e != -1;
    }

    public final void replace(int i10, int i11, @NotNull CharSequence charSequence) {
        a(i10, i11);
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i12 = 0;
        int i13 = iMin;
        while (i13 < iMax && i12 < charSequence.length() && charSequence.charAt(i12) == this.f6536a.charAt(i13)) {
            i12++;
            i13++;
        }
        int length = charSequence.length();
        int i14 = iMax;
        while (i14 > iMin && length > i12 && charSequence.charAt(length - 1) == this.f6536a.charAt(i14 - 1)) {
            length--;
            i14--;
        }
        this.f6537b.trackChange(i13, i14, length - i12);
        r.replace$default(this.f6536a, iMin, iMax, charSequence, 0, 0, 24, null);
        c(charSequence.length() + iMin);
        b(iMin + charSequence.length());
        this.f6540e = -1;
        this.f6541f = -1;
    }

    public final void setComposition(int i10, int i11) {
        if (i10 < 0 || i10 > this.f6536a.length()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f6536a.length());
        }
        if (i11 < 0 || i11 > this.f6536a.length()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f6536a.length());
        }
        if (i10 < i11) {
            this.f6540e = i10;
            this.f6541f = i11;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + i10 + " > " + i11);
    }

    public final void setCursor(int i10) {
        setSelection(i10, i10);
    }

    public final void setSelection(int i10, int i11) {
        int iCoerceIn = kotlin.ranges.f.coerceIn(i10, 0, getLength());
        int iCoerceIn2 = kotlin.ranges.f.coerceIn(i11, 0, getLength());
        c(iCoerceIn);
        b(iCoerceIn2);
    }

    @NotNull
    public final androidx.compose.ui.text.c toAnnotatedString() {
        return new androidx.compose.ui.text.c(toString(), null, null, 6, null);
    }

    @NotNull
    public String toString() {
        return this.f6536a.toString();
    }

    public /* synthetic */ l(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(androidx.compose.ui.text.c cVar, long j10) {
        this.f6536a = new r(cVar.getText());
        this.f6537b = new d(null, 1, 0 == true ? 1 : 0);
        this.f6538c = d0.m3328getStartimpl(j10);
        this.f6539d = d0.m3323getEndimpl(j10);
        this.f6540e = -1;
        this.f6541f = -1;
        a(d0.m3328getStartimpl(j10), d0.m3323getEndimpl(j10));
    }

    public l(String str, long j10) {
        this(new androidx.compose.ui.text.c(str, null, null, 6, null), j10, (DefaultConstructorMarker) null);
    }
}
