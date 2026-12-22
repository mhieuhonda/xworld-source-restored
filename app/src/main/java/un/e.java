package un;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public BitmapShader f46846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Path f46847p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RectF f46848q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Paint f46849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Matrix f46850s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f46851t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f46852u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f46853v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Path f46854w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Paint f46855x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Path f46856y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull View view, @NotNull Context context, AttributeSet attributeSet, @NotNull int[] attrs, @NotNull int[] attrIndex) {
        super(view, context, attributeSet, attrs, attrIndex);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attrIndex, "attrIndex");
        this.f46853v = new RectF();
        this.f46854w = new Path();
        this.f46856y = new Path();
        b();
    }

    private final void c(Drawable drawable) {
        setMRoundBackgroundDrawable(drawable);
        setMRoundBackgroundBitmap(getBitmapFromDrawable(getMRoundBackgroundDrawable()));
        d();
        getMContainer().invalidate();
    }

    private final void d() {
        if (getMRoundBackgroundDrawable() == null || getMRoundBackgroundBitmap() == null) {
            return;
        }
        Bitmap mRoundBackgroundBitmap = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap);
        this.f46851t = mRoundBackgroundBitmap.getWidth();
        Bitmap mRoundBackgroundBitmap2 = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap2);
        this.f46852u = mRoundBackgroundBitmap2.getHeight();
        Bitmap mRoundBackgroundBitmap3 = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f46846o = new BitmapShader(mRoundBackgroundBitmap3, tileMode, tileMode);
        Bitmap mRoundBackgroundBitmap4 = getMRoundBackgroundBitmap();
        Intrinsics.checkNotNull(mRoundBackgroundBitmap4);
        if (mRoundBackgroundBitmap4.getWidth() != 2) {
            h();
        }
        Paint paint = this.f46849r;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBitmapPaint");
            paint = null;
        }
        paint.setAntiAlias(true);
        Paint paint3 = this.f46849r;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBitmapPaint");
        } else {
            paint2 = paint3;
        }
        paint2.setShader(this.f46846o);
    }

    private final void e() {
        RectF rectFCalculateBounds = calculateBounds();
        float mShadowSize = rectFCalculateBounds.left + getMShadowSize();
        float mShadowSize2 = rectFCalculateBounds.top + getMShadowSize();
        float mShadowSize3 = rectFCalculateBounds.right - getMShadowSize();
        float mShadowSize4 = rectFCalculateBounds.bottom - getMShadowSize();
        RectF rectF = this.f46848q;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
            rectF = null;
        }
        rectF.set(mShadowSize, mShadowSize2, mShadowSize3, mShadowSize4);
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
        this.f46853v.set(mShadowSize, mShadowSize2, mShadowSize3, mShadowSize4);
    }

    private final void g() {
        Paint paint = null;
        if (getMShadowSize() <= 0) {
            Paint paint2 = this.f46855x;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
            } else {
                paint = paint2;
            }
            paint.clearShadowLayer();
            return;
        }
        Paint paint3 = this.f46855x;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
            paint3 = null;
        }
        paint3.setColor(0);
        Paint paint4 = this.f46855x;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
            paint4 = null;
        }
        paint4.setStyle(Paint.Style.STROKE);
        Paint paint5 = this.f46855x;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
            paint5 = null;
        }
        paint5.setStrokeWidth(getMShadowSize() / 4);
        if (androidx.core.graphics.c.setAlphaComponent(getMShadowColor(), 255) == getMShadowColor()) {
            setMShadowColor(androidx.core.graphics.c.setAlphaComponent(getMShadowColor(), 254));
        }
        Paint paint6 = this.f46855x;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
            paint6 = null;
        }
        paint6.setColor(getMShadowColor());
        Paint paint7 = this.f46855x;
        if (paint7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
        } else {
            paint = paint7;
        }
        paint.setMaskFilter(new BlurMaskFilter(getMShadowSize() / 1.2f, BlurMaskFilter.Blur.NORMAL));
    }

    private final void h() {
        float fWidth;
        float fHeight;
        Matrix matrix = this.f46850s;
        Matrix matrix2 = null;
        if (matrix == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShaderMatrix");
            matrix = null;
        }
        matrix.set(null);
        float f10 = this.f46851t;
        RectF rectF = this.f46848q;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
            rectF = null;
        }
        float fHeight2 = f10 * rectF.height();
        RectF rectF2 = this.f46848q;
        if (rectF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
            rectF2 = null;
        }
        float f11 = 0.0f;
        if (fHeight2 > rectF2.width() * this.f46852u) {
            RectF rectF3 = this.f46848q;
            if (rectF3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                rectF3 = null;
            }
            fWidth = rectF3.height() / this.f46852u;
            RectF rectF4 = this.f46848q;
            if (rectF4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                rectF4 = null;
            }
            float fWidth2 = (rectF4.width() - (this.f46851t * fWidth)) * 0.5f;
            fHeight = 0.0f;
            f11 = fWidth2;
        } else {
            RectF rectF5 = this.f46848q;
            if (rectF5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                rectF5 = null;
            }
            fWidth = rectF5.width() / this.f46851t;
            RectF rectF6 = this.f46848q;
            if (rectF6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                rectF6 = null;
            }
            fHeight = (rectF6.height() - (this.f46852u * fWidth)) * 0.5f;
        }
        Matrix matrix3 = this.f46850s;
        if (matrix3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShaderMatrix");
            matrix3 = null;
        }
        matrix3.setScale(fWidth, fWidth);
        if (isBGCenterCrop()) {
            Matrix matrix4 = this.f46850s;
            if (matrix4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShaderMatrix");
                matrix4 = null;
            }
            float f12 = (int) (f11 + 0.5f);
            RectF rectF7 = this.f46848q;
            if (rectF7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                rectF7 = null;
            }
            float f13 = f12 + rectF7.left;
            float f14 = (int) (fHeight + 0.5f);
            RectF rectF8 = this.f46848q;
            if (rectF8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                rectF8 = null;
            }
            matrix4.postTranslate(f13, f14 + rectF8.top);
        }
        BitmapShader bitmapShader = this.f46846o;
        if (bitmapShader != null) {
            Matrix matrix5 = this.f46850s;
            if (matrix5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mShaderMatrix");
            } else {
                matrix2 = matrix5;
            }
            bitmapShader.setLocalMatrix(matrix2);
        }
    }

    public final void b() {
        getMContainer().setWillNotDraw(false);
        this.f46848q = new RectF();
        this.f46847p = new Path();
        this.f46849r = new Paint();
        this.f46850s = new Matrix();
        this.f46855x = new Paint();
    }

    @Override // un.a, un.b
    public void beforeDispatchDraw(Canvas canvas) {
        if (canvas != null) {
            Path path = this.f46847p;
            if (path == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPath");
                path = null;
            }
            canvas.clipPath(path);
        }
    }

    public final void f() {
        Path path = this.f46847p;
        Path path2 = null;
        if (path == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            path = null;
        }
        path.reset();
        if (isCircleType()) {
            Path path3 = this.f46847p;
            if (path3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPath");
            } else {
                path2 = path3;
            }
            path2.addOval(calculateBounds(), Path.Direction.CCW);
            return;
        }
        if (getMTopLeft() > 0.0f || getMTopRight() > 0.0f || getMBottomLeft() > 0.0f || getMBottomRight() > 0.0f) {
            Path path4 = this.f46847p;
            if (path4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPath");
            } else {
                path2 = path4;
            }
            path2.addRoundRect(calculateBounds(), new float[]{getMTopLeft(), getMTopLeft(), getMTopRight(), getMTopRight(), getMBottomRight(), getMBottomRight(), getMBottomLeft(), getMBottomLeft()}, Path.Direction.CCW);
            return;
        }
        Path path5 = this.f46847p;
        if (path5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
        } else {
            path2 = path5;
        }
        path2.addRoundRect(calculateBounds(), getMRoundRadius(), getMRoundRadius(), Path.Direction.CCW);
    }

    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    @Override // un.a, un.b
    public boolean onDraw(Canvas canvas) {
        char c10;
        ?? r16;
        Paint paint;
        Paint paint2;
        Paint paint3;
        if (isCircleType()) {
            if (getMShadowSize() > 0 && canvas != null) {
                RectF rectF = this.f46853v;
                Paint paint4 = this.f46855x;
                if (paint4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
                    paint4 = null;
                }
                canvas.drawOval(rectF, paint4);
            }
            if (canvas != null) {
                RectF rectF2 = this.f46848q;
                if (rectF2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                    rectF2 = null;
                }
                float fCenterX = rectF2.centerX();
                RectF rectF3 = this.f46848q;
                if (rectF3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                    rectF3 = null;
                }
                float fCenterY = rectF3.centerY();
                RectF rectF4 = this.f46848q;
                if (rectF4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                    rectF4 = null;
                }
                float fHeight = rectF4.height() / 2.0f;
                RectF rectF5 = this.f46848q;
                if (rectF5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                    rectF5 = null;
                }
                float fCoerceAtMost = kotlin.ranges.f.coerceAtMost(fHeight, rectF5.width() / 2.0f);
                Paint paint5 = this.f46849r;
                if (paint5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBitmapPaint");
                    paint3 = null;
                } else {
                    paint3 = paint5;
                }
                canvas.drawCircle(fCenterX, fCenterY, fCoerceAtMost, paint3);
            }
        } else {
            if (getMTopLeft() > 0.0f || getMTopRight() > 0.0f || getMBottomLeft() > 0.0f || getMBottomRight() > 0.0f) {
                if (getMShadowSize() > 0) {
                    this.f46854w.reset();
                    r16 = 1;
                    r16 = 1;
                    char c11 = 7;
                    this.f46854w.addRoundRect(this.f46853v, new float[]{getMTopLeft(), getMTopLeft(), getMTopRight(), getMTopRight(), getMBottomRight(), getMBottomRight(), getMBottomLeft(), getMBottomLeft()}, Path.Direction.CW);
                    c10 = c11;
                    if (canvas != null) {
                        Path path = this.f46854w;
                        Paint paint6 = this.f46855x;
                        if (paint6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
                            paint6 = null;
                        }
                        canvas.drawPath(path, paint6);
                        c10 = c11;
                    }
                } else {
                    c10 = 7;
                    r16 = 1;
                }
                this.f46856y.reset();
                Path path2 = this.f46856y;
                RectF rectF6 = this.f46848q;
                if (rectF6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                    rectF6 = null;
                }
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
                fArr[r16] = mTopLeft2;
                fArr[2] = mTopRight;
                fArr[3] = mTopRight2;
                fArr[4] = mBottomRight;
                fArr[5] = mBottomRight2;
                fArr[6] = mBottomLeft;
                fArr[c10] = mBottomLeft2;
                path2.addRoundRect(rectF6, fArr, Path.Direction.CW);
                if (canvas == null) {
                    return r16;
                }
                Paint paint7 = this.f46849r;
                if (paint7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBitmapPaint");
                    paint = null;
                } else {
                    paint = paint7;
                }
                canvas.drawPath(path2, paint);
                return r16;
            }
            if (getMShadowSize() > 0 && canvas != null) {
                RectF rectF7 = this.f46853v;
                float mRoundRadius = getMRoundRadius();
                float mRoundRadius2 = getMRoundRadius();
                Paint paint8 = this.f46855x;
                if (paint8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShadowPaint");
                    paint8 = null;
                }
                canvas.drawRoundRect(rectF7, mRoundRadius, mRoundRadius2, paint8);
            }
            if (canvas != null) {
                RectF rectF8 = this.f46848q;
                if (rectF8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDrawableRect");
                    rectF8 = null;
                }
                float mRoundRadius3 = getMRoundRadius();
                float mRoundRadius4 = getMRoundRadius();
                Paint paint9 = this.f46849r;
                if (paint9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBitmapPaint");
                    paint2 = null;
                } else {
                    paint2 = paint9;
                }
                canvas.drawRoundRect(rectF8, mRoundRadius3, mRoundRadius4, paint2);
            }
        }
        return true;
    }

    @Override // un.a, un.b
    public void onLayout(int i10, int i11, int i12, int i13) {
        e();
        d();
        g();
        f();
    }

    @Override // un.a, un.b
    public void setBackground(Drawable drawable) {
        c(drawable);
    }

    @Override // un.a, un.b
    public void setBackgroundColor(int i10) {
        ColorDrawable colorDrawable = new ColorDrawable(i10);
        Paint paint = this.f46849r;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBitmapPaint");
            paint = null;
        }
        paint.setColor(i10);
        c(colorDrawable);
    }

    @Override // un.a, un.b
    public void setBackgroundDrawable(Drawable drawable) {
        c(drawable);
    }

    @Override // un.a, un.b
    public void setBackgroundResource(int i10) {
        Drawable drawable = getMContainer().getContext().getResources().getDrawable(i10);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        c(drawable);
    }

    @Override // un.a, un.b
    public void afterDispatchDraw(Canvas canvas) {
    }
}
