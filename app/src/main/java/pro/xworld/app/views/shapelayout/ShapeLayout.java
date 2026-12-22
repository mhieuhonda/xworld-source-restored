package pro.xworld.app.views.shapelayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.core.view.q1;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$styleable;
import vn.b;
import vn.c;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010(J\u0017\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b,\u0010%J\u0015\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b,\u0010(J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0004¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020.2\u0006\u00102\u001a\u00020.H\u0004¢\u0006\u0004\b3\u00101J\u001f\u00106\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010>R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u0011\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010L\u001a\u0004\u0018\u00010\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010%R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lpro/xworld/app/views/shapelayout/ShapeLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lvn/a;", "createClipPath", "setClipPathCreator", "(Lvn/a;)V", "requiresShapeUpdate", "()V", "", "changed", "left", "top", TJAdUnitConstants.String.RIGHT, TJAdUnitConstants.String.BOTTOM, "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/ViewOutlineProvider;", "getOutlineProvider", "()Landroid/view/ViewOutlineProvider;", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "resid", "setBackgroundResource", "(I)V", "color", "setBackgroundColor", "drawable", "setDrawable", "redId", "", "dp", "dpToPx", "(F)F", "px", "pxToDp", "width", "height", "a", "(II)V", "c", "()Z", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "clipPaint", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "clipPath", "rectView", "Lvn/c;", "d", "Lvn/c;", "clipManager", "e", "Z", "f", "Landroid/graphics/drawable/Drawable;", "getClipDrawable", "()Landroid/graphics/drawable/Drawable;", "setClipDrawable", "clipDrawable", "Landroid/graphics/Bitmap;", "g", "Landroid/graphics/Bitmap;", "clipBitmap", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ShapeLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Paint clipPaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Path clipPath;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Path rectView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final c clipManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean requiresShapeUpdate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Drawable clipDrawable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Bitmap clipBitmap;

    public static final class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Path shadowConvexPath;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            if (ShapeLayout.this.isInEditMode() || (shadowConvexPath = ShapeLayout.this.clipManager.getShadowConvexPath()) == null) {
                return;
            }
            try {
                outline.setConvexPath(shadowConvexPath);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShapeLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void b(Context context, AttributeSet attrs) {
        int resourceId;
        this.clipPaint.setAntiAlias(true);
        setDrawingCacheEnabled(true);
        setWillNotDraw(false);
        this.clipPaint.setColor(-1);
        this.clipPaint.setStyle(Paint.Style.FILL);
        this.clipPaint.setStrokeWidth(1.0f);
        if (Build.VERSION.SDK_INT <= 27) {
            this.clipPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            setLayerType(1, this.clipPaint);
        } else {
            this.clipPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            setLayerType(1, null);
        }
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.ShapeLayout);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.ShapeLayout_shape_clip_drawable) && -1 != (resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ShapeLayout_shape_clip_drawable, -1))) {
                setDrawable(resourceId);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void a(int width, int height) {
        this.rectView.reset();
        this.rectView.addRect(0.0f, 0.0f, getWidth() * 1.0f, getHeight() * 1.0f, Path.Direction.CW);
        if (width > 0 && height > 0) {
            this.clipManager.setupClipLayout(width, height);
            this.clipPath.reset();
            this.clipPath.set(this.clipManager.createMask(width, height));
            if (c()) {
                Bitmap bitmap = this.clipBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.clipBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Bitmap bitmap2 = this.clipBitmap;
                Intrinsics.checkNotNull(bitmap2);
                Canvas canvas = new Canvas(bitmap2);
                Drawable drawable = this.clipDrawable;
                if (drawable != null) {
                    Intrinsics.checkNotNull(drawable);
                    drawable.setBounds(0, 0, width, height);
                    Drawable drawable2 = this.clipDrawable;
                    Intrinsics.checkNotNull(drawable2);
                    drawable2.draw(canvas);
                } else {
                    canvas.drawPath(this.clipPath, this.clipManager.getPaint());
                }
            }
            if (Build.VERSION.SDK_INT > 27) {
                this.rectView.op(this.clipPath, Path.Op.DIFFERENCE);
            }
            if (q1.getElevation(this) > 0.0f) {
                try {
                    setOutlineProvider(getOutlineProvider());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        postInvalidate();
    }

    public final boolean c() {
        return isInEditMode() || this.clipManager.requiresBitmap() || this.clipDrawable != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.requiresShapeUpdate) {
            a(canvas.getWidth(), canvas.getHeight());
            this.requiresShapeUpdate = false;
        }
        if (c()) {
            this.clipPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            Bitmap bitmap = this.clipBitmap;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.clipPaint);
            }
        } else if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.clipPath, this.clipPaint);
        } else {
            canvas.drawPath(this.rectView, this.clipPaint);
        }
        if (Build.VERSION.SDK_INT <= 27) {
            setLayerType(2, null);
        }
    }

    public final float dpToPx(float dp) {
        return dp * getContext().getResources().getDisplayMetrics().density;
    }

    public final Drawable getClipDrawable() {
        return this.clipDrawable;
    }

    @Override // android.view.View
    @NotNull
    public ViewOutlineProvider getOutlineProvider() {
        return new a();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            requiresShapeUpdate();
        }
    }

    public final float pxToDp(float px) {
        return px / getContext().getResources().getDisplayMetrics().density;
    }

    public void requiresShapeUpdate() {
        this.requiresShapeUpdate = true;
        postInvalidate();
    }

    @Override // android.view.View
    public void setBackground(@NotNull Drawable background) {
        Intrinsics.checkNotNullParameter(background, "background");
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    public final void setClipDrawable(Drawable drawable) {
        this.clipDrawable = drawable;
    }

    public final void setClipPathCreator(vn.a createClipPath) {
        c cVar = this.clipManager;
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type pro.xworld.app.views.shapelayout.ClipPathManager");
        ((b) cVar).setClipPathCreator(createClipPath);
        requiresShapeUpdate();
    }

    public final void setDrawable(Drawable drawable) {
        this.clipDrawable = drawable;
        requiresShapeUpdate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShapeLayout(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShapeLayout(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clipPaint = new Paint(1);
        this.clipPath = new Path();
        this.rectView = new Path();
        this.clipManager = new b();
        this.requiresShapeUpdate = true;
        b(context, attributeSet);
    }

    public final void setDrawable(int redId) {
        setDrawable(o1.a.getDrawable(getContext(), redId));
    }

    public /* synthetic */ ShapeLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
