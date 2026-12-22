package p1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable {
    public static final int ARROW_DIRECTION_END = 3;
    public static final int ARROW_DIRECTION_LEFT = 0;
    public static final int ARROW_DIRECTION_RIGHT = 1;
    public static final int ARROW_DIRECTION_START = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f37424m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f37425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f37426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f37427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f37428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f37429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f37431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f37434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f37435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37436l;

    public d(Context context) {
        Paint paint = new Paint();
        this.f37425a = paint;
        this.f37431g = new Path();
        this.f37433i = false;
        this.f37436l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R$styleable.DrawerArrowToggle, R$attr.drawerArrowStyle, R$style.Base_Widget_AppCompat_DrawerArrowToggle);
        setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.DrawerArrowToggle_color, 0));
        setBarThickness(typedArrayObtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_thickness, 0.0f));
        setSpinEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.DrawerArrowToggle_spinBars, true));
        setGapSize(Math.round(typedArrayObtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_gapBetweenBars, 0.0f)));
        this.f37432h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DrawerArrowToggle_drawableSize, 0);
        this.f37427c = Math.round(typedArrayObtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_barLength, 0.0f));
        this.f37426b = Math.round(typedArrayObtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_arrowHeadLength, 0.0f));
        this.f37428d = typedArrayObtainStyledAttributes.getDimension(R$styleable.DrawerArrowToggle_arrowShaftLength, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f37436l;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? w4.a.getLayoutDirection(this) == 0 : w4.a.getLayoutDirection(this) == 1))) {
            z10 = true;
        }
        float f10 = this.f37426b;
        float fA = a(this.f37427c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f37434j);
        float fA2 = a(this.f37427c, this.f37428d, this.f37434j);
        float fRound = Math.round(a(0.0f, this.f37435k, this.f37434j));
        float fA3 = a(0.0f, f37424m, this.f37434j);
        float fA4 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f37434j);
        double d10 = fA;
        double d11 = fA3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(d10 * Math.sin(d11));
        this.f37431g.rewind();
        float fA5 = a(this.f37429e + this.f37425a.getStrokeWidth(), -this.f37435k, this.f37434j);
        float f11 = (-fA2) / 2.0f;
        this.f37431g.moveTo(f11 + fRound, 0.0f);
        this.f37431g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f37431g.moveTo(f11, fA5);
        this.f37431g.rLineTo(fRound2, fRound3);
        this.f37431g.moveTo(f11, -fA5);
        this.f37431g.rLineTo(fRound2, -fRound3);
        this.f37431g.close();
        canvas.save();
        float strokeWidth = this.f37425a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (r5 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f37429e);
        if (this.f37430f) {
            canvas.rotate(fA4 * (this.f37433i ^ z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f37431g, this.f37425a);
        canvas.restore();
    }

    public float getArrowHeadLength() {
        return this.f37426b;
    }

    public float getArrowShaftLength() {
        return this.f37428d;
    }

    public float getBarLength() {
        return this.f37427c;
    }

    public float getBarThickness() {
        return this.f37425a.getStrokeWidth();
    }

    public int getColor() {
        return this.f37425a.getColor();
    }

    public int getDirection() {
        return this.f37436l;
    }

    public float getGapSize() {
        return this.f37429e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f37432h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f37432h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint getPaint() {
        return this.f37425a;
    }

    public float getProgress() {
        return this.f37434j;
    }

    public boolean isSpinEnabled() {
        return this.f37430f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f37425a.getAlpha()) {
            this.f37425a.setAlpha(i10);
            invalidateSelf();
        }
    }

    public void setArrowHeadLength(float f10) {
        if (this.f37426b != f10) {
            this.f37426b = f10;
            invalidateSelf();
        }
    }

    public void setArrowShaftLength(float f10) {
        if (this.f37428d != f10) {
            this.f37428d = f10;
            invalidateSelf();
        }
    }

    public void setBarLength(float f10) {
        if (this.f37427c != f10) {
            this.f37427c = f10;
            invalidateSelf();
        }
    }

    public void setBarThickness(float f10) {
        if (this.f37425a.getStrokeWidth() != f10) {
            this.f37425a.setStrokeWidth(f10);
            this.f37435k = (float) (((double) (f10 / 2.0f)) * Math.cos(f37424m));
            invalidateSelf();
        }
    }

    public void setColor(int i10) {
        if (i10 != this.f37425a.getColor()) {
            this.f37425a.setColor(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f37425a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setDirection(int i10) {
        if (i10 != this.f37436l) {
            this.f37436l = i10;
            invalidateSelf();
        }
    }

    public void setGapSize(float f10) {
        if (f10 != this.f37429e) {
            this.f37429e = f10;
            invalidateSelf();
        }
    }

    public void setProgress(float f10) {
        if (this.f37434j != f10) {
            this.f37434j = f10;
            invalidateSelf();
        }
    }

    public void setSpinEnabled(boolean z10) {
        if (this.f37430f != z10) {
            this.f37430f = z10;
            invalidateSelf();
        }
    }

    public void setVerticalMirror(boolean z10) {
        if (this.f37433i != z10) {
            this.f37433i = z10;
            invalidateSelf();
        }
    }
}
