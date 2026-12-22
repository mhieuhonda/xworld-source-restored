package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f10295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f10298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f10300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f10301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f10303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f10305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f10306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10307m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f10308n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f10309o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10310p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10311q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10312r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10313s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f10314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f10315u;

    public g0(@NotNull CharSequence charSequence, int i10, int i11, @NotNull TextPaint textPaint, int i12, @NotNull TextDirectionHeuristic textDirectionHeuristic, @NotNull Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, int[] iArr, int[] iArr2) {
        this.f10295a = charSequence;
        this.f10296b = i10;
        this.f10297c = i11;
        this.f10298d = textPaint;
        this.f10299e = i12;
        this.f10300f = textDirectionHeuristic;
        this.f10301g = alignment;
        this.f10302h = i13;
        this.f10303i = truncateAt;
        this.f10304j = i14;
        this.f10305k = f10;
        this.f10306l = f11;
        this.f10307m = i15;
        this.f10308n = z10;
        this.f10309o = z11;
        this.f10310p = i16;
        this.f10311q = i17;
        this.f10312r = i18;
        this.f10313s = i19;
        this.f10314t = iArr;
        this.f10315u = iArr2;
        if (i10 < 0 || i10 > i11) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i11 < 0 || i11 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value");
        }
    }

    @NotNull
    public final Layout.Alignment getAlignment() {
        return this.f10301g;
    }

    public final int getBreakStrategy() {
        return this.f10310p;
    }

    public final TextUtils.TruncateAt getEllipsize() {
        return this.f10303i;
    }

    public final int getEllipsizedWidth() {
        return this.f10304j;
    }

    public final int getEnd() {
        return this.f10297c;
    }

    public final int getHyphenationFrequency() {
        return this.f10313s;
    }

    public final boolean getIncludePadding() {
        return this.f10308n;
    }

    public final int getJustificationMode() {
        return this.f10307m;
    }

    public final int[] getLeftIndents() {
        return this.f10314t;
    }

    public final int getLineBreakStyle() {
        return this.f10311q;
    }

    public final int getLineBreakWordStyle() {
        return this.f10312r;
    }

    public final float getLineSpacingExtra() {
        return this.f10306l;
    }

    public final float getLineSpacingMultiplier() {
        return this.f10305k;
    }

    public final int getMaxLines() {
        return this.f10302h;
    }

    @NotNull
    public final TextPaint getPaint() {
        return this.f10298d;
    }

    public final int[] getRightIndents() {
        return this.f10315u;
    }

    public final int getStart() {
        return this.f10296b;
    }

    @NotNull
    public final CharSequence getText() {
        return this.f10295a;
    }

    @NotNull
    public final TextDirectionHeuristic getTextDir() {
        return this.f10300f;
    }

    public final boolean getUseFallbackLineSpacing() {
        return this.f10309o;
    }

    public final int getWidth() {
        return this.f10299e;
    }

    public /* synthetic */ g0(CharSequence charSequence, int i10, int i11, TextPaint textPaint, int i12, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i13, TextUtils.TruncateAt truncateAt, int i14, float f10, float f11, int i15, boolean z10, boolean z11, int i16, int i17, int i18, int i19, int[] iArr, int[] iArr2, int i20, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i20 & 2) != 0 ? 0 : i10, i11, textPaint, i12, textDirectionHeuristic, alignment, i13, truncateAt, i14, f10, f11, i15, z10, z11, i16, i17, i18, i19, iArr, iArr2);
    }
}
