package pro.xworld.app.views;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Keep;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.views.FluidView;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00104\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R$\u00109\u001a\u00020-2\u0006\u00105\u001a\u00020-8\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b6\u0010/\"\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lpro/xworld/app/views/FluidColorfulDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "", "left", "top", TJAdUnitConstants.String.RIGHT, TJAdUnitConstants.String.BOTTOM, "", "setBounds", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "startFluid", "cancelFluid", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/RectF;", "b", "Landroid/graphics/RectF;", "bounds", "c", "rectF", "Landroid/graphics/Matrix;", "d", "Landroid/graphics/Matrix;", "mtx", "", "e", "[I", "colors", "", "f", "F", "defaultRadius", "g", "defaultStrokeWidth", "h", "halfStrokeWidth", "value", "i", "setDegree", "(F)V", "degree", "Landroid/animation/ObjectAnimator;", "j", "Landroid/animation/ObjectAnimator;", "fluidAnimator", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFluidView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FluidView.kt\npro/xworld/app/views/FluidColorfulDrawable\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,185:1\n470#2:186\n470#2:187\n470#2:188\n470#2:189\n470#2:190\n*S KotlinDebug\n*F\n+ 1 FluidView.kt\npro/xworld/app/views/FluidColorfulDrawable\n*L\n115#1:186\n117#1:187\n118#1:188\n120#1:189\n121#1:190\n*E\n"})
public final class FluidColorfulDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final RectF bounds;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final RectF rectF;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Matrix mtx;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int[] colors;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final float defaultRadius;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final float defaultStrokeWidth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final float halfStrokeWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public float degree;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator fluidAnimator;

    public FluidColorfulDrawable() {
        Paint paint = new Paint(1);
        this.paint = paint;
        this.bounds = new RectF();
        RectF rectF = new RectF();
        this.rectF = rectF;
        this.mtx = new Matrix();
        FluidView.Companion aVar = FluidView.INSTANCE;
        this.defaultRadius = aVar.dp2px(100.0f);
        float fDp2px = aVar.dp2px(1.5f);
        this.defaultStrokeWidth = fDp2px;
        float f10 = fDp2px / 2;
        this.halfStrokeWidth = f10;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fDp2px);
        rectF.left = f10;
        rectF.top = f10;
        this.colors = new int[]{Color.parseColor("#FFE5FF6E"), Color.parseColor("#FF37E4FF"), Color.parseColor("#FF2355F5"), Color.parseColor("#FF37E4FF"), Color.parseColor("#FFE5FF6E")};
    }

    @Keep
    private final void setDegree(float f10) {
        this.degree = f10;
        invalidateSelf();
    }

    public final void cancelFluid() {
        ObjectAnimator objectAnimator = this.fluidAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.fluidAnimator = null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.mtx.reset();
        this.mtx.setRotate(this.degree, this.bounds.centerX(), this.bounds.centerY());
        Shader shader = this.paint.getShader();
        Intrinsics.checkNotNull(shader, "null cannot be cast to non-null type android.graphics.SweepGradient");
        ((SweepGradient) shader).setLocalMatrix(this.mtx);
        RectF rectF = this.rectF;
        float f10 = this.defaultRadius;
        canvas.drawRoundRect(rectF, f10, f10, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top, int right, int bottom) {
        super.setBounds(left, top, right, bottom);
        this.bounds.set(left, top, right, bottom);
        this.rectF.right = this.bounds.width() - this.halfStrokeWidth;
        this.rectF.bottom = this.bounds.height() - this.halfStrokeWidth;
        this.paint.setShader(new SweepGradient(this.bounds.centerX(), this.bounds.centerY(), this.colors, (float[]) null));
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }

    public final void startFluid() {
        cancelFluid();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "degree", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.start();
        this.fluidAnimator = objectAnimatorOfFloat;
    }
}
