package org.apache.http.impl.client;

import java.net.URI;
import org.apache.http.ProtocolException;

/* JADX INFO: loaded from: classes7.dex */
public class r implements ne.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ne.j f34593a;

    public r(ne.j jVar) {
        this.f34593a = jVar;
    }

    public ne.j getHandler() {
        return this.f34593a;
    }

    @Override // ne.k
    public qe.q getRedirect(org.apache.http.o oVar, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws ProtocolException {
        URI locationURI = this.f34593a.getLocationURI(qVar, fVar);
        return oVar.getRequestLine().getMethod().equalsIgnoreCase("HEAD") ? new qe.i(locationURI) : new qe.h(locationURI);
    }

    @Override // ne.k
    public boolean isRedirected(org.apache.http.o oVar, org.apache.http.q qVar, org.apache.http.protocol.f fVar) throws ProtocolException {
        return this.f34593a.isRedirectRequested(qVar, fVar);
    }
}
