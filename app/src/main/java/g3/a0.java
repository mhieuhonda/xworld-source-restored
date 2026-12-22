package g3;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.j2;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends j2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PointF f24977e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.view.b f24978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f24979c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f24980d;

    public a0(androidx.camera.view.b bVar) {
        this.f24978b = bVar;
    }

    public void a(Size size, int i10) {
        Rect rect;
        androidx.camera.core.impl.utils.z.checkMainThread();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f24979c) != null) {
                    this.f24980d = this.f24978b.c(size, i10, rect);
                    return;
                }
                this.f24980d = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.j2
    public PointF convertPoint(float f10, float f11) {
        float[] fArr = {f10, f11};
        synchronized (this) {
            try {
                Matrix matrix = this.f24980d;
                if (matrix == null) {
                    return f24977e;
                }
                matrix.mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setSensorRect(Rect rect) {
        setSurfaceAspectRatio(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f24979c = rect;
        }
    }
}
