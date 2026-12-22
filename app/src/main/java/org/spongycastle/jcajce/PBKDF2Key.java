package org.spongycastle.jcajce;

import org.spongycastle.crypto.g;
import org.spongycastle.util.a;

/* JADX INFO: loaded from: classes7.dex */
public class PBKDF2Key implements PBKDFKey {
    private final g converter;
    private final char[] password;

    public PBKDF2Key(char[] cArr, g gVar) {
        this.password = a.clone(cArr);
        this.converter = gVar;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "PBKDF2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.converter.convert(this.password);
    }

    @Override // java.security.Key
    public String getFormat() {
        return this.converter.getType();
    }

    public char[] getPassword() {
        return this.password;
    }
}
