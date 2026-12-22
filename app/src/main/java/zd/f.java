package zd;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.CancelCause;
import net.mikaelzero.mojito.view.sketch.core.request.ErrorCause;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import xd.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public boolean onDetachedFromWindow() {
        return false;
    }

    public boolean onDisplayCanceled(@NonNull CancelCause cancelCause) {
        return false;
    }

    public boolean onDisplayCompleted(@NonNull Drawable drawable, @NonNull ImageFrom imageFrom, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar) {
        return false;
    }

    public boolean onDisplayError(@NonNull ErrorCause errorCause) {
        return false;
    }

    public boolean onDisplayStarted() {
        return false;
    }

    public boolean onDrawableChanged(@NonNull String str, Drawable drawable, Drawable drawable2) {
        return false;
    }

    public boolean onReadyDisplay(p pVar) {
        return false;
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        return false;
    }

    public boolean onUpdateDownloadProgress(int i10, int i11) {
        return false;
    }

    public void onAttachedToWindow() {
    }

    public void onDraw(@NonNull Canvas canvas) {
    }

    public void onSizeChanged(int i10, int i11, int i12, int i13) {
    }

    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
