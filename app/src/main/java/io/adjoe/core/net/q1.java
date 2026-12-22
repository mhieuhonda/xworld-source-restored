package io.adjoe.core.net;

import io.adjoe.logger.LogTag;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f26476a = f7.f26059a;

    public static byte[] a(String str) {
        return str == null ? new byte[0] : MessageDigest.getInstance(org.bouncycastle.pqc.crypto.xmss.n.SHA_256).digest(str.getBytes(Cif.f26213a));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(java.io.File r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.core.net.q1.a(java.io.File):byte[]");
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }
}
