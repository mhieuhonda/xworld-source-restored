package un;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends un.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public BitmapShader f46835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RectF f46836p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Paint f46837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Matrix f46838r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f46839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f46840t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f46841u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Path f46842v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Paint f46843w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Path f46844x;

    public static final class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            if (d.this.isCircleType()) {
                Rect rect = new Rect();
                d.this.calculateBounds().roundOut(rect);
                outline.setRoundRect(rect, rect.width() / 2.0f);
            } else {
                if (d.this.getMTopLeft() <= 0.0f && d.this.getMTopRight() <= 0.0f && d.this.getMBottomLeft() <= 0.0f && d.this.getMBottomRight() <= 0.0f) {
                    outline.setRoundRect(0, 0, d.this.getMContainer().getWidth(), d.this.getMContainer().getHeight(), d.this.getMRoundRadius());
                    return;
                }
                Path path = new Path();
                path.addRoundRect(d.this.calculateBounds(), new float[]{d.this.getMTopLeft(), d.this.getMTopLeft(), d.this.getMTopRight(), d.this.getMTopRight(), d.this.getMBottomRight(), d.this.getMBottomRight(), d.this.getMBottomLeft(), d.this.getMBottomLeft()}, Path.Direction.CCW);
                outline.setConvexPath(path);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull View view, @NotNull Context context, AttributeSet attributeSet, @NotNull int[] attrs, @NotNull int[] attrIndex) {
        super(view, context, attributeSet, attrs, attrIndex);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attrIndex, "attrIndex");
        this.f46841u = new RectF();
        this.f46842v = new Path();
        this.f46844x = new Path();
        getMContainer().setWillNotDraw(false);
        this.f46836p = new RectF();
        this.f46837q = new Paint();
        this.f46838r = new Matrix();
        this.f46843w = new Paint();
    }

    @Override // un.a, un.b
    @TargetApi(21)
    public void afterDispatchDraw(Canvas canvas) {
        getMContainer().setOutlineProvider(new a());
    }

    public final void b(Drawable drawable) {
        setMRoundBackgroundDrawable(drawable);
        setMRoundBackgroundBitmap(getBitmapFromDrawable(getMRoundBackgroundDrawable()));
        c();
        getMContainer().invalidate();
    }

    @Override // un.a, un.b
    @TargetApi(21)
    public void beforeDispatchDraw(Canvas canvas) {
        getMContainer().setClipToOutline(true);
    }

    public final void c() {
        if (getMRoundBackgroundDrawable() == null || getMRoundBackgroundBitmap() == null) {
            return;
        }
        Bitmap mRoundBackgroundBitmap = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap);
        this.f46839s = mRoundBackgroundBitmap.getWidth();
        Bitmap mRoundBackgroundBitmap2 = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap2);
        this.f46840t = mRoundBackgroundBitmap2.getHeight();
        Bitmap mRoundBackgroundBitmap3 = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f46835o = new BitmapShader(mRoundBackgroundBitmap3, tileMode, tileMode);
        Bitmap mRoundBackgroundBitmap4 = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap4);
        if (mRoundBackgroundBitmap4.getWidth() != 2) {
            f();
        }
        this.f46837q.setAntiAlias(true);
        this.f46837q.setShader(this.f46835o);
    }

    public final void d() {
        RectF rectFCalculateBounds = calculateBounds();
        float mShadowSize = rectFCalculateBounds.left + getMShadowSize();
        float mShadowSize2 = rectFCalculateBounds.top + getMShadowSize();
        float mShadowSize3 = rectFCalculateBounds.right - getMShadowSize();
        float mShadowSize4 = rectFCalculateBounds.bottom - getMShadowSize();
        this.f46836p.set(mShadowSize, mShadowSize2, mShadowSize3, mShadowSize4);
        if (getMShadowOffsetX() > 0) {
            mShadowSize += getMShadowOffsetX();
        } else {
            mShadowSize3 += getMShadowOffsetX();
        }
        if (getMShadowOffsetY() > 0) {
            mShadowSize2 += getMShadowOffsetY();
        } else {
            mShadowSize4 += getMShadowOffsetY();
        }
        this.f46841u.set(mShadowSize, mShadowSize2, mShadowSize3, mShadowSize4);
    }

    public final void e() {
        if (getMShadowSize() <= 0) {
            this.f46843w.clearShadowLayer();
            return;
        }
        this.f46843w.setColor(0);
        this.f46843w.setStyle(Paint.Style.STROKE);
        this.f46843w.setStrokeWidth(getMShadowSize() / 4);
        if (androidx.core.graphics.c.setAlphaComponent(getMShadowColor(), 255) == getMShadowColor()) {
            setMShadowColor(androidx.core.graphics.c.setAlphaComponent(getMShadowColor(), 254));
        }
        this.f46843w.setColor(getMShadowColor());
        this.f46843w.setMaskFilter(new BlurMaskFilter(getMShadowSize() / 1.2f, BlurMaskFilter.Blur.NORMAL));
    }

    public final void f() {
        float fWidth;
        float fHeight;
        this.f46838r.set(null);
        float fWidth2 = 0.0f;
        if (this.f46839s * this.f46836p.height() > this.f46836p.width() * this.f46840t) {
            fWidth = this.f46836p.height() / this.f46840t;
            fHeight = 0.0f;
            fWidth2 = (this.f46836p.width() - (this.f46839s * fWidth)) * 0.5f;
        } else {
            fWidth = this.f46836p.width() / this.f46839s;
            fHeight = (this.f46836p.height() - (this.f46840t * fWidth)) * 0.5f;
        }
        this.f46838r.setScale(fWidth, fWidth);
        if (isBGCenterCrop()) {
            Matrix matrix = this.f46838r;
            RectF rectF = this.f46836p;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
        }
        BitmapShader bitmapShader = this.f46835o;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(this.f46838r);
        }
    }

    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    @Override // un.a, un.b
    public boolean onDraw(Canvas canvas) {
        ?? r21;
        if (isCircleType()) {
            if (getMShadowSize() > 0 && canvas != null) {
                canvas.drawOval(this.f46841u, this.f46843w);
            }
            if (canvas != null) {
                canvas.drawCircle(this.f46836p.centerX(), this.f46836p.centerY(), kotlin.ranges.f.coerceAtMost(this.f46836p.height() / 2.0f, this.f46836p.width() / 2.0f), this.f46837q);
            }
        } else {
            if (getMTopLeft() > 0.0f || getMTopRight() > 0.0f || getMBottomLeft() > 0.0f || getMBottomRight() > 0.0f) {
                if (getMShadowSize() > 0) {
                    this.f46842v.reset();
                    r21 = 1;
                    r21 = 1;
                    this.f46842v.addRoundRect(this.f46841u, new float[]{getMTopLeft(), getMTopLeft(), getMTopRight(), getMTopRight(), getMBottomRight(), getMBottomRight(), getMBottomLeft(), getMBottomLeft()}, Path.Direction.CW);
                    if (canvas != null) {
                        canvas.drawPath(this.f46842v, this.f46843w);
                    }
                } else {
                    r21 = 1;
                }
                this.f46844x.reset();
                Path path = this.f46844x;
                RectF rectF = this.f46836p;
                float mTopLeft = getMTopLeft();
                float mTopLeft2 = getMTopLeft();
                float mTopRight = getMTopRight();
                float mTopRight2 = getMTopRight();
                float mBottomRight = getMBottomRight();
                float mBottomRight2 = getMBottomRight();
                float mBottomLeft = getMBottomLeft();
                float mBottomLeft2 = getMBottomLeft();
                float[] fArr = new float[8];
                fArr[0] = mTopLeft;
                fArr[r21] = mTopLeft2;
                fArr[2] = mTopRight;
                fArr[3] = mTopRight2;
                fArr[4] = mBottomRight;
                fArr[5] = mBottomRight2;
                fArr[6] = mBottomLeft;
                fArr[7] = mBottomLeft2;
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
                if (canvas == null) {
                    return r21;
                }
                canvas.drawPath(this.f46844x, this.f46837q);
                return r21;
            }
            if (getMShadowSize() > 0 && canvas != null) {
                canvas.drawRoundRect(this.f46841u, getMRoundRadius(), getMRoundRadius(), this.f46843w);
            }
            if (canvas != null) {
                canvas.drawRoundRect(this.f46836p, getMRoundRadius(), getMRoundRadius(), this.f46837q);
            }
        }
        return true;
    }

    @Override // un.a, un.b
    public void onLayout(int i10, int i11, int i12, int i13) {
        d();
        c();
        e();
    }

    @Override // un.a, un.b
    public void setBackground(Drawable drawable) {
        b(drawable);
    }

    @Override // un.a, un.b
    public void setBackgroundColor(int i10) {
        ColorDrawable colorDrawable = new ColorDrawable(i10);
        this.f46837q.setColor(i10);
        b(colorDrawable);
    }

    @Override // un.a, un.b
    public void setBackgroundDrawable(Drawable drawable) {
        b(drawable);
    }

    @Override // un.a, un.b
    public void setBackgroundResource(int i10) {
        Drawable drawable = getMContainer().getContext().getResources().getDrawable(i10);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        b(drawable);
    }
}
