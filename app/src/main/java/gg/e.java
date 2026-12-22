package gg;

import java.util.Hashtable;
import org.bouncycastle.crypto.o;
import org.bouncycastle.crypto.r;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.bouncycastle.util.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f25278a;

    static {
        Hashtable hashtable = new Hashtable();
        f25278a = hashtable;
        hashtable.put("SHA-1", i.valueOf(128));
        hashtable.put("SHA-224", i.valueOf(192));
        hashtable.put(n.SHA_256, i.valueOf(256));
        hashtable.put("SHA-384", i.valueOf(256));
        hashtable.put(n.SHA_512, i.valueOf(256));
        hashtable.put("SHA-512/224", i.valueOf(192));
        hashtable.put(sh.a.SHA512_256, i.valueOf(256));
    }

    public static int a(o oVar) {
        return ((Integer) f25278a.get(oVar.getAlgorithmName())).intValue();
    }

    public static int b(r rVar) {
        String algorithmName = rVar.getAlgorithmName();
        return ((Integer) f25278a.get(algorithmName.substring(0, algorithmName.indexOf("/")))).intValue();
    }

    public static byte[] c(o oVar, byte[] bArr, int i10) {
        int i11 = (i10 + 7) / 8;
        byte[] bArr2 = new byte[i11];
        int digestSize = i11 / oVar.getDigestSize();
        int digestSize2 = oVar.getDigestSize();
        byte[] bArr3 = new byte[digestSize2];
        int i12 = 1;
        int i13 = 0;
        for (int i14 = 0; i14 <= digestSize; i14++) {
            oVar.update((byte) i12);
            oVar.update((byte) (i10 >> 24));
            oVar.update((byte) (i10 >> 16));
            oVar.update((byte) (i10 >> 8));
            oVar.update((byte) i10);
            oVar.update(bArr, 0, bArr.length);
            oVar.doFinal(bArr3, 0);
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
