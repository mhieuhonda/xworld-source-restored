package cg;

import eg.l0;
import java.util.Hashtable;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.o;
import org.bouncycastle.crypto.p;
import org.bouncycastle.crypto.r;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.bouncycastle.util.i;
import org.bouncycastle.util.l;

/* JADX INFO: loaded from: classes7.dex */
public class a implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Hashtable f16729h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f16730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f16733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f16734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f16735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f16736g;

    static {
        Hashtable hashtable = new Hashtable();
        f16729h = hashtable;
        hashtable.put("GOST3411", i.valueOf(32));
        f16729h.put("MD2", i.valueOf(16));
        f16729h.put("MD4", i.valueOf(64));
        f16729h.put("MD5", i.valueOf(64));
        f16729h.put("RIPEMD128", i.valueOf(64));
        f16729h.put("RIPEMD160", i.valueOf(64));
        f16729h.put("SHA-1", i.valueOf(64));
        f16729h.put("SHA-224", i.valueOf(64));
        f16729h.put(n.SHA_256, i.valueOf(64));
        f16729h.put("SHA-384", i.valueOf(128));
        f16729h.put(n.SHA_512, i.valueOf(128));
        f16729h.put("Tiger", i.valueOf(64));
        f16729h.put("Whirlpool", i.valueOf(64));
    }

    public a(o oVar) {
        this(oVar, a(oVar));
    }

    public static int a(o oVar) {
        if (oVar instanceof p) {
            return ((p) oVar).getByteLength();
        }
        Integer num = (Integer) f16729h.get(oVar.getAlgorithmName());
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("unknown digest passed: " + oVar.getAlgorithmName());
    }

    public static void b(byte[] bArr, int i10, byte b10) {
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) (bArr[i11] ^ b10);
        }
    }

    @Override // org.bouncycastle.crypto.r
    public int doFinal(byte[] bArr, int i10) {
        this.f16730a.doFinal(this.f16736g, this.f16732c);
        l lVar = this.f16734e;
        if (lVar != null) {
            ((l) this.f16730a).reset(lVar);
            o oVar = this.f16730a;
            oVar.update(this.f16736g, this.f16732c, oVar.getDigestSize());
        } else {
            o oVar2 = this.f16730a;
            byte[] bArr2 = this.f16736g;
            oVar2.update(bArr2, 0, bArr2.length);
        }
        int iDoFinal = this.f16730a.doFinal(bArr, i10);
        int i11 = this.f16732c;
        while (true) {
            byte[] bArr3 = this.f16736g;
            if (i11 >= bArr3.length) {
                break;
            }
            bArr3[i11] = 0;
            i11++;
        }
        l lVar2 = this.f16733d;
        if (lVar2 != null) {
            ((l) this.f16730a).reset(lVar2);
            return iDoFinal;
        }
        o oVar3 = this.f16730a;
        byte[] bArr4 = this.f16735f;
        oVar3.update(bArr4, 0, bArr4.length);
        return iDoFinal;
    }

    @Override // org.bouncycastle.crypto.r
    public String getAlgorithmName() {
        return this.f16730a.getAlgorithmName() + "/HMAC";
    }

    @Override // org.bouncycastle.crypto.r
    public int getMacSize() {
        return this.f16731b;
    }

    public o getUnderlyingDigest() {
        return this.f16730a;
    }

    @Override // org.bouncycastle.crypto.r
    public void init(f fVar) {
        byte[] bArr;
        this.f16730a.reset();
        byte[] key = ((l0) fVar).getKey();
        int length = key.length;
        if (length > this.f16732c) {
            this.f16730a.update(key, 0, length);
            this.f16730a.doFinal(this.f16735f, 0);
            length = this.f16731b;
        } else {
            System.arraycopy(key, 0, this.f16735f, 0, length);
        }
        while (true) {
            bArr = this.f16735f;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.f16736g, 0, this.f16732c);
        b(this.f16735f, this.f16732c, (byte) 54);
        b(this.f16736g, this.f16732c, (byte) 92);
        o oVar = this.f16730a;
        if (oVar instanceof l) {
            l lVarCopy = ((l) oVar).copy();
            this.f16734e = lVarCopy;
            ((o) lVarCopy).update(this.f16736g, 0, this.f16732c);
        }
        o oVar2 = this.f16730a;
        byte[] bArr2 = this.f16735f;
        oVar2.update(bArr2, 0, bArr2.length);
        o oVar3 = this.f16730a;
        if (oVar3 instanceof l) {
            this.f16733d = ((l) oVar3).copy();
        }
    }

    @Override // org.bouncycastle.crypto.r
    public void reset() {
        l lVar = this.f16733d;
        if (lVar != null) {
            ((l) this.f16730a).reset(lVar);
            return;
        }
        this.f16730a.reset();
        o oVar = this.f16730a;
        byte[] bArr = this.f16735f;
        oVar.update(bArr, 0, bArr.length);
    }

    @Override // org.bouncycastle.crypto.r
    public void update(byte b10) {
        this.f16730a.update(b10);
    }

    public a(o oVar, int i10) {
        this.f16730a = oVar;
        int digestSize = oVar.getDigestSize();
        this.f16731b = digestSize;
        this.f16732c = i10;
        this.f16735f = new byte[i10];
        this.f16736g = new byte[i10 + digestSize];
    }

    @Override // org.bouncycastle.crypto.r
    public void update(byte[] bArr, int i10, int i11) {
        this.f16730a.update(bArr, i10, i11);
    }
}
