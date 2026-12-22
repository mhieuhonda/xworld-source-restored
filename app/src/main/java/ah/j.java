package ah;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class j implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f389b;

    public j(byte[] bArr) {
        this(bArr, null);
    }

    public byte[] getSalt() {
        return org.bouncycastle.util.a.clone(this.f389b);
    }

    public byte[] getUserKeyingMaterial() {
        return org.bouncycastle.util.a.clone(this.f388a);
    }

    public j(byte[] bArr, byte[] bArr2) {
        this.f388a = org.bouncycastle.util.a.clone(bArr);
        this.f389b = org.bouncycastle.util.a.clone(bArr2);
    }
}
