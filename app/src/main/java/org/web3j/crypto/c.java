package org.web3j.crypto;

import eg.l0;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.bouncycastle.crypto.digests.k;
import org.bouncycastle.pqc.crypto.xmss.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static byte[] blake2b256(byte[] bArr) {
        return new org.bouncycastle.jcajce.provider.digest.b().digest(bArr);
    }

    public static byte[] hash(byte[] bArr, String str) {
        try {
            return MessageDigest.getInstance(str.toUpperCase()).digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("Couldn't find a " + str + " provider", e10);
        }
    }

    public static byte[] hmacSha512(byte[] bArr, byte[] bArr2) {
        cg.a aVar = new cg.a(new k());
        aVar.init(new l0(bArr));
        aVar.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[64];
        aVar.doFinal(bArr3, 0);
        return bArr3;
    }

    public static byte[] sha256(byte[] bArr) {
        try {
            return MessageDigest.getInstance(n.SHA_256).digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("Couldn't find a SHA-256 provider", e10);
        }
    }

    public static byte[] sha256hash160(byte[] bArr) {
        byte[] bArrSha256 = sha256(bArr);
        org.bouncycastle.crypto.digests.f fVar = new org.bouncycastle.crypto.digests.f();
        fVar.update(bArrSha256, 0, bArrSha256.length);
        byte[] bArr2 = new byte[20];
        fVar.doFinal(bArr2, 0);
        return bArr2;
    }

    public static String sha3(String str) {
        return um.j.toHexString(sha3(um.j.hexStringToByteArray(str)));
    }

    public static String sha3String(String str) {
        return um.j.toHexString(sha3(str.getBytes(StandardCharsets.UTF_8)));
    }

    public static byte[] sha3(byte[] bArr, int i10, int i11) {
        org.bouncycastle.jcajce.provider.digest.c cVar = new org.bouncycastle.jcajce.provider.digest.c();
        cVar.update(bArr, i10, i11);
        return cVar.digest();
    }

    public static byte[] sha3(byte[] bArr) {
        return sha3(bArr, 0, bArr.length);
    }
}
