package org.apache.http.impl.conn;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes7.dex */
public class d0 implements org.apache.http.conn.h {
    public static final d0 INSTANCE = new d0();

    @Override // org.apache.http.conn.h
    public InetAddress[] resolve(String str) throws UnknownHostException {
        return InetAddress.getAllByName(str);
    }
}
