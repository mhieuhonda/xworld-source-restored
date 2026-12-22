package u2;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final int PREFER_CAPTURE_RATE_OVER_HIGHER_RESOLUTION = 0;
    public static final int PREFER_HIGHER_RESOLUTION_OVER_CAPTURE_RATE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u2.a f46644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f46645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f46646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46647d;

    public c(u2.a aVar, d dVar, b bVar, int i10) {
        this.f46644a = aVar;
        this.f46645b = dVar;
        this.f46646c = bVar;
        this.f46647d = i10;
    }

    public int getAllowedResolutionMode() {
        return this.f46647d;
    }

    public u2.a getAspectRatioStrategy() {
        return this.f46644a;
    }

    public b getResolutionFilter() {
        return this.f46646c;
    }

    public d getResolutionStrategy() {
        return this.f46645b;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u2.a f46648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f46649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f46650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f46651d;

        public a() {
            this.f46648a = u2.a.RATIO_4_3_FALLBACK_AUTO_STRATEGY;
            this.f46649b = null;
            this.f46650c = null;
            this.f46651d = 0;
        }

        public static a fromResolutionSelector(c cVar) {
            return new a(cVar);
        }

        public c build() {
            return new c(this.f46648a, this.f46649b, this.f46650c, this.f46651d);
        }

        public a setAllowedResolutionMode(int i10) {
            this.f46651d = i10;
            return this;
        }

        public a setAspectRatioStrategy(u2.a aVar) {
            this.f46648a = aVar;
            return this;
        }

        public a setResolutionFilter(b bVar) {
            this.f46650c = bVar;
            return this;
        }

        public a setResolutionStrategy(d dVar) {
            this.f46649b = dVar;
            return this;
        }

        public a(c cVar) {
            this.f46648a = u2.a.RATIO_4_3_FALLBACK_AUTO_STRATEGY;
            this.f46649b = null;
            this.f46650c = null;
            this.f46651d = 0;
            this.f46648a = cVar.getAspectRatioStrategy();
            this.f46649b = cVar.getResolutionStrategy();
            this.f46650c = cVar.getResolutionFilter();
            this.f46651d = cVar.getAllowedResolutionMode();
        }
    }
}
