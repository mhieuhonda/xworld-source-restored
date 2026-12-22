package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes7.dex */
public class n extends eg.b {
    public static final String SHAKE128 = "SHAKE128";
    public static final String SHAKE256 = "SHAKE256";
    public static final String SHA_256 = "SHA-256";
    public static final String SHA_512 = "SHA-512";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36212b;

    public n(boolean z10, String str) {
        super(z10);
        this.f36212b = str;
    }

    public String getTreeDigest() {
        return this.f36212b;
    }
}
