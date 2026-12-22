package m5;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Paint f33094g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextPaint f33095f;

    public m(@NonNull l lVar) {
        super(lVar);
    }

    public static Paint d() {
        if (f33094g == null) {
            TextPaint textPaint = new TextPaint();
            f33094g = textPaint;
            textPaint.setColor(androidx.emoji2.text.c.get().getEmojiSpanIndicatorColor());
            f33094g.setStyle(Paint.Style.FILL);
        }
        return f33094g;
    }

    public final TextPaint b(CharSequence charSequence, int i10, int i11, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i10, i11, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f33095f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f33095f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    public void c(Canvas canvas, TextPaint textPaint, float f10, float f11, float f12, float f13) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f10, f12, f11, f13, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        TextPaint textPaintB = b(charSequence, i10, i11, paint);
        if (textPaintB != null && textPaintB.bgColor != 0) {
            c(canvas, textPaintB, f10, f10 + a(), i12, i14);
        }
        Paint paint2 = textPaintB;
        if (androidx.emoji2.text.c.get().isEmojiSpanIndicatorEnabled()) {
            canvas.drawRect(f10, i12, f10 + a(), i14, d());
        }
        l typefaceRasterizer = getTypefaceRasterizer();
        float f11 = i13;
        if (paint2 == null) {
            paint2 = paint;
        }
        typefaceRasterizer.draw(canvas, f10, f11, paint2);
    }
}
