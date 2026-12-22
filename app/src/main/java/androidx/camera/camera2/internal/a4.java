package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public class a4 implements androidx.camera.core.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1734a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.d0 f1735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1736c;

    public a4(androidx.camera.camera2.internal.compat.d0 d0Var, int i10) {
        this.f1735b = d0Var;
        this.f1736c = i10;
    }

    public void a(int i10) {
        synchronized (this.f1734a) {
            this.f1736c = i10;
        }
    }

    @Override // androidx.camera.core.q0
    public int getExposureCompensationIndex() {
        int i10;
        synchronized (this.f1734a) {
            i10 = this.f1736c;
        }
        return i10;
    }

    @Override // androidx.camera.core.q0
    public Range<Integer> getExposureCompensationRange() {
        return (Range) this.f1735b.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    @Override // androidx.camera.core.q0
    public Rational getExposureCompensationStep() {
        return !isExposureCompensationSupported() ? Rational.ZERO : (Rational) this.f1735b.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
    }

    @Override // androidx.camera.core.q0
    public boolean isExposureCompensationSupported() {
        Range range = (Range) this.f1735b.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        return (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) ? false : true;
    }
}
