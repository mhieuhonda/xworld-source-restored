package org.apache.http.impl.client;

/* JADX INFO: loaded from: classes7.dex */
public class l implements org.apache.http.conn.e {
    public static final l INSTANCE = new l();

    @Override // org.apache.http.conn.e
    public long getKeepAliveDuration(org.apache.http.q qVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(qVar, "HTTP response");
        org.apache.http.message.c cVar = new org.apache.http.message.c(qVar.headerIterator("Keep-Alive"));
        while (cVar.hasNext()) {
            org.apache.http.e eVarNextElement = cVar.nextElement();
            String name = eVarNextElement.getName();
            String value = eVarNextElement.getValue();
            if (value != null && name.equalsIgnoreCase("timeout")) {
                try {
                    return Long.parseLong(value) * 1000;
                } catch (NumberFormatException unused) {
                    continue;
                }
            }
        }
        return -1L;
    }
}
