package androidx.camera.core.impl.utils;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2969b;

    public m(long j10, long j11) {
        this.f2968a = j10;
        this.f2969b = j11;
    }

    public long a() {
        return this.f2969b;
    }

    public long b() {
        return this.f2968a;
    }

    public double c() {
        return this.f2968a / this.f2969b;
    }

    public String toString() {
        return this.f2968a + "/" + this.f2969b;
    }

    public m(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}
