package zd;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionPropertyView;

/* JADX INFO: loaded from: classes7.dex */
public class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ae.d f48170a;

    public b(@NonNull FunctionPropertyView functionPropertyView) {
        this.f48170a = new ae.d(functionPropertyView);
    }

    public void a(String str) {
        this.f48170a.recycle(str);
    }

    @NonNull
    public ImageView.ScaleType getScaleType() {
        return this.f48170a.getScaleType();
    }

    @NonNull
    public ae.d getZoomer() {
        return this.f48170a;
    }

    @Override // zd.f
    public void onAttachedToWindow() {
        this.f48170a.reset("onAttachedToWindow");
    }

    @Override // zd.f
    public boolean onDetachedFromWindow() {
        a("onDetachedFromWindow");
        return false;
    }

    @Override // zd.f
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        this.f48170a.onDraw(canvas);
    }

    @Override // zd.f
    public boolean onDrawableChanged(@NonNull String str, Drawable drawable, Drawable drawable2) {
        this.f48170a.reset("onDrawableChanged");
        return false;
    }

    @Override // zd.f
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f48170a.reset("onSizeChanged");
    }

    @Override // zd.f
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        return this.f48170a.onTouchEvent(motionEvent);
    }

    public void setScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f48170a.setScaleType(scaleType);
    }
}
