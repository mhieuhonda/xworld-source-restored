package org.apache.http.impl.client;

/* JADX INFO: loaded from: classes7.dex */
public class k extends org.apache.http.impl.d {
    public static final k INSTANCE = new k();

    @Override // org.apache.http.impl.d, org.apache.http.a
    public boolean keepAlive(org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        org.apache.http.o oVar = (org.apache.http.o) fVar.getAttribute(org.apache.http.protocol.g.HTTP_REQUEST);
        if (oVar != null) {
            org.apache.http.d[] headers = oVar.getHeaders("Connection");
            if (headers.length != 0) {
                org.apache.http.message.l lVar = new org.apache.http.message.l(new org.apache.http.message.d(headers, null));
                while (lVar.hasNext()) {
                    if (org.apache.http.protocol.e.CONN_CLOSE.equalsIgnoreCase(lVar.nextToken())) {
                        return false;
                    }
                }
            }
        }
        return super.keepAlive(qVar, fVar);
    }
}
