package hm;

import org.spongycastle.asn1.n;
import org.spongycastle.crypto.digests.h;
import org.spongycastle.crypto.digests.k;
import org.spongycastle.crypto.digests.m;
import org.spongycastle.crypto.l;
import org.spongycastle.crypto.u;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static l a(n nVar) {
        if (nVar.equals(rk.b.id_sha256)) {
            return new h();
        }
        if (nVar.equals(rk.b.id_sha512)) {
            return new k();
        }
        if (nVar.equals(rk.b.id_shake128)) {
            return new m(128);
        }
        if (nVar.equals(rk.b.id_shake256)) {
            return new m(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + nVar);
    }

    public static byte[] getDigestResult(l lVar) {
        int digestSize = getDigestSize(lVar);
        byte[] bArr = new byte[digestSize];
        if (lVar instanceof u) {
            ((u) lVar).doFinal(bArr, 0, digestSize);
            return bArr;
        }
        lVar.doFinal(bArr, 0);
        return bArr;
    }

    public static int getDigestSize(l lVar) {
        return lVar instanceof u ? lVar.getDigestSize() * 2 : lVar.getDigestSize();
    }

    public static String getXMSSDigestName(n nVar) {
        if (nVar.equals(rk.b.id_sha256)) {
            return "SHA256";
        }
        if (nVar.equals(rk.b.id_sha512)) {
            return "SHA512";
        }
        if (nVar.equals(rk.b.id_shake128)) {
            return org.bouncycastle.pqc.crypto.xmss.n.SHAKE128;
        }
        if (nVar.equals(rk.b.id_shake256)) {
            return org.bouncycastle.pqc.crypto.xmss.n.SHAKE256;
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + nVar);
    }
}
