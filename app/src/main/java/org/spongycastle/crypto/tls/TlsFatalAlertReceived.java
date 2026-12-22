package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes7.dex */
public class TlsFatalAlertReceived extends TlsException {
    protected short alertDescription;

    public TlsFatalAlertReceived(short s10) {
        super(a.getText(s10), null);
        this.alertDescription = s10;
    }

    public short getAlertDescription() {
        return this.alertDescription;
    }
}
