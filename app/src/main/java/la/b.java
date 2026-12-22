package la;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f32894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32896c;

    public b(long j10, long j11) {
        this.f32894a = j10;
        this.f32895b = j11;
        if (j10 <= 0) {
            throw new IllegalArgumentException(("initialDurationMillis, " + j10 + ", must be positive").toString());
        }
        if (j11 > 0) {
            this.f32896c = true;
            return;
        }
        throw new IllegalArgumentException(("maxDurationMillis, " + j11 + ", must be positive").toString());
    }

    @Override // la.a
    public long backoffDurationMillisAt(int i10) {
        return (long) Math.min(this.f32895b, this.f32894a * Math.pow(2.0d, i10));
    }

    public final long getInitialDurationMillis() {
        return this.f32894a;
    }

    public final long getMaxDurationMillis() {
        return this.f32895b;
    }

    @Override // la.a
    public boolean getShouldBackoff() {
        return this.f32896c;
    }

    @Override // la.a
    public void setShouldBackoff(boolean z10) {
        this.f32896c = z10;
    }
}
