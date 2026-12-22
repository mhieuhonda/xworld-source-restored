package org.spongycastle.jce.exception;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import ql.a;

/* JADX INFO: loaded from: classes7.dex */
public class ExtCertPathValidatorException extends CertPathValidatorException implements a {
    private Throwable cause;

    public ExtCertPathValidatorException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable, ql.a
    public Throwable getCause() {
        return this.cause;
    }

    public ExtCertPathValidatorException(String str, Throwable th2, CertPath certPath, int i10) {
        super(str, th2, certPath, i10);
        this.cause = th2;
    }
}
