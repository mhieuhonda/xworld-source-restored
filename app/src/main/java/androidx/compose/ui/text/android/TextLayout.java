package androidx.compose.ui.text.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TextLayout {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f10273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Layout f10275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f10280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f10281k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint.FontMetricsInt f10282l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10283m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l4.h[] f10284n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f10285o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final kotlin.i f10286p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public TextLayout(@NotNull CharSequence charSequence, float f10, @NotNull TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, @NotNull l lVar) {
        int i18;
        boolean z12;
        TextDirectionHeuristic textDirectionHeuristic;
        boolean z13;
        Layout layoutCreate;
        this.f10271a = z10;
        this.f10272b = z11;
        this.f10273c = lVar;
        this.f10285o = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristic2 = a1.getTextDirectionHeuristic(i11);
        Layout.Alignment alignment = h0.INSTANCE.get(i10);
        boolean z14 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, l4.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics boringMetrics = lVar.getBoringMetrics();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (boringMetrics == null || lVar.getMaxIntrinsicWidth() > f10 || z14) {
                this.f10281k = false;
                int iCeil2 = (int) Math.ceil(d10);
                i18 = i12;
                z12 = false;
                textDirectionHeuristic = textDirectionHeuristic2;
                z13 = true;
                layoutCreate = e0.INSTANCE.create(charSequence, textPaint, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignment, i18, truncateAt, iCeil2, f11, f12, i17, z10, z11, i13, i14, i15, i16, iArr, iArr2);
            } else {
                this.f10281k = true;
                i18 = i12;
                layoutCreate = e.INSTANCE.create(charSequence, textPaint, iCeil, boringMetrics, alignment, z10, z11, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristic2;
                z13 = true;
                z12 = false;
            }
            this.f10275e = layoutCreate;
            Trace.endSection();
            int iMin = Math.min(layoutCreate.getLineCount(), i18);
            this.f10276f = iMin;
            int i19 = iMin - 1;
            this.f10274d = (iMin >= i18 && (layoutCreate.getEllipsisCount(i19) > 0 || layoutCreate.getLineEnd(i19) != charSequence.length())) ? z13 : z12;
            long jD = a1.d(this);
            l4.h[] hVarArrC = a1.c(this);
            this.f10284n = hVarArrC;
            long jB = a1.b(this, hVarArrC);
            this.f10277g = Math.max(b1.m3306getTopPaddingimpl(jD), b1.m3306getTopPaddingimpl(jB));
            this.f10278h = Math.max(b1.m3305getBottomPaddingimpl(jD), b1.m3305getBottomPaddingimpl(jB));
            Paint.FontMetricsInt fontMetricsIntA = a1.a(this, textPaint, textDirectionHeuristic, hVarArrC);
            this.f10283m = fontMetricsIntA != null ? fontMetricsIntA.bottom - ((int) getLineHeight(i19)) : z12;
            this.f10282l = fontMetricsIntA;
            this.f10279i = l4.d.getEllipsizedLeftPadding$default(layoutCreate, i19, null, 2, null);
            this.f10280j = l4.d.getEllipsizedRightPadding$default(layoutCreate, i19, null, 2, null);
            this.f10286p = kotlin.j.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<k>() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final k invoke() {
                    return new k(this.this$0.getLayout());
                }
            });
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static /* synthetic */ void getBottomPadding$ui_text_release$annotations() {
    }

    public static /* synthetic */ void getLayout$annotations() {
    }

    public static /* synthetic */ float getPrimaryHorizontal$default(TextLayout textLayout, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return textLayout.getPrimaryHorizontal(i10, z10);
    }

    public static /* synthetic */ float getSecondaryHorizontal$default(TextLayout textLayout, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return textLayout.getSecondaryHorizontal(i10, z10);
    }

    public static /* synthetic */ void getTopPadding$ui_text_release$annotations() {
    }

    public final float a(int i10) {
        if (i10 == this.f10276f - 1) {
            return this.f10279i + this.f10280j;
        }
        return 0.0f;
    }

    public final k b() {
        return (k) this.f10286p.getValue();
    }

    public final void fillBoundingBoxes(int i10, int i11, @NotNull float[] fArr, int i12) {
        float secondaryDownstream;
        float secondaryUpstream;
        int length = getText().length();
        if (i10 < 0) {
            throw new IllegalArgumentException("startOffset must be > 0");
        }
        if (i10 >= length) {
            throw new IllegalArgumentException("startOffset must be less than text length");
        }
        if (i11 <= i10) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset");
        }
        if (i11 > length) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        if (fArr.length - i12 < (i11 - i10) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int lineForOffset = getLineForOffset(i10);
        int lineForOffset2 = getLineForOffset(i11 - 1);
        h hVar = new h(this);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        while (true) {
            int lineStart = getLineStart(lineForOffset);
            int lineEnd = getLineEnd(lineForOffset);
            int iMin = Math.min(i11, lineEnd);
            float lineTop = getLineTop(lineForOffset);
            float lineBottom = getLineBottom(lineForOffset);
            boolean z10 = getParagraphDirection(lineForOffset) == 1;
            for (int iMax = Math.max(i10, lineStart); iMax < iMin; iMax++) {
                boolean zIsRtlCharAt = isRtlCharAt(iMax);
                if (z10 && !zIsRtlCharAt) {
                    secondaryDownstream = hVar.getPrimaryDownstream(iMax);
                    secondaryUpstream = hVar.getPrimaryUpstream(iMax + 1);
                } else if (z10 && zIsRtlCharAt) {
                    secondaryUpstream = hVar.getSecondaryDownstream(iMax);
                    secondaryDownstream = hVar.getSecondaryUpstream(iMax + 1);
                } else if (z10 || !zIsRtlCharAt) {
                    secondaryDownstream = hVar.getSecondaryDownstream(iMax);
                    secondaryUpstream = hVar.getSecondaryUpstream(iMax + 1);
                } else {
                    secondaryUpstream = hVar.getPrimaryDownstream(iMax);
                    secondaryDownstream = hVar.getPrimaryUpstream(iMax + 1);
                }
                fArr[i12] = secondaryDownstream;
                fArr[i12 + 1] = lineTop;
                fArr[i12 + 2] = secondaryUpstream;
                fArr[i12 + 3] = lineBottom;
                i12 += 4;
            }
            if (lineForOffset == lineForOffset2) {
                return;
            } else {
                lineForOffset++;
            }
        }
    }

    public final int getBottomPadding$ui_text_release() {
        return this.f10278h;
    }

    @NotNull
    public final RectF getBoundingBox(int i10) {
        float secondaryHorizontal;
        float secondaryHorizontal2;
        float primaryHorizontal;
        float primaryHorizontal2;
        int lineForOffset = getLineForOffset(i10);
        float lineTop = getLineTop(lineForOffset);
        float lineBottom = getLineBottom(lineForOffset);
        boolean z10 = getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = this.f10275e.isRtlCharAt(i10);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                primaryHorizontal = getSecondaryHorizontal(i10, false);
                primaryHorizontal2 = getSecondaryHorizontal(i10 + 1, true);
            } else if (zIsRtlCharAt) {
                primaryHorizontal = getPrimaryHorizontal(i10, false);
                primaryHorizontal2 = getPrimaryHorizontal(i10 + 1, true);
            } else {
                secondaryHorizontal = getSecondaryHorizontal(i10, false);
                secondaryHorizontal2 = getSecondaryHorizontal(i10 + 1, true);
            }
            float f10 = primaryHorizontal;
            secondaryHorizontal = primaryHorizontal2;
            secondaryHorizontal2 = f10;
        } else {
            secondaryHorizontal = getPrimaryHorizontal(i10, false);
            secondaryHorizontal2 = getPrimaryHorizontal(i10 + 1, true);
        }
        return new RectF(secondaryHorizontal, lineTop, secondaryHorizontal2, lineBottom);
    }

    public final boolean getDidExceedMaxLines() {
        return this.f10274d;
    }

    public final boolean getFallbackLineSpacing() {
        return this.f10272b;
    }

    public final int getHeight() {
        return (this.f10274d ? this.f10275e.getLineBottom(this.f10276f - 1) : this.f10275e.getHeight()) + this.f10277g + this.f10278h + this.f10283m;
    }

    public final boolean getIncludePadding() {
        return this.f10271a;
    }

    @NotNull
    public final Layout getLayout() {
        return this.f10275e;
    }

    @NotNull
    public final l getLayoutIntrinsics() {
        return this.f10273c;
    }

    public final float getLineAscent(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return (i10 != this.f10276f + (-1) || (fontMetricsInt = this.f10282l) == null) ? this.f10275e.getLineAscent(i10) : fontMetricsInt.ascent;
    }

    public final float getLineBaseline(int i10) {
        return this.f10277g + ((i10 != this.f10276f + (-1) || this.f10282l == null) ? this.f10275e.getLineBaseline(i10) : getLineTop(i10) - this.f10282l.ascent);
    }

    public final float getLineBottom(int i10) {
        if (i10 != this.f10276f - 1 || this.f10282l == null) {
            return this.f10277g + this.f10275e.getLineBottom(i10) + (i10 == this.f10276f + (-1) ? this.f10278h : 0);
        }
        return this.f10275e.getLineBottom(i10 - 1) + this.f10282l.bottom;
    }

    public final int getLineCount() {
        return this.f10276f;
    }

    public final float getLineDescent(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return (i10 != this.f10276f + (-1) || (fontMetricsInt = this.f10282l) == null) ? this.f10275e.getLineDescent(i10) : fontMetricsInt.descent;
    }

    public final int getLineEllipsisCount(int i10) {
        return this.f10275e.getEllipsisCount(i10);
    }

    public final int getLineEllipsisOffset(int i10) {
        return this.f10275e.getEllipsisStart(i10);
    }

    public final int getLineEnd(int i10) {
        return this.f10275e.getEllipsisStart(i10) == 0 ? this.f10275e.getLineEnd(i10) : this.f10275e.getText().length();
    }

    public final int getLineForOffset(int i10) {
        return this.f10275e.getLineForOffset(i10);
    }

    public final int getLineForVertical(int i10) {
        return this.f10275e.getLineForVertical(i10 - this.f10277g);
    }

    public final float getLineHeight(int i10) {
        return getLineBottom(i10) - getLineTop(i10);
    }

    public final float getLineLeft(int i10) {
        return this.f10275e.getLineLeft(i10) + (i10 == this.f10276f + (-1) ? this.f10279i : 0.0f);
    }

    public final float getLineRight(int i10) {
        return this.f10275e.getLineRight(i10) + (i10 == this.f10276f + (-1) ? this.f10280j : 0.0f);
    }

    public final int getLineStart(int i10) {
        return this.f10275e.getLineStart(i10);
    }

    public final float getLineTop(int i10) {
        return this.f10275e.getLineTop(i10) + (i10 == 0 ? 0 : this.f10277g);
    }

    public final int getLineVisibleEnd(int i10) {
        return this.f10275e.getEllipsisStart(i10) == 0 ? b().getLineVisibleEnd(i10) : this.f10275e.getLineStart(i10) + this.f10275e.getEllipsisStart(i10);
    }

    public final float getLineWidth(int i10) {
        return this.f10275e.getLineWidth(i10);
    }

    public final float getMaxIntrinsicWidth() {
        return this.f10273c.getMaxIntrinsicWidth();
    }

    public final float getMinIntrinsicWidth() {
        return this.f10273c.getMinIntrinsicWidth();
    }

    public final int getOffsetForHorizontal(int i10, float f10) {
        return this.f10275e.getOffsetForHorizontal(i10, f10 + ((-1) * a(i10)));
    }

    public final int getParagraphDirection(int i10) {
        return this.f10275e.getParagraphDirection(i10);
    }

    public final float getPrimaryHorizontal(int i10, boolean z10) {
        return b().getHorizontalPosition(i10, true, z10) + a(getLineForOffset(i10));
    }

    public final float getSecondaryHorizontal(int i10, boolean z10) {
        return b().getHorizontalPosition(i10, false, z10) + a(getLineForOffset(i10));
    }

    public final void getSelectionPath(int i10, int i11, @NotNull Path path) {
        this.f10275e.getSelectionPath(i10, i11, path);
        if (this.f10277g == 0 || path.isEmpty()) {
            return;
        }
        path.offset(0.0f, this.f10277g);
    }

    @NotNull
    public final CharSequence getText() {
        return this.f10275e.getText();
    }

    public final int getTopPadding$ui_text_release() {
        return this.f10277g;
    }

    public final boolean isFallbackLinespacingApplied$ui_text_release() {
        if (this.f10281k) {
            e eVar = e.INSTANCE;
            Layout layout = this.f10275e;
            Intrinsics.checkNotNull(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return eVar.isFallbackLineSpacingEnabled((BoringLayout) layout);
        }
        e0 e0Var = e0.INSTANCE;
        Layout layout2 = this.f10275e;
        Intrinsics.checkNotNull(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return e0Var.isFallbackLineSpacingEnabled((StaticLayout) layout2, this.f10272b);
    }

    public final boolean isLineEllipsized(int i10) {
        return a1.isLineEllipsized(this.f10275e, i10);
    }

    public final boolean isRtlCharAt(int i10) {
        return this.f10275e.isRtlCharAt(i10);
    }

    public final void paint(@NotNull Canvas canvas) {
        if (canvas.getClipBounds(this.f10285o)) {
            int i10 = this.f10277g;
            if (i10 != 0) {
                canvas.translate(0.0f, i10);
            }
            z0 z0Var = a1.f10287a;
            z0Var.setCanvas(canvas);
            this.f10275e.draw(z0Var);
            int i11 = this.f10277g;
            if (i11 != 0) {
                canvas.translate(0.0f, (-1) * i11);
            }
        }
    }

    public /* synthetic */ TextLayout(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, l lVar, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        l lVar2;
        int i19 = (i18 & 8) != 0 ? 0 : i10;
        TextUtils.TruncateAt truncateAt2 = (i18 & 16) != 0 ? null : truncateAt;
        int i20 = (i18 & 32) != 0 ? 2 : i11;
        float f13 = (i18 & 64) != 0 ? 1.0f : f11;
        float f14 = (i18 & 128) != 0 ? 0.0f : f12;
        boolean z12 = (i18 & 256) != 0 ? false : z10;
        boolean z13 = (i18 & 512) != 0 ? true : z11;
        int i21 = (i18 & 1024) != 0 ? Integer.MAX_VALUE : i12;
        int i22 = (i18 & 2048) != 0 ? 0 : i13;
        int i23 = (i18 & 4096) != 0 ? 0 : i14;
        int i24 = (i18 & 8192) != 0 ? 0 : i15;
        int i25 = (i18 & 16384) != 0 ? 0 : i16;
        int i26 = (32768 & i18) != 0 ? 0 : i17;
        int[] iArr3 = (65536 & i18) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i18) != 0 ? null : iArr2;
        if ((i18 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            lVar2 = new l(charSequence2, textPaint2, i20);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            lVar2 = lVar;
        }
        this(charSequence2, f10, textPaint2, i19, truncateAt2, i20, f13, f14, z12, z13, i21, i22, i23, i24, i25, i26, iArr3, iArr4, lVar2);
    }
}
