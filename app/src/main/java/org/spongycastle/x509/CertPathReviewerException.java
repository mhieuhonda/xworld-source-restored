package org.spongycastle.x509;

import java.security.cert.CertPath;
import org.spongycastle.i18n.LocalizedException;

/* JADX INFO: loaded from: classes7.dex */
public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath;
    private int index;

    public CertPathReviewerException(org.spongycastle.i18n.a aVar, Throwable th2) {
        super(aVar, th2);
        this.index = -1;
        this.certPath = null;
    }

    public CertPath getCertPath() {
        return this.certPath;
    }

    public int getIndex() {
        return this.index;
    }

    public CertPathReviewerException(org.spongycastle.i18n.a aVar) {
        super(aVar);
        this.index = -1;
        this.certPath = null;
    }

    public CertPathReviewerException(org.spongycastle.i18n.a aVar, Throwable th2, CertPath certPath, int i10) {
        super(aVar, th2);
        this.index = -1;
        this.certPath = null;
        if (certPath != null && i10 != -1) {
            if (i10 >= -1 && i10 < certPath.getCertificates().size()) {
                this.certPath = certPath;
                this.index = i10;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    public CertPathReviewerException(org.spongycastle.i18n.a aVar, CertPath certPath, int i10) {
        super(aVar);
        this.index = -1;
        this.certPath = null;
        if (certPath != null && i10 != -1) {
            if (i10 >= -1 && i10 < certPath.getCertificates().size()) {
                this.certPath = certPath;
                this.index = i10;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }
}
