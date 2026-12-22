package com.fasterxml.jackson.core.io;

import java.io.DataInput;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InputDecorator implements Serializable {
    private static final long serialVersionUID = 1;

    public DataInput decorate(d dVar, DataInput dataInput) throws IOException {
        throw new UnsupportedOperationException();
    }

    public abstract InputStream decorate(d dVar, InputStream inputStream) throws IOException;

    public abstract InputStream decorate(d dVar, byte[] bArr, int i10, int i11) throws IOException;

    public abstract Reader decorate(d dVar, Reader reader) throws IOException;
}
