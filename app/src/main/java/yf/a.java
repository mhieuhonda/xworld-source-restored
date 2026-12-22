package yf;

import org.bouncycastle.asn1.u;
import org.bouncycastle.crypto.n;

/* JADX INFO: loaded from: classes7.dex */
public class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f47950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f47952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f47953d;

    public a(u uVar, int i10, byte[] bArr) {
        this(uVar, i10, bArr, null);
    }

    public u getAlgorithm() {
        return this.f47950a;
    }

    public byte[] getExtraInfo() {
        return this.f47953d;
    }

    public int getKeySize() {
        return this.f47951b;
    }

    public byte[] getZ() {
        return this.f47952c;
    }

    public a(u uVar, int i10, byte[] bArr, byte[] bArr2) {
        this.f47950a = uVar;
        this.f47951b = i10;
        this.f47952c = bArr;
        this.f47953d = bArr2;
    }
}
