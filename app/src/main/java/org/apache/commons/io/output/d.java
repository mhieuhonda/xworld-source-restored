package org.apache.commons.io.output;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.io.output.a;

/* JADX INFO: loaded from: classes7.dex */
public class d extends a {
    public d() {
        this(1024);
    }

    public static InputStream toBufferedInputStream(InputStream inputStream) throws IOException {
        return toBufferedInputStream(inputStream, 1024);
    }

    @Override // org.apache.commons.io.output.a
    public synchronized void reset() {
        resetImpl();
    }

    @Override // org.apache.commons.io.output.a
    public synchronized int size() {
        return this.count;
    }

    @Override // org.apache.commons.io.output.a
    public synchronized byte[] toByteArray() {
        return toByteArrayImpl();
    }

    @Override // org.apache.commons.io.output.a
    public synchronized InputStream toInputStream() {
        return toInputStream(new a.InterfaceC0499a() { // from class: org.apache.commons.io.output.c
            @Override // org.apache.commons.io.output.a.InterfaceC0499a
            public final InputStream construct(byte[] bArr, int i10, int i11) {
                return new ByteArrayInputStream(bArr, i10, i11);
            }
        });
    }

    @Override // org.apache.commons.io.output.a, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > bArr.length || i11 < 0 || (i12 = i10 + i11) > bArr.length || i12 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return;
        }
        synchronized (this) {
            writeImpl(bArr, i10, i11);
        }
    }

    @Override // org.apache.commons.io.output.a
    public synchronized void writeTo(OutputStream outputStream) throws IOException {
        writeToImpl(outputStream);
    }

    public d(int i10) {
        if (i10 >= 0) {
            synchronized (this) {
                needNewBuffer(i10);
            }
        } else {
            throw new IllegalArgumentException("Negative initial size: " + i10);
        }
    }

    public static InputStream toBufferedInputStream(InputStream inputStream, int i10) throws IOException {
        d dVar = new d(i10);
        try {
            dVar.write(inputStream);
            InputStream inputStream2 = dVar.toInputStream();
            dVar.close();
            return inputStream2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    dVar.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    @Override // org.apache.commons.io.output.a, java.io.OutputStream
    public synchronized void write(int i10) {
        writeImpl(i10);
    }

    @Override // org.apache.commons.io.output.a
    public synchronized int write(InputStream inputStream) throws IOException {
        return writeImpl(inputStream);
    }
}
