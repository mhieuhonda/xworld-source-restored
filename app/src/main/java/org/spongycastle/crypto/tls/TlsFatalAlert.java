package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes7.dex */
public class TlsFatalAlert extends TlsException {
    protected short alertDescription;

    public TlsFatalAlert(short s10) {
        this(s10, null);
    }

    public short getAlertDescription() {
        return this.alertDescription;
    }

    public TlsFatalAlert(short s10, Throwable th2) {
        super(a.getText(s10), th2);
        this.alertDescription = s10;
    }
}
