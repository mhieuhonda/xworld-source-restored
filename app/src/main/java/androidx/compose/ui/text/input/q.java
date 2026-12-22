package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final int NOWHERE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f10567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10571e;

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

    public /* synthetic */ q(androidx.compose.ui.text.c cVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j10);
    }

    public final void a(int i10) {
        if (i10 >= 0) {
            this.f10569c = i10;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i10).toString());
    }

    public final void b(int i10) {
        if (i10 >= 0) {
            this.f10568b = i10;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i10).toString());
    }

    public final void cancelComposition$ui_text_release() {
        replace$ui_text_release(this.f10570d, this.f10571e, "");
        this.f10570d = -1;
        this.f10571e = -1;
    }

    public final void commitComposition$ui_text_release() {
        this.f10570d = -1;
        this.f10571e = -1;
    }

    public final void delete$ui_text_release(int i10, int i11) {
        long jTextRange = androidx.compose.ui.text.e0.TextRange(i10, i11);
        this.f10567a.replace(i10, i11, "");
        long jM3514updateRangeAfterDeletepWDy79M = r.m3514updateRangeAfterDeletepWDy79M(androidx.compose.ui.text.e0.TextRange(this.f10568b, this.f10569c), jTextRange);
        b(androidx.compose.ui.text.d0.m3326getMinimpl(jM3514updateRangeAfterDeletepWDy79M));
        a(androidx.compose.ui.text.d0.m3325getMaximpl(jM3514updateRangeAfterDeletepWDy79M));
        if (hasComposition$ui_text_release()) {
            long jM3514updateRangeAfterDeletepWDy79M2 = r.m3514updateRangeAfterDeletepWDy79M(androidx.compose.ui.text.e0.TextRange(this.f10570d, this.f10571e), jTextRange);
            if (androidx.compose.ui.text.d0.m3322getCollapsedimpl(jM3514updateRangeAfterDeletepWDy79M2)) {
                commitComposition$ui_text_release();
            } else {
                this.f10570d = androidx.compose.ui.text.d0.m3326getMinimpl(jM3514updateRangeAfterDeletepWDy79M2);
                this.f10571e = androidx.compose.ui.text.d0.m3325getMaximpl(jM3514updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text_release(int i10) {
        return this.f10567a.get(i10);
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA$ui_text_release, reason: not valid java name */
    public final androidx.compose.ui.text.d0 m3512getCompositionMzsxiRA$ui_text_release() {
        if (hasComposition$ui_text_release()) {
            return androidx.compose.ui.text.d0.m3316boximpl(androidx.compose.ui.text.e0.TextRange(this.f10570d, this.f10571e));
        }
        return null;
    }

    public final int getCompositionEnd$ui_text_release() {
        return this.f10571e;
    }

    public final int getCompositionStart$ui_text_release() {
        return this.f10570d;
    }

    public final int getCursor$ui_text_release() {
        int i10 = this.f10568b;
        int i11 = this.f10569c;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final int getLength$ui_text_release() {
        return this.f10567a.getLength();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE$ui_text_release, reason: not valid java name */
    public final long m3513getSelectiond9O1mEE$ui_text_release() {
        return androidx.compose.ui.text.e0.TextRange(this.f10568b, this.f10569c);
    }

    public final int getSelectionEnd$ui_text_release() {
        return this.f10569c;
    }

    public final int getSelectionStart$ui_text_release() {
        return this.f10568b;
    }

    public final boolean hasComposition$ui_text_release() {
        return this.f10570d != -1;
    }

    public final void replace$ui_text_release(int i10, int i11, @NotNull androidx.compose.ui.text.c cVar) {
        replace$ui_text_release(i10, i11, cVar.getText());
    }

    public final void setComposition$ui_text_release(int i10, int i11) {
        if (i10 < 0 || i10 > this.f10567a.getLength()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f10567a.getLength());
        }
        if (i11 < 0 || i11 > this.f10567a.getLength()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f10567a.getLength());
        }
        if (i10 < i11) {
            this.f10570d = i10;
            this.f10571e = i11;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + i10 + " > " + i11);
    }

    public final void setCursor$ui_text_release(int i10) {
        setSelection$ui_text_release(i10, i10);
    }

    public final void setSelection$ui_text_release(int i10, int i11) {
        if (i10 < 0 || i10 > this.f10567a.getLength()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f10567a.getLength());
        }
        if (i11 < 0 || i11 > this.f10567a.getLength()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f10567a.getLength());
        }
        if (i10 <= i11) {
            b(i10);
            a(i11);
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i10 + " > " + i11);
    }

    @NotNull
    public final androidx.compose.ui.text.c toAnnotatedString$ui_text_release() {
        return new androidx.compose.ui.text.c(toString(), null, null, 6, null);
    }

    @NotNull
    public String toString() {
        return this.f10567a.toString();
    }

    public /* synthetic */ q(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10);
    }

    public final void replace$ui_text_release(int i10, int i11, @NotNull String str) {
        if (i10 < 0 || i10 > this.f10567a.getLength()) {
            throw new IndexOutOfBoundsException("start (" + i10 + ") offset is outside of text region " + this.f10567a.getLength());
        }
        if (i11 < 0 || i11 > this.f10567a.getLength()) {
            throw new IndexOutOfBoundsException("end (" + i11 + ") offset is outside of text region " + this.f10567a.getLength());
        }
        if (i10 <= i11) {
            this.f10567a.replace(i10, i11, str);
            b(str.length() + i10);
            a(i10 + str.length());
            this.f10570d = -1;
            this.f10571e = -1;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + i10 + " > " + i11);
    }

    public q(androidx.compose.ui.text.c cVar, long j10) {
        this.f10567a = new o0(cVar.getText());
        this.f10568b = androidx.compose.ui.text.d0.m3326getMinimpl(j10);
        this.f10569c = androidx.compose.ui.text.d0.m3325getMaximpl(j10);
        this.f10570d = -1;
        this.f10571e = -1;
        int iM3326getMinimpl = androidx.compose.ui.text.d0.m3326getMinimpl(j10);
        int iM3325getMaximpl = androidx.compose.ui.text.d0.m3325getMaximpl(j10);
        if (iM3326getMinimpl >= 0 && iM3326getMinimpl <= cVar.length()) {
            if (iM3325getMaximpl < 0 || iM3325getMaximpl > cVar.length()) {
                throw new IndexOutOfBoundsException("end (" + iM3325getMaximpl + ") offset is outside of text region " + cVar.length());
            }
            if (iM3326getMinimpl <= iM3325getMaximpl) {
                return;
            }
            throw new IllegalArgumentException("Do not set reversed range: " + iM3326getMinimpl + " > " + iM3325getMaximpl);
        }
        throw new IndexOutOfBoundsException("start (" + iM3326getMinimpl + ") offset is outside of text region " + cVar.length());
    }

    public q(String str, long j10) {
        this(new androidx.compose.ui.text.c(str, null, null, 6, null), j10, (DefaultConstructorMarker) null);
    }
}
