package org.apache.http.impl.conn.tsccm;

/* JADX INFO: loaded from: classes7.dex */
public class d extends org.apache.http.impl.conn.c {
    public d(h hVar, org.apache.http.impl.conn.b bVar) {
        super(hVar, bVar);
        markReusable();
    }

    @Override // org.apache.http.impl.conn.c, org.apache.http.impl.conn.a
    public void detach() {
        super.detach();
    }

    @Override // org.apache.http.impl.conn.a
    public org.apache.http.conn.b getManager() {
        return super.getManager();
    }

    @Override // org.apache.http.impl.conn.c
    public org.apache.http.impl.conn.b getPoolEntry() {
        return super.getPoolEntry();
    }
}
