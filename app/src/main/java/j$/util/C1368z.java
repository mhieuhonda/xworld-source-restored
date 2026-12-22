package j$.util;

import j$.util.function.DoubleConsumer$CC;
import java.util.function.DoubleConsumer;

/* JADX INFO: renamed from: j$.util.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1368z implements DoubleConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f29643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f29644b;
    private long count;
    private double sum;
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d10) {
        this.count++;
        this.f29644b += d10;
        b(d10);
        this.min = Math.min(this.min, d10);
        this.max = Math.max(this.max, d10);
    }

    public final void a(C1368z c1368z) {
        this.count += c1368z.count;
        this.f29644b += c1368z.f29644b;
        b(c1368z.sum);
        b(c1368z.f29643a);
        this.min = Math.min(this.min, c1368z.min);
        this.max = Math.max(this.max, c1368z.max);
    }

    public final void b(double d10) {
        double d11 = d10 - this.f29643a;
        double d12 = this.sum;
        double d13 = d12 + d11;
        this.f29643a = (d13 - d12) - d11;
        this.sum = d13;
    }

    public final String toString() {
        double d10;
        String simpleName = C1368z.class.getSimpleName();
        Long lValueOf = Long.valueOf(this.count);
        double d11 = this.sum + this.f29643a;
        if (Double.isNaN(d11) && Double.isInfinite(this.f29644b)) {
            d11 = this.f29644b;
        }
        Double dValueOf = Double.valueOf(d11);
        Double dValueOf2 = Double.valueOf(this.min);
        if (this.count > 0) {
            double d12 = this.sum + this.f29643a;
            if (Double.isNaN(d12) && Double.isInfinite(this.f29644b)) {
                d12 = this.f29644b;
            }
            d10 = d12 / this.count;
        } else {
            d10 = androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
        }
        return String.format("%s{count=%d, sum=%f, min=%f, average=%f, max=%f}", simpleName, lValueOf, dValueOf, dValueOf2, Double.valueOf(d10), Double.valueOf(this.max));
    }
}
