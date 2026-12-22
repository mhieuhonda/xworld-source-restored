package xf;

import eg.r;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.g;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static g a(String str, r rVar) {
        return new zf.b(str, zf.a.bitsOfSecurityFor(rVar.getParameters().getCurve()), rVar, CryptoServicePurpose.AGREEMENT);
    }
}
