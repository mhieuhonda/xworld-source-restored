package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class c extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f2909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteOrder f2910b;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f2909a = outputStream;
        this.f2910b = byteOrder;
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.f2910b = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f2909a.write(bArr);
    }

    public void writeByte(int i10) throws IOException {
        this.f2909a.write(i10);
    }

    public void writeInt(int i10) throws IOException {
        ByteOrder byteOrder = this.f2910b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f2909a.write(i10 & 255);
            this.f2909a.write((i10 >>> 8) & 255);
            this.f2909a.write((i10 >>> 16) & 255);
            this.f2909a.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f2909a.write((i10 >>> 24) & 255);
            this.f2909a.write((i10 >>> 16) & 255);
            this.f2909a.write((i10 >>> 8) & 255);
            this.f2909a.write(i10 & 255);
        }
    }

    public void writeShort(short s10) throws IOException {
        ByteOrder byteOrder = this.f2910b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f2909a.write(s10 & 255);
            this.f2909a.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f2909a.write((s10 >>> 8) & 255);
            this.f2909a.write(s10 & 255);
        }
    }

    public void writeUnsignedInt(long j10) throws IOException {
        writeInt((int) j10);
    }

    public void writeUnsignedShort(int i10) throws IOException {
        writeShort((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f2909a.write(bArr, i10, i11);
    }
}
