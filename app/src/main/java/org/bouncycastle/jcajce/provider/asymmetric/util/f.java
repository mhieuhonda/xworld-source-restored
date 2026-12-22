package org.bouncycastle.jcajce.provider.asymmetric.util;

import wf.d0;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    public static byte[] getEncodedPrivateKeyInfo(qf.d dVar) {
        try {
            return dVar.getEncoded("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(wf.b bVar, org.bouncycastle.asn1.f fVar) {
        try {
            return getEncodedSubjectPublicKeyInfo(new d0(bVar, fVar));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedPrivateKeyInfo(wf.b bVar, org.bouncycastle.asn1.f fVar) {
        try {
            return getEncodedPrivateKeyInfo(new qf.d(bVar, fVar.toASN1Primitive()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(wf.b bVar, byte[] bArr) {
        try {
            return getEncodedSubjectPublicKeyInfo(new d0(bVar, bArr));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(d0 d0Var) {
        try {
            return d0Var.getEncoded("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
