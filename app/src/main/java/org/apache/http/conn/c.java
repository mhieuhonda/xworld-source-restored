package org.apache.http.conn;

import java.io.IOException;
import java.net.InetAddress;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    q createConnection();

    void openConnection(q qVar, HttpHost httpHost, InetAddress inetAddress, org.apache.http.protocol.f fVar, ff.d dVar) throws IOException;

    void updateSecureConnection(q qVar, HttpHost httpHost, org.apache.http.protocol.f fVar, ff.d dVar) throws IOException;
}
