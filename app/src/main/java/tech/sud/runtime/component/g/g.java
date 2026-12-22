package tech.sud.runtime.component.g;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.core.view.q1;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final tech.sud.runtime.core.g f46344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f46345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextPaint f46346c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f46347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f46349f;

    public g(tech.sud.runtime.core.g gVar) {
        this.f46344a = gVar;
        this.f46345b = gVar.b();
    }

    private static int a(int i10) {
        return (i10 & q1.MEASURED_SIZE_MASK) | (-16777216);
    }

    public int cutTextWithWidth(String str, float f10) {
        this.f46346c.setSubpixelText(true);
        String strReplace = str.replace('\t', r.SP);
        return strReplace.substring(0, this.f46346c.breakText(strReplace, true, f10, null)).getBytes().length;
    }

    public float fontAscent() {
        return -this.f46348e;
    }

    public float fontDescent() {
        return this.f46347d - (-this.f46348e);
    }

    public void generateTextBitmapData(String str, int i10, boolean z10, float f10, float f11) {
        int i11;
        float f12;
        float f13;
        int i12;
        String strReplace = str.replace('\t', r.SP);
        int iRound = Math.round(this.f46346c.measureText(strReplace));
        int i13 = this.f46347d;
        if (z10) {
            int iRound2 = Math.round(f10);
            iRound += iRound2;
            i13 += iRound2;
        }
        int i14 = i13;
        if (iRound == 0 || i14 == 0) {
            return;
        }
        if (z10 && f10 == 0.0f) {
            return;
        }
        float f14 = iRound;
        int i15 = (int) (f14 * f11);
        float f15 = i14;
        int i16 = (int) (f15 * f11);
        int iB = this.f46345b.b();
        if (i15 > iB) {
            f12 = iB / f14;
            i11 = iB;
        } else {
            i11 = i15;
            f12 = f11;
        }
        if (i16 > iB) {
            f13 = iB / f15;
            i12 = iB;
        } else {
            f13 = f11;
            i12 = i16;
        }
        Canvas canvasA = this.f46345b.a(i11, i12);
        canvasA.setMatrix(null);
        canvasA.scale(f12, f13);
        if (z10 && f10 != 0.0f) {
            float f16 = 0.5f * f10;
            canvasA.translate(f16, f16);
        }
        if (z10) {
            this.f46346c.setStyle(Paint.Style.STROKE);
            this.f46346c.setStrokeWidth(f10);
            this.f46346c.setStrokeCap(Paint.Cap.ROUND);
            this.f46346c.setStrokeJoin(Paint.Join.ROUND);
        } else {
            this.f46346c.setStyle(Paint.Style.FILL);
        }
        this.f46346c.setColor(a(i10));
        canvasA.drawText(strReplace, 0, strReplace.length(), 0.0f, -this.f46348e, (Paint) this.f46346c);
        this.f46344a.a(i11, i12, this.f46345b.c(), iRound, i14);
    }

    public void init(float f10, boolean z10, boolean z11, String str) {
        TextPaint textPaint = new TextPaint();
        this.f46346c = textPaint;
        textPaint.setTextSize(f10);
        this.f46346c.setTextAlign(Paint.Align.LEFT);
        this.f46346c.setAntiAlias(true);
        this.f46346c.setTypeface(this.f46345b.a(str));
        this.f46346c.setFakeBoldText(z10);
        if (z11) {
            this.f46346c.setTextSkewX(-0.12f);
        }
        this.f46349f = z10;
        this.f46348e = Math.round(this.f46346c.getFontMetrics().ascent);
        this.f46347d = Math.round(this.f46346c.getFontMetrics().descent) - this.f46348e;
    }

    public float textHeight(String str) {
        return this.f46347d;
    }

    public float textWidth(String str) {
        return this.f46346c.measureText(str.replace('\t', r.SP));
    }
}
