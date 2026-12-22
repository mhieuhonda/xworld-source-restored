package org.apache.http.conn;

import java.io.IOException;
import java.net.InetSocketAddress;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public interface l {
    void connect(p pVar, HttpHost httpHost, InetSocketAddress inetSocketAddress, int i10, ve.f fVar, org.apache.http.protocol.f fVar2) throws IOException;

    void upgrade(p pVar, HttpHost httpHost, org.apache.http.protocol.f fVar) throws IOException;
}
