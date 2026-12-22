package pro.xworld.app.views.shapelayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.f;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010&\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u0010\u001d\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010/R\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010/R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010<\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010)R\u0014\u0010?\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u0010,R\u0016\u0010C\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010/R\u0016\u0010E\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010/¨\u0006F"}, d2 = {"Lpro/xworld/app/views/shapelayout/ShapeRoundLayout;", "Lpro/xworld/app/views/shapelayout/ShapeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "requiresShapeUpdate", "()V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "b", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", Constants.MessagePayloadKeys.FROM, "width", "height", "g", "(FFF)F", "Landroid/graphics/RectF;", "rect", "topLeftRadius", "topRightRadius", "bottomRightRadius", "bottomLeftRadius", "", "useBezier", "Landroid/graphics/Path;", "d", "(Landroid/graphics/RectF;FFFFZ)Landroid/graphics/Path;", "dw", "dh", "f", "(Landroid/graphics/RectF;FF)Landroid/graphics/Path;", "h", "Landroid/graphics/RectF;", "rectF", "i", "I", "roundType", "j", "F", "radius", "k", "radiusDouble", "l", "m", "n", "o", "Landroid/graphics/Paint;", "p", "Landroid/graphics/Paint;", "borderPaint", "q", "borderRectF", "r", "Landroid/graphics/Path;", "borderPath", "s", "borderColor", "t", "borderWidth", "u", "borderHalf", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShapeRoundLayout extends ShapeLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final RectF rectF;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int roundType;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public float radius;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public float radiusDouble;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public float topLeftRadius;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public float topRightRadius;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public float bottomRightRadius;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public float bottomLeftRadius;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final Paint borderPaint;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final RectF borderRectF;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final Path borderPath;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public int borderColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public float borderWidth;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public float borderHalf;

    public static final class a implements vn.a {
        public a() {
        }

        @Override // vn.a
        public Path createClipPath(int i10, int i11) {
            float f10 = i10;
            float f11 = i11;
            ShapeRoundLayout.this.rectF.set(0.0f, 0.0f, f10, f11);
            if (ShapeRoundLayout.this.roundType == 1) {
                ShapeRoundLayout shapeRoundLayout = ShapeRoundLayout.this;
                return shapeRoundLayout.f(shapeRoundLayout.rectF, (f10 * 17.0f) / 22.0f, (f11 * 17.0f) / 22.0f);
            }
            ShapeRoundLayout shapeRoundLayout2 = ShapeRoundLayout.this;
            RectF rectF = shapeRoundLayout2.rectF;
            ShapeRoundLayout shapeRoundLayout3 = ShapeRoundLayout.this;
            float fG = shapeRoundLayout3.g(shapeRoundLayout3.topLeftRadius, f10, f11);
            ShapeRoundLayout shapeRoundLayout4 = ShapeRoundLayout.this;
            float fG2 = shapeRoundLayout4.g(shapeRoundLayout4.topRightRadius, f10, f11);
            ShapeRoundLayout shapeRoundLayout5 = ShapeRoundLayout.this;
            float fG3 = shapeRoundLayout5.g(shapeRoundLayout5.bottomRightRadius, f10, f11);
            ShapeRoundLayout shapeRoundLayout6 = ShapeRoundLayout.this;
            return ShapeRoundLayout.e(shapeRoundLayout2, rectF, fG, fG2, fG3, shapeRoundLayout6.g(shapeRoundLayout6.bottomLeftRadius, f10, f11), false, 32, null);
        }

        @Override // vn.a
        public boolean requiresBitmap() {
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShapeRoundLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ Path e(ShapeRoundLayout shapeRoundLayout, RectF rectF, float f10, float f11, float f12, float f13, boolean z10, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        return shapeRoundLayout.d(rectF, f10, f11, f12, f13, z10);
    }

    public final void b(Context context, AttributeSet attrs) {
        this.borderPaint.setStyle(Paint.Style.STROKE);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.ShapeRoundLayout);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeRoundLayout_shape_round_type, 0);
            this.roundType = i10;
            if (i10 == 1) {
                this.radius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeRoundLayout_shape_round_radius, (int) this.radius);
            } else {
                this.topLeftRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeRoundLayout_shape_round_topLeftRadius, (int) this.topLeftRadius);
                this.topRightRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeRoundLayout_shape_round_topRightRadius, (int) this.topRightRadius);
                this.bottomLeftRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeRoundLayout_shape_round_bottomLeftRadius, (int) this.bottomLeftRadius);
                this.bottomRightRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeRoundLayout_shape_round_bottomRightRadius, (int) this.bottomRightRadius);
            }
            this.borderColor = typedArrayObtainStyledAttributes.getColor(R$styleable.ShapeRoundLayout_shape_round_borderColor, this.borderColor);
            this.borderWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeRoundLayout_shape_round_borderWidth, (int) this.borderWidth);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.borderHalf = this.borderWidth / 2.0f;
        this.radiusDouble = this.radius * 2;
        super.setClipPathCreator(new a());
    }

    public final Path d(RectF rect, float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius, boolean useBezier) {
        float f10;
        Path path = new Path();
        float f11 = rect.left;
        float f12 = rect.top;
        float f13 = rect.bottom;
        float f14 = rect.right;
        float fCoerceAtMost = f.coerceAtMost(rect.width() / 2.0f, rect.height() / 2.0f);
        float fAbs = Math.abs(topLeftRadius);
        float fAbs2 = Math.abs(topRightRadius);
        float fAbs3 = Math.abs(bottomLeftRadius);
        float fAbs4 = Math.abs(bottomRightRadius);
        if (fAbs > fCoerceAtMost) {
            fAbs = fCoerceAtMost;
        }
        if (fAbs2 > fCoerceAtMost) {
            fAbs2 = fCoerceAtMost;
        }
        if (fAbs3 > fCoerceAtMost) {
            fAbs3 = fCoerceAtMost;
        }
        if (fAbs4 <= fCoerceAtMost) {
            fCoerceAtMost = fAbs4;
        }
        float f15 = f11 + fAbs;
        path.moveTo(f15, f12);
        path.lineTo(f14 - fAbs2, f12);
        if (useBezier) {
            path.quadTo(f14, f12, f14, fAbs2 + f12);
            f10 = 2.0f;
        } else {
            float f16 = fAbs2 * 2.0f;
            f10 = 2.0f;
            path.arcTo(new RectF(f14 - f16, f12, f14, f16 + f12), -90.0f, topRightRadius > 0.0f ? 90.0f : -270.0f);
        }
        path.lineTo(f14, f13 - fCoerceAtMost);
        if (useBezier) {
            path.quadTo(f14, f13, f14 - fCoerceAtMost, f13);
        } else {
            float f17 = fCoerceAtMost > 0.0f ? 90.0f : -270.0f;
            float f18 = fCoerceAtMost * f10;
            path.arcTo(new RectF(f14 - f18, f13 - f18, f14, f13), 0.0f, f17);
        }
        path.lineTo(f11 + fAbs3, f13);
        if (useBezier) {
            path.quadTo(f11, f13, f11, f13 - fAbs3);
        } else {
            float f19 = fAbs3 > 0.0f ? 90.0f : -270.0f;
            float f20 = fAbs3 * f10;
            path.arcTo(new RectF(f11, f13 - f20, f20 + f11, f13), 90.0f, f19);
        }
        path.lineTo(f11, f12 + fAbs);
        if (useBezier) {
            path.quadTo(f11, f12, f15, f12);
        } else {
            float f21 = fAbs > 0.0f ? 90.0f : -270.0f;
            float f22 = fAbs * f10;
            path.arcTo(new RectF(f11, f12, f11 + f22, f22 + f12), 180.0f, f21);
        }
        path.close();
        return path;
    }

    @Override // pro.xworld.app.views.shapelayout.ShapeLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        float f10 = this.borderWidth;
        if (f10 > 0.0f) {
            this.borderPaint.setStrokeWidth(f10);
            this.borderPaint.setColor(this.borderColor);
            canvas.drawPath(this.borderPath, this.borderPaint);
        }
    }

    public final Path f(RectF rect, float dw, float dh2) {
        Path path = new Path();
        float f10 = rect.left;
        float f11 = rect.top;
        float f12 = rect.bottom;
        float f13 = rect.right;
        path.moveTo(this.radius + f10, f11);
        path.lineTo(f13 - this.radius, f11);
        float f14 = this.radiusDouble;
        path.arcTo(new RectF(f13 - f14, f11, f13, f14 + f11), -90.0f, 90.0f);
        path.lineTo(f13, dh2 - this.radius);
        float f15 = this.radiusDouble;
        path.arcTo(new RectF(f13 - f15, dh2 - f15, f13, dh2), 0.0f, 90.0f);
        float f16 = this.radius;
        float f17 = 2;
        path.arcTo(new RectF(dw, dh2, (((f13 - dw) - f16) * f17) + dw, (((f12 - dh2) - f16) * f17) + dh2), -90.0f, -90.0f);
        float f18 = this.radiusDouble;
        path.arcTo(new RectF(dw - f18, f12 - f18, dw, f12), 0.0f, 90.0f);
        path.lineTo(this.radius + f10, f12);
        float f19 = this.radiusDouble;
        path.arcTo(new RectF(f10, f12 - f19, f19 + f10, f12), 90.0f, 90.0f);
        path.lineTo(f10, this.radius + f11);
        float f20 = this.radiusDouble;
        path.arcTo(new RectF(f10, f11, f10 + f20, f20 + f11), -180.0f, 90.0f);
        path.close();
        return path;
    }

    public final float g(float from, float width, float height) {
        return f.coerceAtMost(from, f.coerceAtMost(width, height));
    }

    @Override // pro.xworld.app.views.shapelayout.ShapeLayout
    public void requiresShapeUpdate() {
        RectF rectF = this.borderRectF;
        float f10 = this.borderHalf;
        rectF.set(f10, f10, getWidth() - this.borderHalf, getHeight() - this.borderHalf);
        if (this.roundType == 1) {
            this.borderPath.set(f(this.borderRectF, ((getWidth() * 17.0f) / 22.0f) - this.borderHalf, ((getHeight() * 17.0f) / 22.0f) - this.borderHalf));
        } else {
            this.borderPath.set(e(this, this.borderRectF, this.topLeftRadius, this.topRightRadius, this.bottomRightRadius, this.bottomLeftRadius, false, 32, null));
        }
        super.requiresShapeUpdate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShapeRoundLayout(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShapeRoundLayout(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rectF = new RectF();
        this.borderPaint = new Paint(1);
        this.borderRectF = new RectF();
        this.borderPath = new Path();
        this.borderColor = -1;
        b(context, attributeSet);
    }

    public /* synthetic */ ShapeRoundLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
