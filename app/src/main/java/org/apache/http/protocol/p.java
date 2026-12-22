package org.apache.http.protocol;

import com.google.api.client.http.HttpMethods;
import java.io.IOException;
import java.net.InetAddress;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class p implements org.apache.http.p {
    @Override // org.apache.http.p
    public void process(org.apache.http.o oVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        g gVarAdapt = g.adapt(fVar);
        ProtocolVersion protocolVersion = oVar.getRequestLine().getProtocolVersion();
        if ((oVar.getRequestLine().getMethod().equalsIgnoreCase(HttpMethods.CONNECT) && protocolVersion.lessEquals(HttpVersion.HTTP_1_0)) || oVar.containsHeader("Host")) {
            return;
        }
        HttpHost targetHost = gVarAdapt.getTargetHost();
        if (targetHost == null) {
            org.apache.http.i connection = gVarAdapt.getConnection();
            if (connection instanceof org.apache.http.m) {
                org.apache.http.m mVar = (org.apache.http.m) connection;
                InetAddress remoteAddress = mVar.getRemoteAddress();
                int remotePort = mVar.getRemotePort();
                if (remoteAddress != null) {
                    targetHost = new HttpHost(remoteAddress.getHostName(), remotePort);
                }
            }
            if (targetHost == null) {
                if (!protocolVersion.lessEquals(HttpVersion.HTTP_1_0)) {
                    throw new ProtocolException("Target host missing");
                }
                return;
            }
        }
        oVar.addHeader("Host", targetHost.toHostString());
    }
}
