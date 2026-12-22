package com.fasterxml.jackson.core.util;

import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends OutputStream {
    public static final byte[] NO_BYTES = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f18001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f18002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f18004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18005e;

    public c() {
        this((a) null);
    }

    public static c fromInitial(byte[] bArr, int i10) {
        return new c(null, bArr, i10);
    }

    public void append(int i10) {
        if (this.f18005e >= this.f18004d.length) {
            d();
        }
        byte[] bArr = this.f18004d;
        int i11 = this.f18005e;
        this.f18005e = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public void appendFourBytes(int i10) {
        int i11 = this.f18005e;
        int i12 = i11 + 3;
        byte[] bArr = this.f18004d;
        if (i12 >= bArr.length) {
            append(i10 >> 24);
            append(i10 >> 16);
            append(i10 >> 8);
            append(i10);
            return;
        }
        int i13 = i11 + 1;
        this.f18005e = i13;
        bArr[i11] = (byte) (i10 >> 24);
        int i14 = i11 + 2;
        this.f18005e = i14;
        bArr[i13] = (byte) (i10 >> 16);
        int i15 = i11 + 3;
        this.f18005e = i15;
        bArr[i14] = (byte) (i10 >> 8);
        this.f18005e = i11 + 4;
        bArr[i15] = (byte) i10;
    }

    public void appendThreeBytes(int i10) {
        int i11 = this.f18005e;
        int i12 = i11 + 2;
        byte[] bArr = this.f18004d;
        if (i12 >= bArr.length) {
            append(i10 >> 16);
            append(i10 >> 8);
            append(i10);
            return;
        }
        int i13 = i11 + 1;
        this.f18005e = i13;
        bArr[i11] = (byte) (i10 >> 16);
        int i14 = i11 + 2;
        this.f18005e = i14;
        bArr[i13] = (byte) (i10 >> 8);
        this.f18005e = i11 + 3;
        bArr[i14] = (byte) i10;
    }

    public void appendTwoBytes(int i10) {
        int i11 = this.f18005e;
        int i12 = i11 + 1;
        byte[] bArr = this.f18004d;
        if (i12 >= bArr.length) {
            append(i10 >> 8);
            append(i10);
            return;
        }
        int i13 = i11 + 1;
        this.f18005e = i13;
        bArr[i11] = (byte) (i10 >> 8);
        this.f18005e = i11 + 2;
        bArr[i13] = (byte) i10;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public byte[] completeAndCoalesce(int i10) {
        this.f18005e = i10;
        return toByteArray();
    }

    public final void d() {
        int length = this.f18003c + this.f18004d.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.f18003c = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this.f18002b.add(this.f18004d);
        this.f18004d = new byte[iMax];
        this.f18005e = 0;
    }

    public byte[] finishCurrentSegment() {
        d();
        return this.f18004d;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public byte[] getCurrentSegment() {
        return this.f18004d;
    }

    public int getCurrentSegmentLength() {
        return this.f18005e;
    }

    public void release() {
        byte[] bArr;
        reset();
        a aVar = this.f18001a;
        if (aVar == null || (bArr = this.f18004d) == null) {
            return;
        }
        aVar.releaseByteBuffer(2, bArr);
        this.f18004d = null;
    }

    public void reset() {
        this.f18003c = 0;
        this.f18005e = 0;
        if (this.f18002b.isEmpty()) {
            return;
        }
        this.f18002b.clear();
    }

    public byte[] resetAndGetFirstSegment() {
        reset();
        return this.f18004d;
    }

    public void setCurrentSegmentLength(int i10) {
        this.f18005e = i10;
    }

    public int size() {
        return this.f18003c + this.f18005e;
    }

    public byte[] toByteArray() {
        int i10 = this.f18003c + this.f18005e;
        if (i10 == 0) {
            return NO_BYTES;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (byte[] bArr2 : this.f18002b) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        System.arraycopy(this.f18004d, 0, bArr, i11, this.f18005e);
        int i12 = i11 + this.f18005e;
        if (i12 == i10) {
            if (!this.f18002b.isEmpty()) {
                reset();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i10 + ", copied " + i12 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public c(a aVar) {
        this(aVar, 500);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        while (true) {
            int iMin = Math.min(this.f18004d.length - this.f18005e, i11);
            if (iMin > 0) {
                System.arraycopy(bArr, i10, this.f18004d, this.f18005e, iMin);
                i10 += iMin;
                this.f18005e += iMin;
                i11 -= iMin;
            }
            if (i11 <= 0) {
                return;
            } else {
                d();
            }
        }
    }

    public c(int i10) {
        this(null, i10);
    }

    public c(a aVar, int i10) {
        this.f18002b = new LinkedList();
        this.f18001a = aVar;
        this.f18004d = aVar == null ? new byte[i10 > 131072 ? 131072 : i10] : aVar.allocByteBuffer(2);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        append(i10);
    }

    public c(a aVar, byte[] bArr, int i10) {
        this.f18002b = new LinkedList();
        this.f18001a = null;
        this.f18004d = bArr;
        this.f18005e = i10;
    }
}
