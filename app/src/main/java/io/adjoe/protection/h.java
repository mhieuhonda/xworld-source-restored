package io.adjoe.protection;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes6.dex */
final class h {
    public static byte[] a(String str) throws NoSuchAlgorithmException {
        return str == null ? new byte[0] : MessageDigest.getInstance(org.bouncycastle.pqc.crypto.xmss.n.SHA_256).digest(str.getBytes(Charset.forName("UTF-8")));
    }
}
