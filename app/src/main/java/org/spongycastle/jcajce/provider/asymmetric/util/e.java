package org.spongycastle.jcajce.provider.asymmetric.util;

import bl.x;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    public static byte[] getEncodedPrivateKeyInfo(bl.a aVar, org.spongycastle.asn1.f fVar) {
        try {
            return getEncodedPrivateKeyInfo(new uk.d(aVar, fVar.toASN1Primitive()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(bl.a aVar, org.spongycastle.asn1.f fVar) {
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

    public static byte[] getEncodedPrivateKeyInfo(uk.d dVar) {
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
