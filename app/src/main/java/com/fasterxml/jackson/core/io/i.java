package com.fasterxml.jackson.core.io;

import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fasterxml.jackson.core.util.i f17938a;

    public i(com.fasterxml.jackson.core.util.a aVar) {
        this.f17938a = new com.fasterxml.jackson.core.util.i(aVar);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public String getAndClear() {
        String strContentsAsString = this.f17938a.contentsAsString();
        this.f17938a.releaseBuffers();
        return strContentsAsString;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.f17938a.append(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        this.f17938a.append(cArr, i10, i11);
    }

    @Override // java.io.Writer
    public void write(int i10) {
        this.f17938a.append((char) i10);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) {
        write(c10);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.f17938a.append(str, 0, str.length());
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        String string = charSequence.toString();
        this.f17938a.append(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i10, int i11) {
        this.f17938a.append(str, i10, i11);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) {
        String string = charSequence.subSequence(i10, i11).toString();
        this.f17938a.append(string, 0, string.length());
        return this;
    }
}
