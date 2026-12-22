package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f17939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OutputStream f17940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f17941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17943e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17944f;

    public k(d dVar, OutputStream outputStream) {
        this.f17939a = dVar;
        this.f17940b = outputStream;
        this.f17941c = dVar.allocWriteEncodingBuffer();
        this.f17942d = r1.length - 4;
    }

    public static void illegalSurrogate(int i10) throws IOException {
        throw new IOException(illegalSurrogateDesc(i10));
    }

    public static String illegalSurrogateDesc(int i10) {
        if (i10 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i10) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i10 < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i10) + ") to output";
        }
        if (i10 <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i10) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i10) + ")";
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.f17940b;
        if (outputStream != null) {
            int i10 = this.f17943e;
            if (i10 > 0) {
                outputStream.write(this.f17941c, 0, i10);
                this.f17943e = 0;
            }
            OutputStream outputStream2 = this.f17940b;
            this.f17940b = null;
            byte[] bArr = this.f17941c;
            if (bArr != null) {
                this.f17941c = null;
                this.f17939a.releaseWriteEncodingBuffer(bArr);
            }
            outputStream2.close();
            int i11 = this.f17944f;
            this.f17944f = 0;
            if (i11 > 0) {
                illegalSurrogate(i11);
            }
        }
    }

    public int convertSurrogate(int i10) throws IOException {
        int i11 = this.f17944f;
        this.f17944f = 0;
        if (i10 >= 56320 && i10 <= 57343) {
            return ((i11 - com.fasterxml.jackson.core.base.a.SURR1_FIRST) << 10) + 65536 + (i10 - 56320);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i11) + ", second 0x" + Integer.toHexString(i10) + "; illegal combination");
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.f17940b;
        if (outputStream != null) {
            int i10 = this.f17943e;
            if (i10 > 0) {
                outputStream.write(this.f17941c, 0, i10);
                this.f17943e = 0;
            }
            this.f17940b.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) throws IOException {
        write(c10);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0025, code lost:
    
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(char[] r9, int r10, int r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.k.write(char[], int, int):void");
    }

    @Override // java.io.Writer
    public void write(int i10) throws IOException {
        int i11;
        if (this.f17944f > 0) {
            i10 = convertSurrogate(i10);
        } else if (i10 >= 55296 && i10 <= 57343) {
            if (i10 > 56319) {
                illegalSurrogate(i10);
            }
            this.f17944f = i10;
            return;
        }
        int i12 = this.f17943e;
        if (i12 >= this.f17942d) {
            this.f17940b.write(this.f17941c, 0, i12);
            this.f17943e = 0;
        }
        if (i10 < 128) {
            byte[] bArr = this.f17941c;
            int i13 = this.f17943e;
            this.f17943e = i13 + 1;
            bArr[i13] = (byte) i10;
            return;
        }
        int i14 = this.f17943e;
        if (i10 < 2048) {
            byte[] bArr2 = this.f17941c;
            int i15 = i14 + 1;
            bArr2[i14] = (byte) ((i10 >> 6) | 192);
            i11 = i14 + 2;
            bArr2[i15] = (byte) ((i10 & 63) | 128);
        } else if (i10 <= 65535) {
            byte[] bArr3 = this.f17941c;
            bArr3[i14] = (byte) ((i10 >> 12) | 224);
            int i16 = i14 + 2;
            bArr3[i14 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i14 + 3;
            bArr3[i16] = (byte) ((i10 & 63) | 128);
        } else {
            if (i10 > 1114111) {
                illegalSurrogate(i10);
            }
            byte[] bArr4 = this.f17941c;
            bArr4[i14] = (byte) ((i10 >> 18) | 240);
            bArr4[i14 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            int i17 = i14 + 3;
            bArr4[i14 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            i11 = i14 + 4;
            bArr4[i17] = (byte) ((i10 & 63) | 128);
        }
        this.f17943e = i11;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0029, code lost:
    
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(java.lang.String r9, int r10, int r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.k.write(java.lang.String, int, int):void");
    }
}
