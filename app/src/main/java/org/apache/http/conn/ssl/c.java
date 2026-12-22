package org.apache.http.conn.ssl;

import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {
    public static final c INSTANCE = new c();

    public final String toString() {
        return "BROWSER_COMPATIBLE";
    }

    @Override // org.apache.http.conn.ssl.a, org.apache.http.conn.ssl.m
    public final void verify(String str, String[] strArr, String[] strArr2) throws SSLException {
        verify(str, strArr, strArr2, false);
    }
}
