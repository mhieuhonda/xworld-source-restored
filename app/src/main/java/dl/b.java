package dl;

import java.io.IOException;
import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.i1;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.z0;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.j;
import org.spongycastle.crypto.k;
import org.spongycastle.crypto.l;
import org.spongycastle.util.i;

/* JADX INFO: loaded from: classes7.dex */
public class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f24260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f24261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f24263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f24264e;

    public b(l lVar) {
        this.f24260a = lVar;
    }

    @Override // org.spongycastle.crypto.j
    public int generateBytes(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalArgumentException {
        boolean z10;
        int i12 = i11;
        int i13 = i10;
        if (bArr.length - i12 < i13) {
            throw new OutputLengthException("output buffer too small");
        }
        long j10 = i12;
        int digestSize = this.f24260a.getDigestSize();
        if (j10 > 8589934591L) {
            throw new IllegalArgumentException("Output length too large");
        }
        long j11 = digestSize;
        int i14 = (int) (((j10 + j11) - 1) / j11);
        byte[] bArr2 = new byte[this.f24260a.getDigestSize()];
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < i14) {
            l lVar = this.f24260a;
            byte[] bArr3 = this.f24263d;
            lVar.update(bArr3, i15, bArr3.length);
            g gVar = new g();
            g gVar2 = new g();
            gVar2.add(this.f24261b);
            gVar2.add(new z0(i.intToBigEndian(i17)));
            gVar.add(new d1(gVar2));
            if (this.f24264e != null) {
                z10 = true;
                gVar.add(new i1(true, i15, new z0(this.f24264e)));
            } else {
                z10 = true;
            }
            gVar.add(new i1(z10, 2, new z0(i.intToBigEndian(this.f24262c))));
            try {
                byte[] encoded = new d1(gVar).getEncoded("DER");
                this.f24260a.update(encoded, 0, encoded.length);
                this.f24260a.doFinal(bArr2, 0);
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
        this.f24260a.reset();
        return (int) j10;
    }

    public l getDigest() {
        return this.f24260a;
    }

    @Override // org.spongycastle.crypto.j
    public void init(k kVar) {
        a aVar = (a) kVar;
        this.f24261b = aVar.getAlgorithm();
        this.f24262c = aVar.getKeySize();
        this.f24263d = aVar.getZ();
        this.f24264e = aVar.getExtraInfo();
    }
}
