package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes7.dex */
public class AnnotatedException extends Exception implements bh.a {
    private Throwable _underlyingException;

    public AnnotatedException(String str) {
        this(str, null);
    }

    @Override // java.lang.Throwable, bh.a
    public Throwable getCause() {
        return this._underlyingException;
    }

    public Throwable getUnderlyingException() {
        return this._underlyingException;
    }

    public AnnotatedException(String str, Throwable th2) {
        super(str);
        this._underlyingException = th2;
    }
}
