package ae;

import ae.d;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView;

/* JADX INFO: loaded from: classes7.dex */
public class j extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public GestureDetector f319b;

    public j(Context context, d dVar) {
        this.f318a = dVar;
        this.f319b = new GestureDetector(context, this);
    }

    public boolean a(MotionEvent motionEvent) {
        return this.f319b.onTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(@NonNull MotionEvent motionEvent) {
        try {
            float f10 = yd.f.formatFloat(this.f318a.getZoomScale(), 2);
            float[] zoomScales = this.f318a.getZoomScales().getZoomScales();
            int length = zoomScales.length;
            int i10 = 0;
            float f11 = -1.0f;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                float f12 = zoomScales[i10];
                if (f11 == -1.0f) {
                    f11 = f12;
                } else if (f10 < yd.f.formatFloat(f12, 2)) {
                    f11 = f12;
                    break;
                }
                i10++;
            }
            this.f318a.zoom(f11, true);
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(@NonNull MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(@NonNull MotionEvent motionEvent) {
        FunctionCallbackView functionCallbackView;
        View.OnLongClickListener onLongClickListener;
        super.onLongPress(motionEvent);
        ImageView imageView = this.f318a.getImageView();
        d.e eVarC = this.f318a.c();
        if (eVarC != null) {
            eVarC.onViewLongPress(imageView, motionEvent.getX(), motionEvent.getY());
        } else if ((imageView instanceof FunctionCallbackView) && (onLongClickListener = (functionCallbackView = (FunctionCallbackView) imageView).getOnLongClickListener()) != null && functionCallbackView.isLongClickable()) {
            onLongClickListener.onLongClick(imageView);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(@NonNull MotionEvent motionEvent) {
        FunctionCallbackView functionCallbackView;
        View.OnClickListener onClickListener;
        ImageView imageView = this.f318a.getImageView();
        d.f fVarD = this.f318a.d();
        if (fVarD != null) {
            fVarD.onViewTap(imageView, motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (!(imageView instanceof FunctionCallbackView) || (onClickListener = (functionCallbackView = (FunctionCallbackView) imageView).getOnClickListener()) == null || !functionCallbackView.isClickable()) {
            return false;
        }
        onClickListener.onClick(imageView);
        return true;
    }
}
