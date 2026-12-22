package rg;

import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p1;

/* JADX INFO: loaded from: classes7.dex */
public class d extends p1 {
    public d(n nVar) {
        super(nVar.getString());
    }

    @Override // org.bouncycastle.asn1.n
    public String toString() {
        return "VerisignCzagExtension: " + getString();
    }
}
