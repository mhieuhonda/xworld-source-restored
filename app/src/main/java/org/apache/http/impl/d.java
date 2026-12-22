package org.apache.http.impl;

import org.apache.http.message.l;
import org.apache.http.o;
import org.apache.http.q;
import org.apache.http.x;

/* JADX INFO: loaded from: classes7.dex */
public class d implements org.apache.http.a {
    public static final d INSTANCE = new d();

    public final boolean a(o oVar, q qVar) {
        int statusCode;
        return ((oVar != null && oVar.getRequestLine().getMethod().equalsIgnoreCase("HEAD")) || (statusCode = qVar.getStatusLine().getStatusCode()) < 200 || statusCode == 204 || statusCode == 304 || statusCode == 205) ? false : true;
    }

    public x createTokenIterator(org.apache.http.g gVar) {
        return new l(gVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0092, code lost:
    
        if (java.lang.Long.parseLong(r11[0].getValue()) < 0) goto L33;
     */
    @Override // org.apache.http.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean keepAlive(org.apache.http.q r10, org.apache.http.protocol.f r11) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.d.keepAlive(org.apache.http.q, org.apache.http.protocol.f):boolean");
    }
}
