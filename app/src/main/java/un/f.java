package un;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f46857a;

    public f(@NotNull View view, @NotNull Context context, AttributeSet attributeSet, @NotNull int[] attrs, @NotNull int[] attrIndexs) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(attrIndexs, "attrIndexs");
        a(view, context, attributeSet, attrs, attrIndexs);
    }

    public final void a(View view, Context context, AttributeSet attributeSet, int[] iArr, int[] iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[2], 0);
        float dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[3], 0);
        float dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[4], 0);
        float dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(iArr2[5], 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f46857a = (dimensionPixelOffset > 0.0f || dimensionPixelOffset2 > 0.0f || dimensionPixelOffset3 > 0.0f || dimensionPixelOffset4 > 0.0f) ? new e(view, context, attributeSet, iArr, iArr2) : new d(view, context, attributeSet, iArr, iArr2);
    }

    public final void afterDispatchDraw(Canvas canvas) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.afterDispatchDraw(canvas);
    }

    public final void beforeDispatchDraw(Canvas canvas) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.beforeDispatchDraw(canvas);
    }

    public final boolean onDraw(Canvas canvas) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        return bVar.onDraw(canvas);
    }

    @Override // un.c, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.onLayout(i10, i11, i12, i13);
    }

    @Override // un.c
    public void setBackground(Drawable drawable) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.setBackground(drawable);
    }

    @Override // un.c
    public void setBackgroundColor(int i10) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.setBackgroundColor(i10);
    }

    @Override // un.c
    public void setBackgroundDrawable(Drawable drawable) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.setBackgroundDrawable(drawable);
    }

    @Override // un.c
    public void setBackgroundResource(int i10) {
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.setBackgroundResource(i10);
    }

    public final void setNativeDrawable(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        b bVar = this.f46857a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundCirclePolicy");
            bVar = null;
        }
        bVar.setNativeDrawable(drawable);
    }
}
