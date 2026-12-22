package pro.xworld.app.views.guide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.views.guide.a;
import tn.d;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001QB)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010+J\u0015\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u0010+J\u0015\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006¢\u0006\u0004\b1\u0010+J\u0015\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0011¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\n2\u0006\u00105\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u0006¢\u0006\u0004\b;\u0010+J\u0015\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010+J\u0015\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\u0006¢\u0006\u0004\b?\u0010+J\u0015\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0006¢\u0006\u0004\bA\u0010+J\u0015\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bC\u0010+J\u0015\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0006¢\u0006\u0004\bE\u0010+J'\u0010J\u001a\u00020\n2\u0006\u0010G\u001a\u00020F2\u0006\u0010&\u001a\u00020H2\u0006\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010L\u001a\u00020\n2\u0006\u0010G\u001a\u00020F2\u0006\u0010&\u001a\u00020H2\u0006\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010KJ\u000f\u0010M\u001a\u00020\nH\u0002¢\u0006\u0004\bM\u0010\fJ\u000f\u0010N\u001a\u00020\nH\u0002¢\u0006\u0004\bN\u0010\fJ\u000f\u0010O\u001a\u00020\nH\u0002¢\u0006\u0004\bO\u0010\fJ\u000f\u0010P\u001a\u00020\nH\u0002¢\u0006\u0004\bP\u0010\fJ\u000f\u0010Q\u001a\u00020\nH\u0002¢\u0006\u0004\bQ\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fR\u0014\u0010S\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010RR\u0014\u0010U\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010RR\u0014\u0010X\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010WR\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010YR\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010YR\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010YR\u0016\u0010@\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010YR\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010YR\u0016\u0010D\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010]R\u0018\u0010`\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010YR\u0016\u0010c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010YR\u0014\u0010e\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010WR\u0014\u0010g\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010WR\u0018\u0010j\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010iR\u0014\u0010m\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010n\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010]R\u0016\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010YR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010YR\u0016\u0010t\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010]R\u0018\u0010v\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010WR\u0018\u0010x\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010WR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010YR\u0017\u0010\u0080\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010YR\u0018\u0010\u0082\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010YR\u0018\u0010\u0084\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010YR\u0018\u0010\u0086\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010YR\u0018\u0010\u0088\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010Y¨\u0006\u0089\u0001"}, d2 = {"Lpro/xworld/app/views/guide/MaskView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onDetachedFromWindow", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lpro/xworld/app/views/guide/MaskView$a;", "generateDefaultLayoutParams", "()Lpro/xworld/app/views/guide/MaskView$a;", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDraw", "Landroid/graphics/Rect;", "rect", "setTargetRect", "(Landroid/graphics/Rect;)V", "color", "setFullingColor", "(I)V", "alpha", "setFullingAlpha", "corner", "setTargetCorner", "style", "setTargetGraphStyle", "overlayTarget", "setOverlayTarget", "(Z)V", "outsideTouchable", "Ltn/d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOutsideTouchable", "(ZLtn/d;)V", "padding", "setPadding", "paddingLeft", "setPaddingLeft", "paddingTop", "setPaddingTop", "paddingRight", "setPaddingRight", "paddingBottom", "setPaddingBottom", "singularType", "setSingularType", "Landroid/view/View;", "child", "Landroid/graphics/RectF;", "targetParentPosition", "c", "(Landroid/view/View;Landroid/graphics/RectF;I)V", "h", "f", "g", "d", "e", "a", "Landroid/graphics/RectF;", "targetRect", "overlayRect", "childTmpRect", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "fullingPaint", "I", "i", "j", "k", "Z", "m", "Ltn/d;", "onTouchListener", "n", "o", "targetStyle", "p", "eraserPaint", "q", "strokePaint", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "eraserBitmap", "s", "Landroid/graphics/Canvas;", "eraserCanvas", "ignoreRePadding", "u", "initHeight", "v", "changedHeight", "w", "firstFlag", "x", "singularPaint1", "y", "singularPaint12", "", "z", "Ljava/lang/Float;", "stroke", o5.a.GPS_MEASUREMENT_IN_PROGRESS, "distance", "B", "distanceVar", "C", "distanceL", "D", "lastDistance", o5.a.LONGITUDE_EAST, "wait", "F", "alphaTemp", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaskView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskView.kt\npro/xworld/app/views/guide/MaskView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,568:1\n1#2:569\n*E\n"})
public final class MaskView extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public int distance;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    public int distanceVar;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int distanceL;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    public int lastDistance;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    public int wait;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int alphaTemp;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final RectF targetRect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final RectF overlayRect;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final RectF childTmpRect;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final Paint fullingPaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int padding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int paddingLeft;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int paddingTop;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int paddingRight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int paddingBottom;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public int singularType;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public boolean overlayTarget;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public boolean outsideTouchable;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public d onTouchListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int corner;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int targetStyle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final Paint eraserPaint;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final Paint strokePaint;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public Bitmap eraserBitmap;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final Canvas eraserCanvas;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public boolean ignoreRePadding;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public int initHeight;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public int changedHeight;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public boolean firstFlag;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public Paint singularPaint1;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public Paint singularPaint12;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public Float stroke;

    public MaskView(Context context) {
        this(context, null, 0, 6, null);
    }

    public final void a() {
        if (this.singularType != 1) {
            return;
        }
        d();
        if (this.stroke == null) {
            this.stroke = Float.valueOf(pro.xworld.app.views.guide.a.Companion.dp2px(1.0f));
        }
        Canvas canvas = this.eraserCanvas;
        float fCenterX = this.targetRect.centerX();
        float fCenterY = this.targetRect.centerY();
        float fWidth = this.targetRect.width() / 2;
        Float f10 = this.stroke;
        Intrinsics.checkNotNull(f10);
        float fFloatValue = fWidth + f10.floatValue();
        Paint paint = this.singularPaint1;
        Intrinsics.checkNotNull(paint);
        canvas.drawCircle(fCenterX, fCenterY, fFloatValue, paint);
        b();
    }

    public final void b() {
        if (this.singularType != 1) {
            return;
        }
        e();
        if (this.distance == 0) {
            a.C0615a c0615a = pro.xworld.app.views.guide.a.Companion;
            this.distance = c0615a.dp2px(40.0f);
            this.distanceL = c0615a.dp2px(34.0f);
            this.lastDistance = this.distance;
        }
        if (this.distanceVar == 0) {
            this.distanceVar = pro.xworld.app.views.guide.a.Companion.dp2px(2.0f);
        }
        if (this.wait == 0) {
            if (this.lastDistance > this.distanceL) {
                int i10 = this.alphaTemp + 42;
                this.alphaTemp = i10;
                if (i10 > 125) {
                    this.alphaTemp = 125;
                }
                Paint paint = this.singularPaint12;
                Intrinsics.checkNotNull(paint);
                paint.setAlpha(this.alphaTemp);
            } else {
                int i11 = this.alphaTemp + 16;
                this.alphaTemp = i11;
                if (i11 > 255) {
                    this.alphaTemp = 255;
                }
                Paint paint2 = this.singularPaint12;
                Intrinsics.checkNotNull(paint2);
                paint2.setAlpha(this.alphaTemp);
            }
        }
        Canvas canvas = this.eraserCanvas;
        float fCenterX = this.targetRect.centerX();
        float fCenterY = this.targetRect.centerY();
        float fWidth = (this.targetRect.width() / 2) + this.lastDistance;
        Paint paint3 = this.singularPaint12;
        Intrinsics.checkNotNull(paint3);
        canvas.drawCircle(fCenterX, fCenterY, fWidth, paint3);
        int i12 = this.lastDistance - this.distanceVar;
        this.lastDistance = i12;
        if (i12 < 0) {
            this.lastDistance = 0;
            int i13 = this.wait + 1;
            this.wait = i13;
            if (i13 > 16) {
                this.wait = 0;
                this.alphaTemp = 0;
                this.lastDistance = this.distance;
            }
        }
        postInvalidateDelayed(13L);
    }

    public final void c(View child, RectF rect, int targetParentPosition) {
        if (targetParentPosition == 16) {
            float f10 = this.targetRect.left;
            rect.left = f10;
            rect.right = f10 + child.getMeasuredWidth();
            return;
        }
        if (targetParentPosition == 32) {
            float f11 = 2;
            rect.left = (this.targetRect.width() - child.getMeasuredWidth()) / f11;
            rect.right = (this.targetRect.width() + child.getMeasuredWidth()) / f11;
            rect.offset(this.targetRect.left, 0.0f);
            return;
        }
        if (targetParentPosition == 48) {
            float f12 = this.targetRect.right;
            rect.right = f12;
            rect.left = f12 - child.getMeasuredWidth();
        } else {
            if (targetParentPosition != 64) {
                return;
            }
            rect.left = 0.0f;
            rect.right = child.getMeasuredWidth();
        }
    }

    public final void d() {
        if (this.singularPaint1 != null) {
            return;
        }
        Paint paint = new Paint();
        this.singularPaint1 = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(Color.parseColor("#FFFFFFFF"));
        Paint paint2 = this.singularPaint1;
        Intrinsics.checkNotNull(paint2);
        paint2.setFlags(1);
        Paint paint3 = this.singularPaint1;
        Intrinsics.checkNotNull(paint3);
        paint3.setAntiAlias(true);
        Paint paint4 = this.singularPaint1;
        Intrinsics.checkNotNull(paint4);
        paint4.setStyle(Paint.Style.STROKE);
        Paint paint5 = this.singularPaint1;
        Intrinsics.checkNotNull(paint5);
        paint5.setStrokeWidth(pro.xworld.app.views.guide.a.Companion.dp2px(4.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        long drawingTime = getDrawingTime();
        try {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                drawChild(canvas, getChildAt(i10), drawingTime);
            }
        } catch (NullPointerException e10) {
            e10.printStackTrace();
        }
    }

    public final void e() {
        if (this.singularPaint12 != null) {
            return;
        }
        Paint paint = new Paint();
        this.singularPaint12 = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(Color.parseColor("#80FFFFFF"));
        Paint paint2 = this.singularPaint12;
        Intrinsics.checkNotNull(paint2);
        paint2.setFlags(1);
        Paint paint3 = this.singularPaint12;
        Intrinsics.checkNotNull(paint3);
        paint3.setAntiAlias(true);
        Paint paint4 = this.singularPaint12;
        Intrinsics.checkNotNull(paint4);
        paint4.setStyle(Paint.Style.STROKE);
        Paint paint5 = this.singularPaint12;
        Intrinsics.checkNotNull(paint5);
        paint5.setStrokeWidth(pro.xworld.app.views.guide.a.Companion.dp2px(1.5f));
        Paint paint6 = this.singularPaint12;
        Intrinsics.checkNotNull(paint6);
        paint6.setAlpha(0);
    }

    public final void f() {
        g();
    }

    public final void g() {
        if (this.ignoreRePadding) {
            return;
        }
        this.ignoreRePadding = true;
        int i10 = this.padding;
        if (i10 != 0 && this.paddingLeft == 0) {
            this.targetRect.left -= i10;
        }
        if (i10 != 0 && this.paddingTop == 0) {
            this.targetRect.top -= i10;
        }
        if (i10 != 0 && this.paddingRight == 0) {
            this.targetRect.right += i10;
        }
        if (i10 != 0 && this.paddingBottom == 0) {
            this.targetRect.bottom += i10;
        }
        int i11 = this.paddingLeft;
        if (i11 != 0) {
            this.targetRect.left -= i11;
        }
        int i12 = this.paddingTop;
        if (i12 != 0) {
            this.targetRect.top -= i12;
        }
        int i13 = this.paddingRight;
        if (i13 != 0) {
            this.targetRect.right += i13;
        }
        int i14 = this.paddingBottom;
        if (i14 != 0) {
            this.targetRect.bottom += i14;
        }
    }

    public final void h(View child, RectF rect, int targetParentPosition) {
        if (targetParentPosition == 16) {
            float f10 = this.targetRect.top;
            rect.top = f10;
            rect.bottom = f10 + child.getMeasuredHeight();
            return;
        }
        if (targetParentPosition != 32) {
            if (targetParentPosition == 48) {
                RectF rectF = this.targetRect;
                rect.bottom = rectF.bottom;
                rect.top = rectF.bottom - child.getMeasuredHeight();
                return;
            } else if (targetParentPosition != 64) {
                return;
            }
        }
        float f11 = 2;
        rect.top = (this.targetRect.width() - child.getMeasuredHeight()) / f11;
        rect.bottom = (this.targetRect.width() + child.getMeasuredHeight()) / f11;
        rect.offset(0.0f, this.targetRect.top);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            clearFocus();
            this.eraserCanvas.setBitmap(null);
            this.eraserBitmap = null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i10 = this.changedHeight;
        if (i10 != 0) {
            this.targetRect.offset(0.0f, i10);
            this.initHeight += this.changedHeight;
            this.changedHeight = 0;
        }
        Bitmap bitmap = this.eraserBitmap;
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        this.eraserCanvas.drawColor(this.fullingPaint.getColor());
        if (!this.overlayTarget) {
            if (this.targetStyle == 1) {
                this.eraserCanvas.drawCircle(this.targetRect.centerX(), this.targetRect.centerY(), this.targetRect.width() / 2, this.eraserPaint);
                a();
            } else {
                Canvas canvas2 = this.eraserCanvas;
                RectF rectF = this.targetRect;
                int i11 = this.corner;
                canvas2.drawRoundRect(rectF, i11, i11, this.eraserPaint);
                if (this.fullingPaint.getAlpha() != 0) {
                    Canvas canvas3 = this.eraserCanvas;
                    RectF rectF2 = this.targetRect;
                    int i12 = this.corner;
                    canvas3.drawRoundRect(rectF2, i12, i12, this.strokePaint);
                }
            }
        }
        Bitmap bitmap2 = this.eraserBitmap;
        if (bitmap2 != null) {
            Intrinsics.checkNotNull(bitmap2);
            RectF rectF3 = this.overlayRect;
            canvas.drawBitmap(bitmap2, rectF3.left, rectF3.top, (Paint) null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.outsideTouchable) {
            return super.onInterceptTouchEvent(ev);
        }
        d dVar = this.onTouchListener;
        if (dVar == null) {
            return false;
        }
        dVar.onTouch();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        d dVar;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type pro.xworld.app.views.guide.MaskView.LayoutParams");
                a aVar = (a) layoutParams;
                int i11 = aVar.targetAnchor;
                if (i11 == 1) {
                    RectF rectF = this.childTmpRect;
                    float f10 = this.targetRect.left;
                    rectF.right = f10;
                    rectF.left = f10 - childAt.getMeasuredWidth();
                    h(childAt, this.childTmpRect, aVar.targetParentPosition);
                } else if (i11 == 2) {
                    RectF rectF2 = this.childTmpRect;
                    float f11 = this.targetRect.top;
                    rectF2.bottom = f11;
                    rectF2.top = f11 - childAt.getMeasuredHeight();
                    c(childAt, this.childTmpRect, aVar.targetParentPosition);
                } else if (i11 == 3) {
                    RectF rectF3 = this.childTmpRect;
                    float f12 = this.targetRect.right;
                    rectF3.left = f12;
                    rectF3.right = f12 + childAt.getMeasuredWidth();
                    h(childAt, this.childTmpRect, aVar.targetParentPosition);
                } else if (i11 == 4) {
                    RectF rectF4 = this.childTmpRect;
                    float f13 = this.targetRect.bottom;
                    rectF4.top = f13;
                    rectF4.bottom = f13 + childAt.getMeasuredHeight();
                    c(childAt, this.childTmpRect, aVar.targetParentPosition);
                } else if (i11 == 5) {
                    this.childTmpRect.left = (((int) this.targetRect.width()) - childAt.getMeasuredWidth()) >> 1;
                    this.childTmpRect.top = (((int) this.targetRect.height()) - childAt.getMeasuredHeight()) >> 1;
                    this.childTmpRect.right = (((int) this.targetRect.width()) + childAt.getMeasuredWidth()) >> 1;
                    this.childTmpRect.bottom = (((int) this.targetRect.height()) + childAt.getMeasuredHeight()) >> 1;
                    RectF rectF5 = this.childTmpRect;
                    RectF rectF6 = this.targetRect;
                    rectF5.offset(rectF6.left, rectF6.top);
                }
                RectF rectF7 = this.childTmpRect;
                a.C0615a c0615a = pro.xworld.app.views.guide.a.Companion;
                rectF7.offset(c0615a.dp2px(aVar.offsetX), c0615a.dp2px(aVar.offsetY));
                RectF rectF8 = this.childTmpRect;
                childAt.layout((int) rectF8.left, (int) rectF8.top, (int) rectF8.right, (int) rectF8.bottom);
                if (this.outsideTouchable && (dVar = this.onTouchListener) != null) {
                    dVar.onTouchRect(this.childTmpRect);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (this.firstFlag) {
            this.initHeight = size2;
            this.firstFlag = false;
        }
        int i10 = this.initHeight;
        this.changedHeight = (i10 <= size2 && i10 >= size2) ? 0 : size2 - i10;
        setMeasuredDimension(size, size2);
        this.overlayRect.set(0.0f, 0.0f, size, size2);
        f();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null) {
                measureChild(childAt, widthMeasureSpec, heightMeasureSpec);
            }
        }
    }

    public final void setFullingAlpha(int alpha) {
        this.fullingPaint.setAlpha(alpha);
    }

    public final void setFullingColor(int color) {
        this.fullingPaint.setColor(color);
    }

    public final void setOutsideTouchable(boolean outsideTouchable, d listener) {
        this.outsideTouchable = outsideTouchable;
        this.onTouchListener = listener;
    }

    public final void setOverlayTarget(boolean overlayTarget) {
        this.overlayTarget = overlayTarget;
    }

    public final void setPadding(int padding) {
        this.padding = padding;
    }

    public final void setPaddingBottom(int paddingBottom) {
        this.paddingBottom = paddingBottom;
    }

    public final void setPaddingLeft(int paddingLeft) {
        this.paddingLeft = paddingLeft;
    }

    public final void setPaddingRight(int paddingRight) {
        this.paddingRight = paddingRight;
    }

    public final void setPaddingTop(int paddingTop) {
        this.paddingTop = paddingTop;
    }

    public final void setSingularType(int singularType) {
        this.singularType = singularType;
    }

    public final void setTargetCorner(int corner) {
        this.corner = corner;
    }

    public final void setTargetGraphStyle(int style) {
        this.targetStyle = style;
    }

    public final void setTargetRect(Rect rect) {
        if (rect == null) {
            return;
        }
        this.targetRect.set(rect);
    }

    public MaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @Override // android.view.ViewGroup
    @NotNull
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public static final class a extends ViewGroup.LayoutParams {
        public static final int ANCHOR_BOTTOM = 4;
        public static final int ANCHOR_LEFT = 1;
        public static final int ANCHOR_OVER = 5;
        public static final int ANCHOR_RIGHT = 3;
        public static final int ANCHOR_TOP = 2;

        @NotNull
        public static final C0614a Companion = new C0614a(null);
        public static final int PARENT_CENTER = 32;
        public static final int PARENT_END = 48;
        public static final int PARENT_NONE = 64;
        public static final int PARENT_START = 16;
        public int offsetX;
        public int offsetY;
        public int targetAnchor;
        public int targetParentPosition;

        /* JADX INFO: renamed from: pro.xworld.app.views.guide.MaskView$a$a, reason: collision with other inner class name */
        public static final class C0614a {
            public /* synthetic */ C0614a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0614a() {
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.targetAnchor = 4;
            this.targetParentPosition = 32;
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.targetAnchor = 4;
            this.targetParentPosition = 32;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.targetAnchor = 4;
            this.targetParentPosition = 32;
        }
    }

    public MaskView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.targetRect = new RectF();
        RectF rectF = new RectF();
        this.overlayRect = rectF;
        this.childTmpRect = new RectF();
        this.firstFlag = true;
        setWillNotDraw(false);
        Object systemService = getContext().getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        rectF.set(0.0f, 0.0f, i11, i12);
        this.eraserBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        Bitmap bitmap = this.eraserBitmap;
        Intrinsics.checkNotNull(bitmap);
        this.eraserCanvas = new Canvas(bitmap);
        this.fullingPaint = new Paint();
        Paint paint = new Paint();
        this.eraserPaint = paint;
        paint.setColor(Color.parseColor("#FFFFFF"));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setFlags(1);
        Paint paint2 = new Paint();
        this.strokePaint = paint2;
        paint2.setColor(-1);
        paint2.setFlags(1);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pro.xworld.app.views.guide.a.Companion.dp2px(1.0f));
        setClipChildren(false);
        setClipToPadding(false);
    }

    public /* synthetic */ MaskView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
