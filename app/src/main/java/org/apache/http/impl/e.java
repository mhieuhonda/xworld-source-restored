package org.apache.http.impl;

import java.util.Locale;
import org.apache.http.ProtocolVersion;
import org.apache.http.message.BasicStatusLine;
import org.apache.http.q;
import org.apache.http.r;
import org.apache.http.u;
import org.apache.http.w;

/* JADX INFO: loaded from: classes7.dex */
public class e implements r {
    public static final e INSTANCE = new e();
    protected final u reasonCatalog;

    public e(u uVar) {
        this.reasonCatalog = (u) jf.a.notNull(uVar, "Reason phrase catalog");
    }

    public Locale determineLocale(org.apache.http.protocol.f fVar) {
        return Locale.getDefault();
    }

    @Override // org.apache.http.r
    public q newHttpResponse(ProtocolVersion protocolVersion, int i10, org.apache.http.protocol.f fVar) {
        jf.a.notNull(protocolVersion, "HTTP version");
        Locale localeDetermineLocale = determineLocale(fVar);
        return new org.apache.http.message.h(new BasicStatusLine(protocolVersion, i10, this.reasonCatalog.getReason(i10, localeDetermineLocale)), this.reasonCatalog, localeDetermineLocale);
    }

    public e() {
        this(f.INSTANCE);
    }

    @Override // org.apache.http.r
    public q newHttpResponse(w wVar, org.apache.http.protocol.f fVar) {
        jf.a.notNull(wVar, "Status line");
        return new org.apache.http.message.h(wVar, this.reasonCatalog, determineLocale(fVar));
    }
}
