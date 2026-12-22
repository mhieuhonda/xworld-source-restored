package pl;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class b implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f37604a;

    public b(byte[] bArr) {
        this.f37604a = org.spongycastle.util.a.clone(bArr);
    }

    public byte[] getUserKeyingMaterial() {
        return org.spongycastle.util.a.clone(this.f37604a);
    }
}
