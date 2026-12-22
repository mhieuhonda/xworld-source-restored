package org.bouncycastle.asn1.x500.style;

/* JADX INFO: loaded from: classes7.dex */
public class b extends c {
    public static final vf.e INSTANCE = new b();

    @Override // org.bouncycastle.asn1.x500.style.a, vf.e
    public boolean areEqual(vf.c cVar, vf.c cVar2) {
        if (cVar.size() != cVar2.size()) {
            return false;
        }
        vf.b[] rDNs = cVar.getRDNs();
        vf.b[] rDNs2 = cVar2.getRDNs();
        for (int i10 = 0; i10 != rDNs.length; i10++) {
            if (!rdnAreEqual(rDNs[i10], rDNs2[i10])) {
                return false;
            }
        }
        return true;
    }
}
