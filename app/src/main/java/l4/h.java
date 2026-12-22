package l4;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements LineHeightSpan {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f32844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32845g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32846h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32847i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32848j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32849k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32850l;

    public h(float f10, int i10, int i11, boolean z10, boolean z11, float f11) {
        this.f32839a = f10;
        this.f32840b = i10;
        this.f32841c = i11;
        this.f32842d = z10;
        this.f32843e = z11;
        this.f32844f = f11;
        if ((0.0f > f11 || f11 > 1.0f) && f11 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    public static /* synthetic */ h copy$ui_text_release$default(h hVar, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z10 = hVar.f32842d;
        }
        return hVar.copy$ui_text_release(i10, i11, z10);
    }

    public final void a(Paint.FontMetricsInt fontMetricsInt) {
        int iCeil = (int) Math.ceil(this.f32839a);
        int iLineHeight = iCeil - i.lineHeight(fontMetricsInt);
        float fAbs = this.f32844f;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / i.lineHeight(fontMetricsInt);
        }
        int iCeil2 = (int) (iLineHeight <= 0 ? Math.ceil(iLineHeight * fAbs) : Math.ceil(iLineHeight * (1.0f - fAbs)));
        int i10 = fontMetricsInt.descent;
        int i11 = iCeil2 + i10;
        this.f32847i = i11;
        int i12 = i11 - iCeil;
        this.f32846h = i12;
        if (this.f32842d) {
            i12 = fontMetricsInt.ascent;
        }
        this.f32845g = i12;
        if (this.f32843e) {
            i11 = i10;
        }
        this.f32848j = i11;
        this.f32849k = fontMetricsInt.ascent - i12;
        this.f32850l = i11 - i10;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(@NotNull CharSequence charSequence, int i10, int i11, int i12, int i13, @NotNull Paint.FontMetricsInt fontMetricsInt) {
        if (i.lineHeight(fontMetricsInt) <= 0) {
            return;
        }
        boolean z10 = i10 == this.f32840b;
        boolean z11 = i11 == this.f32841c;
        if (z10 && z11 && this.f32842d && this.f32843e) {
            return;
        }
        if (this.f32845g == Integer.MIN_VALUE) {
            a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z10 ? this.f32845g : this.f32846h;
        fontMetricsInt.descent = z11 ? this.f32848j : this.f32847i;
    }

    @NotNull
    public final h copy$ui_text_release(int i10, int i11, boolean z10) {
        return new h(this.f32839a, i10, i11, z10, this.f32843e, this.f32844f);
    }

    public final int getFirstAscentDiff() {
        return this.f32849k;
    }

    public final int getLastDescentDiff() {
        return this.f32850l;
    }

    public final float getLineHeight() {
        return this.f32839a;
    }

    public final boolean getTrimLastLineBottom() {
        return this.f32843e;
    }
}
