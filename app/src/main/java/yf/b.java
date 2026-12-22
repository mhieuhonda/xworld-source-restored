package yf;

import java.io.IOException;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.z1;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.m;
import org.bouncycastle.crypto.o;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f47954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f47955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f47957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f47958e;

    public b(o oVar) {
        this.f47954a = oVar;
    }

    @Override // org.bouncycastle.crypto.m
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        boolean z10;
        int i12 = i11;
        int i13 = i10;
        if (bArr.length - i12 < i13) {
            throw new OutputLengthException("output buffer too small");
        }
        long j10 = i12;
        int digestSize = this.f47954a.getDigestSize();
        if (j10 > 8589934591L) {
            throw new IllegalArgumentException("Output length too large");
        }
        long j11 = digestSize;
        int i14 = (int) (((j10 + j11) - 1) / j11);
        byte[] bArr2 = new byte[this.f47954a.getDigestSize()];
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < i14) {
            o oVar = this.f47954a;
            byte[] bArr3 = this.f47957d;
            oVar.update(bArr3, i15, bArr3.length);
            g gVar = new g();
            g gVar2 = new g();
            gVar2.add(this.f47955b);
            gVar2.add(new s1(n.intToBigEndian(i17)));
            gVar.add(new w1(gVar2));
            if (this.f47958e != null) {
                z10 = true;
                gVar.add(new z1(true, i15, (f) new s1(this.f47958e)));
            } else {
                z10 = true;
            }
            gVar.add(new z1(z10, 2, new s1(n.intToBigEndian(this.f47956c))));
            try {
                byte[] encoded = new w1(gVar).getEncoded("DER");
                this.f47954a.update(encoded, 0, encoded.length);
                this.f47954a.doFinal(bArr2, 0);
                if (i12 > digestSize) {
                    System.arraycopy(bArr2, 0, bArr, i13, digestSize);
                    i13 += digestSize;
                    i12 -= digestSize;
                } else {
                    System.arraycopy(bArr2, 0, bArr, i13, i12);
                }
                i17++;
                i16++;
                i15 = 0;
            } catch (IOException e10) {
                throw new IllegalArgumentException("unable to encode parameter info: " + e10.getMessage());
            }
        }
        this.f47954a.reset();
        return (int) j10;
    }

    public o getDigest() {
        return this.f47954a;
    }

    @Override // org.bouncycastle.crypto.m
    public void init(org.bouncycastle.crypto.n nVar) {
        a aVar = (a) nVar;
        this.f47955b = aVar.getAlgorithm();
        this.f47956c = aVar.getKeySize();
        this.f47957d = aVar.getZ();
        this.f47958e = aVar.getExtraInfo();
    }
}
