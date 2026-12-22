package org.apache.http.impl.execchain;

import org.apache.http.HttpException;
import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public class TunnelRefusedException extends HttpException {
    private static final long serialVersionUID = -8646722842745617323L;
    private final q response;

    public TunnelRefusedException(String str, q qVar) {
        super(str);
        this.response = qVar;
    }

    public q getResponse() {
        return this.response;
    }
}
