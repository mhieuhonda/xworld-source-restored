package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;

/* JADX INFO: loaded from: classes7.dex */
public class q implements org.apache.http.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34956a;

    public q(String str) {
        this.f34956a = str;
    }

    @Override // org.apache.http.p
    public void process(org.apache.http.o oVar, f fVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        if (oVar.containsHeader("User-Agent")) {
            return;
        }
        ff.d params = oVar.getParams();
        String str = params != null ? (String) params.getParameter("http.useragent") : null;
        if (str == null) {
            str = this.f34956a;
        }
        if (str != null) {
            oVar.addHeader("User-Agent", str);
        }
    }

    public q() {
        this(null);
    }
}
