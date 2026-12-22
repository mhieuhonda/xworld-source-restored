package q5;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f43418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f43419b;

    public d(float[] fArr) {
        this.f43418a = fArr;
        this.f43419b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f43418a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f43419b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float[] fArr2 = this.f43418a;
        float f13 = fArr2[iMin];
        return f13 + (f12 * (fArr2[iMin + 1] - f13));
    }
}
