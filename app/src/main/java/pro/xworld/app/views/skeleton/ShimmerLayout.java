package pro.xworld.app.views.skeleton;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.common.ConnectionResult;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.msgpack.core.c;
import pro.xworld.app.R$styleable;
import pro.xworld.app.views.skeleton.ShimmerLayout;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\u0018\u0000 c2\u00020\u0001:\u0001<B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0013J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0013J\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0013J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020 ¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\fJ\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u0010J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010\u0010J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\fJ\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u0010\fJ!\u00102\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010KR\u0016\u0010N\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010MR\u0016\u0010O\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010MR\u0016\u0010P\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010MR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010=R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010=R\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010=R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u0004\u0018\u00010[8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lpro/xworld/app/views/skeleton/ShimmerLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onDetachedFromWindow", "()V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "visibility", "setVisibility", "(I)V", "startShimmerAnimation", "stopShimmerAnimation", "shimmerColor", "setShimmerColor", "durationMillis", "setShimmerAnimationDuration", "", "animationReversed", "setAnimationReversed", "(Z)V", "angle", "setShimmerAngle", "", "maskWidth", "setMaskWidth", "(F)V", "gradientCenterColorWidth", "setGradientCenterColorWidth", "k", "g", "destinationCanvas", "h", "l", "j", "Landroid/graphics/Bitmap;", "getMaskBitmap", "()Landroid/graphics/Bitmap;", "f", "width", "height", "e", "(II)Landroid/graphics/Bitmap;", "actualColor", "i", "(I)I", "Landroid/graphics/Rect;", "c", "()Landroid/graphics/Rect;", "d", "()I", "a", "I", "maskOffsetX", "b", "Landroid/graphics/Rect;", "maskRect", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "gradientTexturePaint", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "maskAnimator", "Landroid/graphics/Bitmap;", "localMaskBitmap", "maskBitmap", "Landroid/graphics/Canvas;", "canvasForShimmerMask", "Z", "isAnimationReversed", "isAnimationStarted", "autoStart", "shimmerAnimationDuration", "m", "shimmerAngle", "n", "F", "o", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "p", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "startAnimationPreDrawListener", "Landroid/animation/Animator;", "getShimmerAnimation", "()Landroid/animation/Animator;", "shimmerAnimation", "", "getGradientColorDistribution", "()[F", "gradientColorDistribution", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShimmerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int maskOffsetX;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Rect maskRect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Paint gradientTexturePaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator maskAnimator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Bitmap localMaskBitmap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Bitmap maskBitmap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Canvas canvasForShimmerMask;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isAnimationReversed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isAnimationStarted;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public boolean autoStart;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int shimmerAnimationDuration;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public int shimmerColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int shimmerAngle;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public float maskWidth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public float gradientCenterColorWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public ViewTreeObserver.OnPreDrawListener startAnimationPreDrawListener;

    public static final class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ShimmerLayout.this.startShimmerAnimation();
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShimmerLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void b(ShimmerLayout shimmerLayout, int i10, int i11, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = i10 + ((Integer) animatedValue).intValue();
        shimmerLayout.maskOffsetX = iIntValue;
        if (iIntValue + i11 >= 0) {
            shimmerLayout.invalidate();
        }
    }

    private final float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (f / 2.0f), (f / 2.0f) + 0.5f, 1.0f};
        float f10 = this.gradientCenterColorWidth;
        return fArr;
    }

    private final Bitmap getMaskBitmap() {
        if (this.maskBitmap == null) {
            Rect rect = this.maskRect;
            this.maskBitmap = e(rect != null ? rect.width() : 0, getHeight());
        }
        return this.maskBitmap;
    }

    private final Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.maskAnimator;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.maskRect == null) {
            this.maskRect = c();
        }
        Rect rect = this.maskRect;
        final int iWidth = rect != null ? rect.width() : 0;
        int width = getWidth();
        final int i10 = getWidth() > iWidth ? -width : -iWidth;
        int i11 = width - i10;
        ValueAnimator valueAnimatorOfInt = this.isAnimationReversed ? ValueAnimator.ofInt(i11, 0) : ValueAnimator.ofInt(0, i11);
        this.maskAnimator = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(this.shimmerAnimationDuration);
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wn.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ShimmerLayout.b(this.f47598a, i10, iWidth, valueAnimator2);
                }
            });
        }
        return this.maskAnimator;
    }

    public final Rect c() {
        return new Rect(0, 0, d(), getHeight());
    }

    public final int d() {
        return (int) ((((double) ((getWidth() / 2) * this.maskWidth)) / Math.cos(Math.toRadians(Math.abs(this.shimmerAngle)))) + (((double) getHeight()) * Math.tan(Math.toRadians(Math.abs(this.shimmerAngle)))));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.isAnimationStarted || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            g(canvas);
        }
    }

    public final Bitmap e(int width, int height) {
        try {
            return Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    public final void f() {
        if (this.gradientTexturePaint != null) {
            return;
        }
        int i10 = i(this.shimmerColor);
        float width = (getWidth() / 2) * this.maskWidth;
        float height = this.shimmerAngle >= 0 ? getHeight() : 0.0f;
        float fCos = ((float) Math.cos(Math.toRadians(this.shimmerAngle))) * width;
        float fSin = height + (((float) Math.sin(Math.toRadians(this.shimmerAngle))) * width);
        int i11 = this.shimmerColor;
        float[] gradientColorDistribution = getGradientColorDistribution();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, height, fCos, fSin, new int[]{i10, i11, i11, i10}, gradientColorDistribution, tileMode);
        Bitmap bitmap = this.localMaskBitmap;
        Intrinsics.checkNotNull(bitmap);
        ComposeShader composeShader = new ComposeShader(linearGradient, new BitmapShader(bitmap, tileMode, tileMode), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.gradientTexturePaint = paint;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setShader(composeShader);
    }

    public final void g(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.localMaskBitmap = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.canvasForShimmerMask == null && maskBitmap != null) {
            this.canvasForShimmerMask = new Canvas(maskBitmap);
        }
        Canvas canvas2 = this.canvasForShimmerMask;
        if (canvas2 != null) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas2.save();
            canvas2.translate(-this.maskOffsetX, 0.0f);
            super.dispatchDraw(canvas2);
            canvas2.restore();
        }
        h(canvas);
        this.localMaskBitmap = null;
    }

    public final void h(Canvas destinationCanvas) {
        Canvas canvas;
        f();
        destinationCanvas.save();
        destinationCanvas.translate(this.maskOffsetX, 0.0f);
        Paint paint = this.gradientTexturePaint;
        if (paint != null) {
            Rect rect = this.maskRect;
            canvas = destinationCanvas;
            canvas.drawRect(rect != null ? rect.left : 0.0f, 0.0f, rect != null ? rect.width() : 0.0f, this.maskRect != null ? r0.height() : 0.0f, paint);
        } else {
            canvas = destinationCanvas;
        }
        canvas.restore();
    }

    public final int i(int actualColor) {
        return Color.argb(0, Color.red(actualColor), Color.green(actualColor), Color.blue(actualColor));
    }

    public final void j() {
        this.canvasForShimmerMask = null;
        Bitmap bitmap = this.maskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.maskBitmap = null;
    }

    public final void k() {
        if (this.isAnimationStarted) {
            l();
            startShimmerAnimation();
        }
    }

    public final void l() {
        ValueAnimator valueAnimator = this.maskAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            valueAnimator.removeAllUpdateListeners();
        }
        this.maskAnimator = null;
        this.gradientTexturePaint = null;
        this.isAnimationStarted = false;
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        l();
        super.onDetachedFromWindow();
    }

    public final void setAnimationReversed(boolean animationReversed) {
        this.isAnimationReversed = animationReversed;
        k();
    }

    public final void setGradientCenterColorWidth(float gradientCenterColorWidth) {
        if (gradientCenterColorWidth > 0.0f && 1.0f > gradientCenterColorWidth) {
            this.gradientCenterColorWidth = gradientCenterColorWidth;
            k();
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "gradientCenterColorWidth value must be higher than %d and less than %d", Arrays.copyOf(new Object[]{(byte) 0, (byte) 1}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            throw new IllegalArgumentException(str.toString());
        }
    }

    public final void setMaskWidth(float maskWidth) {
        if (maskWidth > 0.0f && 1.0f >= maskWidth) {
            this.maskWidth = maskWidth;
            k();
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "maskWidth value must be higher than %d and less or equal to %d", Arrays.copyOf(new Object[]{(byte) 0, (byte) 1}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            throw new IllegalArgumentException(str.toString());
        }
    }

    public final void setShimmerAngle(int angle) {
        if (angle >= -45 && 45 >= angle) {
            this.shimmerAngle = angle;
            k();
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "shimmerAngle value must be between %d and %d", Arrays.copyOf(new Object[]{Byte.valueOf(c.a.INT64), (byte) 45}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            throw new IllegalArgumentException(str.toString());
        }
    }

    public final void setShimmerAnimationDuration(int durationMillis) {
        this.shimmerAnimationDuration = durationMillis;
        k();
    }

    public final void setShimmerColor(int shimmerColor) {
        this.shimmerColor = shimmerColor;
        k();
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility != 0) {
            stopShimmerAnimation();
        } else if (this.autoStart) {
            startShimmerAnimation();
        }
    }

    public final void startShimmerAnimation() {
        if (this.isAnimationStarted) {
            return;
        }
        if (getWidth() == 0) {
            b bVar = new b();
            this.startAnimationPreDrawListener = bVar;
            getViewTreeObserver().addOnPreDrawListener(bVar);
        } else {
            Animator shimmerAnimation = getShimmerAnimation();
            if (shimmerAnimation != null) {
                shimmerAnimation.start();
            }
            this.isAnimationStarted = true;
        }
    }

    public final void stopShimmerAnimation() {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.startAnimationPreDrawListener;
        if (onPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
        l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShimmerLayout(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerLayout(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ShimmerLayout, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.shimmerAngle = typedArrayObtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_angle, 20);
            this.shimmerAnimationDuration = typedArrayObtainStyledAttributes.getInteger(R$styleable.ShimmerLayout_shimmer_animation_duration, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
            this.shimmerColor = typedArrayObtainStyledAttributes.getColor(R$styleable.ShimmerLayout_shimmer_color, Color.parseColor("#FAFAFA"));
            this.autoStart = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_auto_start, false);
            this.maskWidth = typedArrayObtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_mask_width, 0.5f);
            this.gradientCenterColorWidth = typedArrayObtainStyledAttributes.getFloat(R$styleable.ShimmerLayout_shimmer_gradient_center_color_width, 0.1f);
            this.isAnimationReversed = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ShimmerLayout_shimmer_reverse_animation, false);
            typedArrayObtainStyledAttributes.recycle();
            setMaskWidth(this.maskWidth);
            setGradientCenterColorWidth(this.gradientCenterColorWidth);
            setShimmerAngle(this.shimmerAngle);
            if (this.autoStart && getVisibility() == 0) {
                startShimmerAnimation();
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public /* synthetic */ ShimmerLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
