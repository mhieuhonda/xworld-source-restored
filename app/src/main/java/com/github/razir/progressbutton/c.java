package com.github.razir.progressbutton;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends ImageSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18274c;

    public /* synthetic */ c(Drawable drawable, int i10, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, z10);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(@NotNull Canvas canvas, @NotNull CharSequence text, int i10, int i11, float f10, int i12, int i13, int i14, @NotNull Paint paint) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Drawable drawable = getDrawable();
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i15 = fontMetricsInt.descent;
        int i16 = (i13 + i15) - ((i15 - fontMetricsInt.ascent) / 2);
        Intrinsics.checkExpressionValueIsNotNull(drawable, "drawable");
        int iHeight = i16 - (drawable.getBounds().height() / 2);
        int i17 = this.f18272a;
        if (i17 != 0) {
            canvas.translate(f10 + i17, iHeight);
        } else {
            canvas.translate(f10, iHeight);
        }
        if (this.f18274c) {
            drawable.setAlpha(Color.alpha(paint.getColor()));
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    public final int getPaddingEnd() {
        return this.f18273b;
    }

    public final int getPaddingStart() {
        return this.f18272a;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(@NotNull Paint paint, @NotNull CharSequence text, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Drawable drawable = getDrawable();
        Intrinsics.checkExpressionValueIsNotNull(drawable, "drawable");
        Rect bounds = drawable.getBounds();
        Intrinsics.checkExpressionValueIsNotNull(bounds, "drawable.bounds");
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i12 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int iMax = Math.max(i12, bounds.bottom - bounds.top);
            int i13 = fontMetricsInt2.top + (i12 / 2);
            int i14 = iMax / 2;
            int i15 = i13 - i14;
            fontMetricsInt.ascent = i15;
            int i16 = i13 + i14;
            fontMetricsInt.descent = i16;
            fontMetricsInt.top = i15;
            fontMetricsInt.bottom = i16;
        }
        return bounds.width() + this.f18272a + this.f18273b;
    }

    public final boolean getUseTextAlpha() {
        return this.f18274c;
    }

    public final void setPaddingEnd(int i10) {
        this.f18273b = i10;
    }

    public final void setPaddingStart(int i10) {
        this.f18272a = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Drawable drawable, int i10, int i11, boolean z10) {
        super(drawable);
        Intrinsics.checkParameterIsNotNull(drawable, "drawable");
        this.f18272a = i10;
        this.f18273b = i11;
        this.f18274c = z10;
    }
}
