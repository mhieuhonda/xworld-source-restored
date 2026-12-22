package org.apache.commons.io.output;

import j$.util.Objects;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes7.dex */
public class b extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f34442a;

    public b(Appendable appendable) {
        this.f34442a = appendable;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
    }

    public Appendable getAppendable() {
        return this.f34442a;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        Objects.requireNonNull(cArr, "Character array is missing");
        if (i11 >= 0 && i10 + i11 <= cArr.length) {
            for (int i12 = 0; i12 < i11; i12++) {
                this.f34442a.append(cArr[i10 + i12]);
            }
            return;
        }
        throw new IndexOutOfBoundsException("Array Size=" + cArr.length + ", offset=" + i10 + ", length=" + i11);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) throws IOException {
        this.f34442a.append(c10);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        this.f34442a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer
    public void write(int i10) throws IOException {
        this.f34442a.append((char) i10);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) throws IOException {
        this.f34442a.append(charSequence, i10, i11);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) throws IOException {
        Objects.requireNonNull(str, "String is missing");
        this.f34442a.append(str, i10, i11 + i10);
    }
}
