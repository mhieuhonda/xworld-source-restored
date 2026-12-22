package org.apache.http.impl.client;

import org.apache.http.HttpException;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class TunnelRefusedException extends HttpException {
    private static final long serialVersionUID = -8646722842745617323L;
    private final org.apache.http.q response;

    public TunnelRefusedException(String str, org.apache.http.q qVar) {
        super(str);
        this.response = qVar;
    }

    public org.apache.http.q getResponse() {
        return this.response;
    }
}
