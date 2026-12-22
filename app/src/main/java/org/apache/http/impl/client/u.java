package org.apache.http.impl.client;

import java.security.Principal;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes7.dex */
public class u implements ne.o {
    public static final u INSTANCE = new u();

    public static Principal a(me.g gVar) {
        me.i credentials;
        me.b authScheme = gVar.getAuthScheme();
        if (authScheme == null || !authScheme.isComplete() || !authScheme.isConnectionBased() || (credentials = gVar.getCredentials()) == null) {
            return null;
        }
        return credentials.getUserPrincipal();
    }

    @Override // ne.o
    public Object getUserToken(org.apache.http.protocol.f fVar) {
        Principal principalA;
        SSLSession sSLSession;
        se.a aVarAdapt = se.a.adapt(fVar);
        me.g targetAuthState = aVarAdapt.getTargetAuthState();
        if (targetAuthState != null) {
            principalA = a(targetAuthState);
            if (principalA == null) {
                principalA = a(aVarAdapt.getProxyAuthState());
            }
        } else {
            principalA = null;
        }
        if (principalA == null) {
            org.apache.http.i connection = aVarAdapt.getConnection();
            if (connection.isOpen() && (connection instanceof org.apache.http.conn.p) && (sSLSession = ((org.apache.http.conn.p) connection).getSSLSession()) != null) {
                return sSLSession.getLocalPrincipal();
            }
        }
        return principalA;
    }
}
