package org.apache.http.impl.auth;

/* JADX INFO: loaded from: classes7.dex */
public class k implements me.c, me.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34554b;

    public k(boolean z10, boolean z11) {
        this.f34553a = z10;
        this.f34554b = z11;
    }

    @Override // me.d
    public me.b create(org.apache.http.protocol.f fVar) {
        return new j(this.f34553a, this.f34554b);
    }

    public boolean isStripPort() {
        return this.f34553a;
    }

    public boolean isUseCanonicalHostname() {
        return this.f34554b;
    }

    @Override // me.c
    public me.b newInstance(ff.d dVar) {
        return new j(this.f34553a, this.f34554b);
    }

    public k(boolean z10) {
        this.f34553a = z10;
        this.f34554b = true;
    }

    public k() {
        this(true, true);
    }
}
