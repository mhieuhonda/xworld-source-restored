package dl;

import org.spongycastle.asn1.n;
import org.spongycastle.crypto.k;

/* JADX INFO: loaded from: classes7.dex */
public class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f24256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f24258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f24259d;

    public a(n nVar, int i10, byte[] bArr) {
        this(nVar, i10, bArr, null);
    }

    public n getAlgorithm() {
        return this.f24256a;
    }

    public byte[] getExtraInfo() {
        return this.f24259d;
    }

    public int getKeySize() {
        return this.f24257b;
    }

    public byte[] getZ() {
        return this.f24258c;
    }

    public a(n nVar, int i10, byte[] bArr, byte[] bArr2) {
        this.f24256a = nVar;
        this.f24257b = i10;
        this.f24258c = bArr;
        this.f24259d = bArr2;
    }
}
