package gm;

import bl.x;
import org.spongycastle.asn1.f;
import uk.d;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static byte[] getEncodedPrivateKeyInfo(bl.a aVar, f fVar) {
        try {
            return getEncodedPrivateKeyInfo(new d(aVar, fVar.toASN1Primitive()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(bl.a aVar, f fVar) {
        try {
            return getEncodedSubjectPublicKeyInfo(new x(aVar, fVar));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(bl.a aVar, byte[] bArr) {
        try {
            return getEncodedSubjectPublicKeyInfo(new x(aVar, bArr));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedPrivateKeyInfo(d dVar) {
        try {
            return dVar.getEncoded("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(x xVar) {
        try {
            return xVar.getEncoded("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
