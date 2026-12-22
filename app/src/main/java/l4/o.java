package l4;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends MetricAffectingSpan {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f32868a;

    public o(@NotNull Typeface typeface) {
        this.f32868a = typeface;
    }

    public final void a(Paint paint) {
        paint.setTypeface(this.f32868a);
    }

    @NotNull
    public final Typeface getTypeface() {
        return this.f32868a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint textPaint) {
        a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@NotNull TextPaint textPaint) {
        a(textPaint);
    }
}
