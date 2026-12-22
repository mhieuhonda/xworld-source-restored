package m5;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f33073b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f33072a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f33074c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short f33075d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33076e = 1.0f;

    public g(l lVar) {
        androidx.core.util.i.checkNotNull(lVar, "rasterizer cannot be null");
        this.f33073b = lVar;
    }

    public final int a() {
        return this.f33074c;
    }

    public final int getHeight() {
        return this.f33075d;
    }

    public final int getId() {
        return getTypefaceRasterizer().getId();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f33072a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f33072a;
        this.f33076e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f33073b.getHeight();
        this.f33075d = (short) (this.f33073b.getHeight() * this.f33076e);
        short width = (short) (this.f33073b.getWidth() * this.f33076e);
        this.f33074c = width;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f33072a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return width;
    }

    @NonNull
    public final l getTypefaceRasterizer() {
        return this.f33073b;
    }
}
