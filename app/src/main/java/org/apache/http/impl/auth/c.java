package org.apache.http.impl.auth;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public class c implements me.c, me.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f34545a;

    public c(Charset charset) {
        this.f34545a = charset;
    }

    @Override // me.d
    public me.b create(org.apache.http.protocol.f fVar) {
        return new DigestScheme(this.f34545a);
    }

    @Override // me.c
    public me.b newInstance(ff.d dVar) {
        return new DigestScheme();
    }

    public c() {
        this(null);
    }
}
