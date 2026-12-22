package ae;

/* JADX INFO: loaded from: classes7.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f322c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f326g;

    public k(d dVar, g gVar, float f10, float f11, float f12, float f13) {
        this.f325f = dVar;
        this.f326g = gVar;
        this.f320a = f12;
        this.f321b = f13;
        this.f323d = f10;
        this.f324e = f11;
    }

    public final float a() {
        return this.f325f.getZoomInterpolator().getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f322c) * 1.0f) / this.f325f.getZoomDuration()));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f325f.isWorking()) {
            nd.e.w(d.NAME, "not working. zoom run");
            return;
        }
        float fA = a();
        float f10 = this.f323d;
        float fL = (f10 + ((this.f324e - f10) * fA)) / this.f326g.l();
        boolean z10 = fA < 1.0f;
        this.f326g.v(z10);
        this.f326g.onScale(fL, this.f320a, this.f321b);
        if (z10) {
            yd.f.postOnAnimation(this.f325f.getImageView(), this);
        } else if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "finished. zoom run");
        }
    }

    public void zoom() {
        this.f325f.getImageView().post(this);
    }
}
