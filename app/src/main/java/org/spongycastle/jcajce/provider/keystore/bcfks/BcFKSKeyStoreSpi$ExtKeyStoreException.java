package org.spongycastle.jcajce.provider.keystore.bcfks;

import java.security.KeyStoreException;

/* JADX INFO: loaded from: classes7.dex */
class BcFKSKeyStoreSpi$ExtKeyStoreException extends KeyStoreException {
    private final Throwable cause;

    public BcFKSKeyStoreSpi$ExtKeyStoreException(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
