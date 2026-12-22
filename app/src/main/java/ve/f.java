package ve;

/* JADX INFO: loaded from: classes7.dex */
public class f implements Cloneable {
    public static final f DEFAULT = new a().build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f47122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f47125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47128h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47130b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f47132d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f47134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f47135g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f47136h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47131c = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f47133e = true;

        public f build() {
            return new f(this.f47129a, this.f47130b, this.f47131c, this.f47132d, this.f47133e, this.f47134f, this.f47135g, this.f47136h);
        }

        public a setBacklogSize(int i10) {
            this.f47136h = i10;
            return this;
        }

        public a setRcvBufSize(int i10) {
            this.f47135g = i10;
            return this;
        }

        public a setSndBufSize(int i10) {
            this.f47134f = i10;
            return this;
        }

        public a setSoKeepAlive(boolean z10) {
            this.f47132d = z10;
            return this;
        }

        public a setSoLinger(int i10) {
            this.f47131c = i10;
            return this;
        }

        public a setSoReuseAddress(boolean z10) {
            this.f47130b = z10;
            return this;
        }

        public a setSoTimeout(int i10) {
            this.f47129a = i10;
            return this;
        }

        public a setTcpNoDelay(boolean z10) {
            this.f47133e = z10;
            return this;
        }
    }

    public f(int i10, boolean z10, int i11, boolean z11, boolean z12, int i12, int i13, int i14) {
        this.f47121a = i10;
        this.f47122b = z10;
        this.f47123c = i11;
        this.f47124d = z11;
        this.f47125e = z12;
        this.f47126f = i12;
        this.f47127g = i13;
        this.f47128h = i14;
    }

    public static a copy(f fVar) {
        jf.a.notNull(fVar, "Socket config");
        return new a().setSoTimeout(fVar.getSoTimeout()).setSoReuseAddress(fVar.isSoReuseAddress()).setSoLinger(fVar.getSoLinger()).setSoKeepAlive(fVar.isSoKeepAlive()).setTcpNoDelay(fVar.isTcpNoDelay()).setSndBufSize(fVar.getSndBufSize()).setRcvBufSize(fVar.getRcvBufSize()).setBacklogSize(fVar.getBacklogSize());
    }

    public static a custom() {
        return new a();
    }

    public int getBacklogSize() {
        return this.f47128h;
    }

    public int getRcvBufSize() {
        return this.f47127g;
    }

    public int getSndBufSize() {
        return this.f47126f;
    }

    public int getSoLinger() {
        return this.f47123c;
    }

    public int getSoTimeout() {
        return this.f47121a;
    }

    public boolean isSoKeepAlive() {
        return this.f47124d;
    }

    public boolean isSoReuseAddress() {
        return this.f47122b;
    }

    public boolean isTcpNoDelay() {
        return this.f47125e;
    }

    public String toString() {
        return "[soTimeout=" + this.f47121a + ", soReuseAddress=" + this.f47122b + ", soLinger=" + this.f47123c + ", soKeepAlive=" + this.f47124d + ", tcpNoDelay=" + this.f47125e + ", sndBufSize=" + this.f47126f + ", rcvBufSize=" + this.f47127g + ", backlogSize=" + this.f47128h + "]";
    }

    public f clone() throws CloneNotSupportedException {
        return (f) super.clone();
    }
}
