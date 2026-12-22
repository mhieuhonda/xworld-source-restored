package zd;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import net.mikaelzero.mojito.view.sketch.core.request.CancelCause;
import net.mikaelzero.mojito.view.sketch.core.request.ErrorCause;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import net.mikaelzero.mojito.view.sketch.core.viewfun.FunctionCallbackView;
import xd.p;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f48178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f48179b;

    public g(FunctionCallbackView functionCallbackView) {
        this.f48178a = new e(functionCallbackView);
    }

    public void a() {
        e eVar = this.f48178a;
        if (eVar != null) {
            eVar.onAttachedToWindow();
        }
        b bVar = this.f48179b;
        if (bVar != null) {
            bVar.onAttachedToWindow();
        }
    }

    public boolean b() {
        e eVar = this.f48178a;
        boolean zOnDetachedFromWindow = eVar != null ? eVar.onDetachedFromWindow() : false;
        b bVar = this.f48179b;
        return bVar != null ? zOnDetachedFromWindow | bVar.onDetachedFromWindow() : zOnDetachedFromWindow;
    }

    public boolean c(CancelCause cancelCause) {
        e eVar = this.f48178a;
        boolean zOnDisplayCanceled = eVar != null ? eVar.onDisplayCanceled(cancelCause) : false;
        b bVar = this.f48179b;
        return bVar != null ? bVar.onDisplayCanceled(cancelCause) | zOnDisplayCanceled : zOnDisplayCanceled;
    }

    public boolean d(Drawable drawable, ImageFrom imageFrom, net.mikaelzero.mojito.view.sketch.core.decode.g gVar) {
        e eVar = this.f48178a;
        boolean zOnDisplayCompleted = eVar != null ? eVar.onDisplayCompleted(drawable, imageFrom, gVar) : false;
        b bVar = this.f48179b;
        return bVar != null ? bVar.onDisplayCompleted(drawable, imageFrom, gVar) | zOnDisplayCompleted : zOnDisplayCompleted;
    }

    public boolean e(ErrorCause errorCause) {
        e eVar = this.f48178a;
        boolean zOnDisplayError = eVar != null ? eVar.onDisplayError(errorCause) : false;
        b bVar = this.f48179b;
        return bVar != null ? bVar.onDisplayError(errorCause) | zOnDisplayError : zOnDisplayError;
    }

    public boolean f() {
        e eVar = this.f48178a;
        boolean zOnDisplayStarted = eVar != null ? eVar.onDisplayStarted() : false;
        b bVar = this.f48179b;
        return bVar != null ? zOnDisplayStarted | bVar.onDisplayStarted() : zOnDisplayStarted;
    }

    public void g(Canvas canvas) {
        b bVar = this.f48179b;
        if (bVar != null) {
            bVar.onDraw(canvas);
        }
        e eVar = this.f48178a;
        if (eVar != null) {
            eVar.onDraw(canvas);
        }
    }

    public boolean h(String str, Drawable drawable, Drawable drawable2) {
        e eVar = this.f48178a;
        boolean zOnDrawableChanged = eVar != null ? eVar.onDrawableChanged(str, drawable, drawable2) : false;
        b bVar = this.f48179b;
        return bVar != null ? bVar.onDrawableChanged(str, drawable, drawable2) | zOnDrawableChanged : zOnDrawableChanged;
    }

    public void i(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        int i14;
        int i15;
        int i16;
        int i17;
        e eVar = this.f48178a;
        if (eVar != null) {
            eVar.onLayout(z10, i10, i11, i12, i13);
            i17 = i13;
            i16 = i12;
            i15 = i11;
            i14 = i10;
            z11 = z10;
        } else {
            z11 = z10;
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        b bVar = this.f48179b;
        if (bVar != null) {
            bVar.onLayout(z11, i14, i15, i16, i17);
        }
    }

    public boolean j(p pVar) {
        e eVar = this.f48178a;
        boolean zOnReadyDisplay = eVar != null ? eVar.onReadyDisplay(pVar) : false;
        b bVar = this.f48179b;
        return bVar != null ? bVar.onReadyDisplay(pVar) | zOnReadyDisplay : zOnReadyDisplay;
    }

    public void k(int i10, int i11, int i12, int i13) {
        e eVar = this.f48178a;
        if (eVar != null) {
            eVar.onSizeChanged(i10, i11, i12, i13);
        }
        b bVar = this.f48179b;
        if (bVar != null) {
            bVar.onSizeChanged(i10, i11, i12, i13);
        }
    }

    public boolean l(MotionEvent motionEvent) {
        e eVar = this.f48178a;
        if (eVar != null && eVar.onTouchEvent(motionEvent)) {
            return true;
        }
        b bVar = this.f48179b;
        return bVar != null && bVar.onTouchEvent(motionEvent);
    }

    public boolean m(int i10, int i11) {
        e eVar = this.f48178a;
        boolean zOnUpdateDownloadProgress = eVar != null ? eVar.onUpdateDownloadProgress(i10, i11) : false;
        b bVar = this.f48179b;
        return bVar != null ? bVar.onUpdateDownloadProgress(i10, i11) | zOnUpdateDownloadProgress : zOnUpdateDownloadProgress;
    }
}
