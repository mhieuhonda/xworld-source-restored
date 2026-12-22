package org.apache.http.impl.auth;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public class b implements me.c, me.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Charset f34544a;

    public b(Charset charset) {
        this.f34544a = charset;
    }

    @Override // me.d
    public me.b create(org.apache.http.protocol.f fVar) {
        return new BasicScheme(this.f34544a);
    }

    @Override // me.c
    public me.b newInstance(ff.d dVar) {
        return new BasicScheme();
    }

    public b() {
        this(null);
    }
}
