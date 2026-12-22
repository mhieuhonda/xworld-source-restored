package kl;

import java.util.Hashtable;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.spongycastle.crypto.l;
import org.spongycastle.crypto.o;
import org.spongycastle.util.f;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f30221a;

    static {
        Hashtable hashtable = new Hashtable();
        f30221a = hashtable;
        hashtable.put("SHA-1", f.valueOf(128));
        hashtable.put("SHA-224", f.valueOf(192));
        hashtable.put(n.SHA_256, f.valueOf(256));
        hashtable.put("SHA-384", f.valueOf(256));
        hashtable.put(n.SHA_512, f.valueOf(256));
        hashtable.put("SHA-512/224", f.valueOf(192));
        hashtable.put(sh.a.SHA512_256, f.valueOf(256));
    }

    public static int a(l lVar) {
        return ((Integer) f30221a.get(lVar.getAlgorithmName())).intValue();
    }

    public static int b(o oVar) {
        String algorithmName = oVar.getAlgorithmName();
        return ((Integer) f30221a.get(algorithmName.substring(0, algorithmName.indexOf("/")))).intValue();
    }

    public static byte[] c(l lVar, byte[] bArr, int i10) {
        int i11 = (i10 + 7) / 8;
        byte[] bArr2 = new byte[i11];
        int digestSize = i11 / lVar.getDigestSize();
        int digestSize2 = lVar.getDigestSize();
        byte[] bArr3 = new byte[digestSize2];
        int i12 = 1;
        int i13 = 0;
        for (int i14 = 0; i14 <= digestSize; i14++) {
            lVar.update((byte) i12);
            lVar.update((byte) (i10 >> 24));
            lVar.update((byte) (i10 >> 16));
            lVar.update((byte) (i10 >> 8));
            lVar.update((byte) i10);
            lVar.update(bArr, 0, bArr.length);
            lVar.doFinal(bArr3, 0);
            int i15 = i14 * digestSize2;
            int i16 = i11 - i15;
            if (i16 > digestSize2) {
                i16 = digestSize2;
            }
            System.arraycopy(bArr3, 0, bArr2, i15, i16);
            i12++;
        }
        int i17 = i10 % 8;
        if (i17 != 0) {
            int i18 = 8 - i17;
            int i19 = 0;
            while (i13 != i11) {
                int i20 = bArr2[i13] & 255;
                bArr2[i13] = (byte) ((i19 << (8 - i18)) | (i20 >>> i18));
                i13++;
                i19 = i20;
            }
        }
        return bArr2;
    }

    public static boolean d(byte[] bArr, int i10) {
        return bArr != null && bArr.length > i10;
    }
}
