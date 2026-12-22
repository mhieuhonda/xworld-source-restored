package org.bouncycastle.jce.exception;

import bh.a;
import java.security.cert.CertificateEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public class ExtCertificateEncodingException extends CertificateEncodingException implements a {
    private Throwable cause;

    public ExtCertificateEncodingException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable, bh.a
    public Throwable getCause() {
        return this.cause;
    }
}
