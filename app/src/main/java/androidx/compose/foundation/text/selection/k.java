package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.l;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final int $stable = androidx.compose.ui.text.b0.$stable;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.b0 f6366f;

    public k(long j10, int i10, int i11, int i12, int i13, @NotNull androidx.compose.ui.text.b0 b0Var) {
        this.f6361a = j10;
        this.f6362b = i10;
        this.f6363c = i11;
        this.f6364d = i12;
        this.f6365e = i13;
        this.f6366f = b0Var;
    }

    public final ResolvedTextDirection a() {
        return SelectionLayoutKt.a(this.f6366f, this.f6364d);
    }

    @NotNull
    public final l.a anchorForOffset(int i10) {
        return new l.a(SelectionLayoutKt.a(this.f6366f, i10), i10, this.f6361a);
    }

    public final ResolvedTextDirection b() {
        return SelectionLayoutKt.a(this.f6366f, this.f6363c);
    }

    @NotNull
    public final String getInputText() {
        return this.f6366f.getLayoutInput().getText().getText();
    }

    @NotNull
    public final CrossStatus getRawCrossStatus() {
        int i10 = this.f6363c;
        int i11 = this.f6364d;
        return i10 < i11 ? CrossStatus.NOT_CROSSED : i10 > i11 ? CrossStatus.CROSSED : CrossStatus.COLLAPSED;
    }

    public final int getRawEndHandleOffset() {
        return this.f6364d;
    }

    public final int getRawPreviousHandleOffset() {
        return this.f6365e;
    }

    public final int getRawStartHandleOffset() {
        return this.f6363c;
    }

    public final long getSelectableId() {
        return this.f6361a;
    }

    public final int getSlot() {
        return this.f6362b;
    }

    @NotNull
    public final androidx.compose.ui.text.b0 getTextLayoutResult() {
        return this.f6366f;
    }

    public final int getTextLength() {
        return getInputText().length();
    }

    @NotNull
    public final l makeSingleLayoutSelection(int i10, int i11) {
        return new l(anchorForOffset(i10), anchorForOffset(i11), i10 > i11);
    }

    public final boolean shouldRecomputeSelection(@NotNull k kVar) {
        return (this.f6361a == kVar.f6361a && this.f6363c == kVar.f6363c && this.f6364d == kVar.f6364d) ? false : true;
    }

    @NotNull
    public String toString() {
        return "SelectionInfo(id=" + this.f6361a + ", range=(" + this.f6363c + '-' + b() + kotlinx.serialization.json.internal.b.COMMA + this.f6364d + '-' + a() + "), prevOffset=" + this.f6365e + ')';
    }
}
