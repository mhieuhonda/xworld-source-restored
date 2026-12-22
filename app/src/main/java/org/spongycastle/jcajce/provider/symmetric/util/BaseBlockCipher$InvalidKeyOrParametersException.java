package org.spongycastle.jcajce.provider.symmetric.util;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes7.dex */
class BaseBlockCipher$InvalidKeyOrParametersException extends InvalidKeyException {
    private final Throwable cause;

    public BaseBlockCipher$InvalidKeyOrParametersException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
