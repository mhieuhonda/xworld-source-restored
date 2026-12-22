package org.apache.http.impl.auth;

/* JADX INFO: loaded from: classes7.dex */
public class i implements me.c, me.d {
    @Override // me.d
    public me.b create(org.apache.http.protocol.f fVar) {
        return new NTLMScheme();
    }

    @Override // me.c
    public me.b newInstance(ff.d dVar) {
        return new NTLMScheme();
    }
}
