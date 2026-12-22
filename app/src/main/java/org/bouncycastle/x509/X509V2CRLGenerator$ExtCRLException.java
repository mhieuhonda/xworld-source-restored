package org.bouncycastle.x509;

import java.security.cert.CRLException;

/* JADX INFO: loaded from: classes7.dex */
class X509V2CRLGenerator$ExtCRLException extends CRLException {
    Throwable cause;

    public X509V2CRLGenerator$ExtCRLException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
