package org.apache.commons.io.output;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f34436f = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34439c;
    protected int count;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f34440d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f34437a = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34441e = true;

    /* JADX INFO: renamed from: org.apache.commons.io.output.a$a, reason: collision with other inner class name */
    public interface InterfaceC0499a {
        InputStream construct(byte[] bArr, int i10, int i11);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public void needNewBuffer(int i10) {
        if (this.f34438b < this.f34437a.size() - 1) {
            this.f34439c += this.f34440d.length;
            int i11 = this.f34438b + 1;
            this.f34438b = i11;
            this.f34440d = (byte[]) this.f34437a.get(i11);
            return;
        }
        byte[] bArr = this.f34440d;
        if (bArr == null) {
            this.f34439c = 0;
        } else {
            i10 = Math.max(bArr.length << 1, i10 - this.f34439c);
            this.f34439c += this.f34440d.length;
        }
        this.f34438b++;
        byte[] bArr2 = new byte[i10];
        this.f34440d = bArr2;
        this.f34437a.add(bArr2);
    }

    public abstract void reset();

    public void resetImpl() {
        this.count = 0;
        this.f34439c = 0;
        this.f34438b = 0;
        if (this.f34441e) {
            this.f34440d = (byte[]) this.f34437a.get(0);
            return;
        }
        this.f34440d = null;
        int length = ((byte[]) this.f34437a.get(0)).length;
        this.f34437a.clear();
        needNewBuffer(length);
        this.f34441e = true;
    }

    public abstract int size();

    public abstract byte[] toByteArray();

    public byte[] toByteArrayImpl() {
        int i10 = this.count;
        if (i10 == 0) {
            return f34436f;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (byte[] bArr2 : this.f34437a) {
            int iMin = Math.min(bArr2.length, i10);
            System.arraycopy(bArr2, 0, bArr, i11, iMin);
            i11 += iMin;
            i10 -= iMin;
            if (i10 == 0) {
                break;
            }
        }
        return bArr;
    }

    public abstract InputStream toInputStream();

    public <T extends InputStream> InputStream toInputStream(InterfaceC0499a interfaceC0499a) {
        int i10 = this.count;
        if (i10 == 0) {
            return le.a.CLOSED_INPUT_STREAM;
        }
        ArrayList arrayList = new ArrayList(this.f34437a.size());
        for (byte[] bArr : this.f34437a) {
            int iMin = Math.min(bArr.length, i10);
            arrayList.add(interfaceC0499a.construct(bArr, 0, iMin));
            i10 -= iMin;
            if (i10 == 0) {
                break;
            }
        }
        this.f34441e = false;
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    @Deprecated
    public String toString() {
        return new String(toByteArray(), Charset.defaultCharset());
    }

    public abstract int write(InputStream inputStream) throws IOException;

    @Override // java.io.OutputStream
    public abstract void write(int i10);

    @Override // java.io.OutputStream
    public abstract void write(byte[] bArr, int i10, int i11);

    public void writeImpl(byte[] bArr, int i10, int i11) {
        int i12 = this.count;
        int i13 = i12 + i11;
        int i14 = i12 - this.f34439c;
        int i15 = i11;
        while (i15 > 0) {
            int iMin = Math.min(i15, this.f34440d.length - i14);
            System.arraycopy(bArr, (i10 + i11) - i15, this.f34440d, i14, iMin);
            i15 -= iMin;
            if (i15 > 0) {
                needNewBuffer(i13);
                i14 = 0;
            }
        }
        this.count = i13;
    }

    public abstract void writeTo(OutputStream outputStream) throws IOException;

    public void writeToImpl(OutputStream outputStream) throws IOException {
        int i10 = this.count;
        for (byte[] bArr : this.f34437a) {
            int iMin = Math.min(bArr.length, i10);
            outputStream.write(bArr, 0, iMin);
            i10 -= iMin;
            if (i10 == 0) {
                return;
            }
        }
    }

    public String toString(String str) throws UnsupportedEncodingException {
        return new String(toByteArray(), str);
    }

    public String toString(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public void writeImpl(int i10) {
        int i11 = this.count;
        int i12 = i11 - this.f34439c;
        if (i12 == this.f34440d.length) {
            needNewBuffer(i11 + 1);
            i12 = 0;
        }
        this.f34440d[i12] = (byte) i10;
        this.count++;
    }

    public int writeImpl(InputStream inputStream) throws IOException {
        int i10 = this.count - this.f34439c;
        byte[] bArr = this.f34440d;
        int i11 = inputStream.read(bArr, i10, bArr.length - i10);
        int i12 = 0;
        while (i11 != -1) {
            i12 += i11;
            i10 += i11;
            this.count += i11;
            byte[] bArr2 = this.f34440d;
            if (i10 == bArr2.length) {
                needNewBuffer(bArr2.length);
                i10 = 0;
            }
            byte[] bArr3 = this.f34440d;
            i11 = inputStream.read(bArr3, i10, bArr3.length - i10);
        }
        return i12;
    }
}
