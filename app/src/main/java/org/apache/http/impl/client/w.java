package org.apache.http.impl.client;

import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public class w extends org.apache.http.impl.auth.d {
    public w(org.apache.commons.logging.a aVar) {
        super(aVar);
    }

    public boolean authenticate(HttpHost httpHost, org.apache.http.q qVar, ne.c cVar, me.g gVar, org.apache.http.protocol.f fVar) {
        return handleAuthChallenge(httpHost, qVar, cVar, gVar, fVar);
    }

    public w() {
    }
}
