package vg;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    void check(Certificate certificate) throws CertPathValidatorException;

    void initialize(d dVar) throws CertPathValidatorException;

    void setParameter(String str, Object obj);
}
