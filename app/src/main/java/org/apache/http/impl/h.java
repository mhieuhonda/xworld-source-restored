package org.apache.http.impl;

import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public class h implements org.apache.http.a {
    public static final h INSTANCE = new h();

    @Override // org.apache.http.a
    public boolean keepAlive(q qVar, org.apache.http.protocol.f fVar) {
        return false;
    }
}
