package g3;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f25053b;

    public m0(int i10, PointF pointF) {
        this.f25052a = i10;
        this.f25053b = pointF;
    }

    public final int getFocusState() {
        return this.f25052a;
    }

    public final PointF getTapPoint() {
        return this.f25053b;
    }
}
