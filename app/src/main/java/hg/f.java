package hg;

import eg.r;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static g a(String str, int i10, org.bouncycastle.crypto.f fVar, boolean z10) {
        return new zf.b(str, i10, fVar, c(z10));
    }

    public static g b(String str, r rVar, boolean z10) {
        return new zf.b(str, zf.a.bitsOfSecurityFor(rVar.getParameters().getCurve()), rVar, c(z10));
    }

    public static CryptoServicePurpose c(boolean z10) {
        return z10 ? CryptoServicePurpose.SIGNING : CryptoServicePurpose.VERIFYING;
    }
}
