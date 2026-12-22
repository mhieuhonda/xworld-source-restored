package pro.xworld.app.views.roundlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$styleable;
import un.c;
import un.f;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010!J\u0019\u0010$\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010\u001eJ)\u0010(\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lpro/xworld/app/views/roundlayout/RoundCircleFrameLayout;", "Landroid/widget/FrameLayout;", "Lun/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "changed", "left", "top", TJAdUnitConstants.String.RIGHT, TJAdUnitConstants.String.BOTTOM, "", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDraw", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "(I)V", "resid", "setBackgroundResource", "setBackgroundDrawable", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "attributeSet", "a", "(Landroid/view/View;Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lun/f;", "Lun/f;", "roundCircleViewImpl", "b", "Landroid/graphics/drawable/Drawable;", "nativeBgDrawable", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RoundCircleFrameLayout extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public f roundCircleViewImpl;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Drawable nativeBgDrawable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCircleFrameLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(View view, Context context, AttributeSet attributeSet) {
        int[] RoundCircleFrameLayout = R$styleable.RoundCircleFrameLayout;
        Intrinsics.checkNotNullExpressionValue(RoundCircleFrameLayout, "RoundCircleFrameLayout");
        f fVar = new f(view, context, attributeSet, RoundCircleFrameLayout, new int[]{R$styleable.RoundCircleFrameLayout_is_circle, R$styleable.RoundCircleFrameLayout_round_radius, R$styleable.RoundCircleFrameLayout_topLeft, R$styleable.RoundCircleFrameLayout_topRight, R$styleable.RoundCircleFrameLayout_bottomLeft, R$styleable.RoundCircleFrameLayout_bottomRight, R$styleable.RoundCircleFrameLayout_round_circle_background_color, R$styleable.RoundCircleFrameLayout_round_circle_background_drawable, R$styleable.RoundCircleFrameLayout_is_bg_center_crop, R$styleable.RoundCircleFrameLayout_round_circle_shadowSize, R$styleable.RoundCircleFrameLayout_round_circle_shadowColor, R$styleable.RoundCircleFrameLayout_round_circle_shadowOffsetX, R$styleable.RoundCircleFrameLayout_round_circle_shadowOffsetY});
        this.roundCircleViewImpl = fVar;
        Drawable drawable = this.nativeBgDrawable;
        if (drawable != null) {
            fVar.setNativeDrawable(drawable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        f fVar = this.roundCircleViewImpl;
        f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        fVar.beforeDispatchDraw(canvas);
        super.dispatchDraw(canvas);
        f fVar3 = this.roundCircleViewImpl;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
        } else {
            fVar2 = fVar3;
        }
        fVar2.afterDispatchDraw(canvas);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        f fVar = this.roundCircleViewImpl;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        if (fVar.onDraw(canvas)) {
            super.onDraw(canvas);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View, un.c
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        f fVar = this.roundCircleViewImpl;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        fVar.onLayout(changed, left, top, right, bottom);
    }

    @Override // android.view.View, un.c
    public void setBackground(Drawable background) {
        f fVar = this.roundCircleViewImpl;
        if (fVar == null) {
            this.nativeBgDrawable = background;
            return;
        }
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        fVar.setBackground(background);
    }

    @Override // android.view.View, un.c
    public void setBackgroundColor(int color) {
        f fVar = this.roundCircleViewImpl;
        if (fVar == null) {
            this.nativeBgDrawable = new ColorDrawable(color);
            return;
        }
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        fVar.setBackgroundColor(color);
    }

    @Override // android.view.View, un.c
    public void setBackgroundDrawable(Drawable background) {
        f fVar = this.roundCircleViewImpl;
        if (fVar == null) {
            this.nativeBgDrawable = background;
            return;
        }
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        fVar.setBackground(background);
    }

    @Override // android.view.View, un.c
    public void setBackgroundResource(int resid) {
        f fVar = this.roundCircleViewImpl;
        if (fVar == null) {
            this.nativeBgDrawable = getContext().getResources().getDrawable(resid);
            return;
        }
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCircleViewImpl");
            fVar = null;
        }
        fVar.setBackground(getBackground());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCircleFrameLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        a(this, context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCircleFrameLayout(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        a(this, context, attributeSet);
    }
}
