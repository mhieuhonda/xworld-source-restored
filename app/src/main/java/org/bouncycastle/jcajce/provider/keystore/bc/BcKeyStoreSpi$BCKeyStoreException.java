package org.bouncycastle.jcajce.provider.keystore.bc;

import java.security.KeyStoreException;

/* JADX INFO: loaded from: classes7.dex */
class BcKeyStoreSpi$BCKeyStoreException extends KeyStoreException {
    private final Exception cause;

    public BcKeyStoreSpi$BCKeyStoreException(String str, Exception exc) {
        super(str);
        this.cause = exc;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
