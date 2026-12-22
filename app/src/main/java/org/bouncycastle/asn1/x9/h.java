package org.bouncycastle.asn1.x9;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.math.ec.e f35158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f35159b;

    public org.bouncycastle.math.ec.e createCurve() {
        return createParameters().getCurve();
    }

    public abstract g createParameters();

    public synchronized org.bouncycastle.math.ec.e getCurve() {
        try {
            if (this.f35158a == null) {
                this.f35158a = createCurve();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f35158a;
    }

    public synchronized g getParameters() {
        try {
            if (this.f35159b == null) {
                this.f35159b = createParameters();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f35159b;
    }
}
