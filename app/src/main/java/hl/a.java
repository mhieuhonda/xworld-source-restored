package hl;

import il.c0;
import java.util.Hashtable;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.spongycastle.crypto.l;
import org.spongycastle.crypto.m;
import org.spongycastle.crypto.o;
import org.spongycastle.util.f;
import org.spongycastle.util.h;

/* JADX INFO: loaded from: classes7.dex */
public class a implements o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Hashtable f25526h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f25527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f25530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f25531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f25532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f25533g;

    static {
        Hashtable hashtable = new Hashtable();
        f25526h = hashtable;
        hashtable.put("GOST3411", f.valueOf(32));
        f25526h.put("MD2", f.valueOf(16));
        f25526h.put("MD4", f.valueOf(64));
        f25526h.put("MD5", f.valueOf(64));
        f25526h.put("RIPEMD128", f.valueOf(64));
        f25526h.put("RIPEMD160", f.valueOf(64));
        f25526h.put("SHA-1", f.valueOf(64));
        f25526h.put("SHA-224", f.valueOf(64));
        f25526h.put(n.SHA_256, f.valueOf(64));
        f25526h.put("SHA-384", f.valueOf(128));
        f25526h.put(n.SHA_512, f.valueOf(128));
        f25526h.put("Tiger", f.valueOf(64));
        f25526h.put("Whirlpool", f.valueOf(64));
    }

    public a(l lVar) {
        this(lVar, a(lVar));
    }

    public static int a(l lVar) {
        if (lVar instanceof m) {
            return ((m) lVar).getByteLength();
        }
        Integer num = (Integer) f25526h.get(lVar.getAlgorithmName());
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("unknown digest passed: " + lVar.getAlgorithmName());
    }

    public static void b(byte[] bArr, int i10, byte b10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) (bArr[i11] ^ b10);
        }
    }

    @Override // org.spongycastle.crypto.o
    public int doFinal(byte[] bArr, int i10) {
        this.f25527a.doFinal(this.f25533g, this.f25529c);
        h hVar = this.f25531e;
        if (hVar != null) {
            ((h) this.f25527a).reset(hVar);
            l lVar = this.f25527a;
            lVar.update(this.f25533g, this.f25529c, lVar.getDigestSize());
        } else {
            l lVar2 = this.f25527a;
            byte[] bArr2 = this.f25533g;
            lVar2.update(bArr2, 0, bArr2.length);
        }
        int iDoFinal = this.f25527a.doFinal(bArr, i10);
        int i11 = this.f25529c;
        while (true) {
            byte[] bArr3 = this.f25533g;
            if (i11 >= bArr3.length) {
                break;
            }
            bArr3[i11] = 0;
            i11++;
        }
        h hVar2 = this.f25530d;
        if (hVar2 != null) {
            ((h) this.f25527a).reset(hVar2);
            return iDoFinal;
        }
        l lVar3 = this.f25527a;
        byte[] bArr4 = this.f25532f;
        lVar3.update(bArr4, 0, bArr4.length);
        return iDoFinal;
    }

    @Override // org.spongycastle.crypto.o
    public String getAlgorithmName() {
        return this.f25527a.getAlgorithmName() + "/HMAC";
    }

    @Override // org.spongycastle.crypto.o
    public int getMacSize() {
        return this.f25528b;
    }

    public l getUnderlyingDigest() {
        return this.f25527a;
    }

    @Override // org.spongycastle.crypto.o
    public void init(org.spongycastle.crypto.h hVar) {
        byte[] bArr;
        this.f25527a.reset();
        byte[] key = ((c0) hVar).getKey();
        int length = key.length;
        if (length > this.f25529c) {
            this.f25527a.update(key, 0, length);
            this.f25527a.doFinal(this.f25532f, 0);
            length = this.f25528b;
        } else {
            System.arraycopy(key, 0, this.f25532f, 0, length);
        }
        while (true) {
            bArr = this.f25532f;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.f25533g, 0, this.f25529c);
        b(this.f25532f, this.f25529c, (byte) 54);
        b(this.f25533g, this.f25529c, (byte) 92);
        l lVar = this.f25527a;
        if (lVar instanceof h) {
            h hVarCopy = ((h) lVar).copy();
            this.f25531e = hVarCopy;
            ((l) hVarCopy).update(this.f25533g, 0, this.f25529c);
        }
        l lVar2 = this.f25527a;
        byte[] bArr2 = this.f25532f;
        lVar2.update(bArr2, 0, bArr2.length);
        l lVar3 = this.f25527a;
        if (lVar3 instanceof h) {
            this.f25530d = ((h) lVar3).copy();
        }
    }

    @Override // org.spongycastle.crypto.o
    public void reset() {
        this.f25527a.reset();
        l lVar = this.f25527a;
        byte[] bArr = this.f25532f;
        lVar.update(bArr, 0, bArr.length);
    }

    @Override // org.spongycastle.crypto.o
    public void update(byte b10) {
        this.f25527a.update(b10);
    }

    public a(l lVar, int i10) {
        this.f25527a = lVar;
        int digestSize = lVar.getDigestSize();
        this.f25528b = digestSize;
        this.f25529c = i10;
        this.f25532f = new byte[i10];
        this.f25533g = new byte[i10 + digestSize];
    }

    @Override // org.spongycastle.crypto.o
    public void update(byte[] bArr, int i10, int i11) {
        this.f25527a.update(bArr, i10, i11);
    }
}
