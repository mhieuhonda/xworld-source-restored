package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f10332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f10333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10335d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10336e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f10337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10338g;

    public l(@NotNull CharSequence charSequence, @NotNull TextPaint textPaint, int i10) {
        this.f10332a = charSequence;
        this.f10333b = textPaint;
        this.f10334c = i10;
    }

    public final BoringLayout.Metrics getBoringMetrics() {
        if (!this.f10338g) {
            this.f10337f = e.INSTANCE.measure(this.f10332a, this.f10333b, a1.getTextDirectionHeuristic(this.f10334c));
            this.f10338g = true;
        }
        return this.f10337f;
    }

    public final float getMaxIntrinsicWidth() {
        if (!Float.isNaN(this.f10335d)) {
            return this.f10335d;
        }
        Float fValueOf = getBoringMetrics() != null ? Float.valueOf(r0.width) : null;
        if (fValueOf == null) {
            CharSequence charSequence = this.f10332a;
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), this.f10333b)));
        }
        if (n.c(fValueOf.floatValue(), this.f10332a, this.f10333b)) {
            fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
        }
        float fFloatValue = fValueOf.floatValue();
        this.f10335d = fFloatValue;
        return fFloatValue;
    }

    public final float getMinIntrinsicWidth() {
        if (!Float.isNaN(this.f10336e)) {
            return this.f10336e;
        }
        float fMinIntrinsicWidth = n.minIntrinsicWidth(this.f10332a, this.f10333b);
        this.f10336e = fMinIntrinsicWidth;
        return fMinIntrinsicWidth;
    }
}
