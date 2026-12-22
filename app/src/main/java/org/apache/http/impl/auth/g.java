package org.apache.http.impl.auth;

/* JADX INFO: loaded from: classes7.dex */
public class g implements me.c, me.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34552b;

    public g(boolean z10, boolean z11) {
        this.f34551a = z10;
        this.f34552b = z11;
    }

    @Override // me.d
    public me.b create(org.apache.http.protocol.f fVar) {
        return new f(this.f34551a, this.f34552b);
    }

    public boolean isStripPort() {
        return this.f34551a;
    }

    public boolean isUseCanonicalHostname() {
        return this.f34552b;
    }

    @Override // me.c
    public me.b newInstance(ff.d dVar) {
        return new f(this.f34551a, this.f34552b);
    }

    public g(boolean z10) {
        this.f34551a = z10;
        this.f34552b = true;
    }

    public g() {
        this(true, true);
    }
}
