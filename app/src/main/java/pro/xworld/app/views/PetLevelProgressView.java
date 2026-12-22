package pro.xworld.app.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u0016\u0010/\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010'¨\u00062"}, d2 = {"Lpro/xworld/app/views/PetLevelProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "max", "", "setMax", "(I)V", "progress", "setProgress", "getProgress", "()I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "a", "()V", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "bgRect", "Landroid/graphics/Paint;", "b", "Landroid/graphics/Paint;", "bgPaint", "c", "pgPaint", "", "d", "F", "stepWidth", "e", "halfStepWidth", "f", "I", "g", "h", "progressAngle", "i", "diffAngle", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PetLevelProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public RectF bgRect;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Paint bgPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Paint pgPaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public float stepWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public float halfStepWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int max;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int progress;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public float progressAngle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public float diffAngle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PetLevelProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        float f10 = this.halfStepWidth;
        this.bgRect = new RectF(f10, f10, getMeasuredWidth() - this.halfStepWidth, getMeasuredWidth() - this.halfStepWidth);
    }

    public final int getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.bgRect;
        if (rectF != null) {
            canvas.drawArc(rectF, (-180.0f) - this.diffAngle, (r0 * 2) - 180.0f, false, this.bgPaint);
            canvas.drawArc(rectF, (-180.0f) - this.diffAngle, -this.progressAngle, false, this.pgPaint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        a();
    }

    public final void setMax(int max) {
        this.max = max;
        postInvalidate();
    }

    public final void setProgress(int progress) {
        this.progress = progress;
        float f10 = this.diffAngle;
        float f11 = 2;
        this.progressAngle = Math.min((progress / this.max) * (180.0f - (f10 * f11)), 180.0f - (f10 * f11));
        postInvalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PetLevelProgressView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetLevelProgressView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepWidth = 15.0f;
        this.halfStepWidth = 15.0f / 2;
        this.max = 6000;
        this.progress = 50;
        this.diffAngle = 15.0f;
        this.stepWidth = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.stepWidth);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(Color.parseColor("#21FFFFFF"));
        this.bgPaint = paint;
        Paint paint2 = new Paint(paint);
        paint2.setColor(Color.parseColor("#1EDCF0"));
        this.pgPaint = paint2;
    }

    public /* synthetic */ PetLevelProgressView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
