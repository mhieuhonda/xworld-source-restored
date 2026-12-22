package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.utils.ExifData;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j extends FilterOutputStream {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f2961g = "Exif\u0000\u0000".getBytes(i.f2957a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExifData f2962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteBuffer f2964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2967f;

    public static final class a {
        public static final short APP1 = -31;
        public static final short DAC = -52;
        public static final short DHT = -60;
        public static final short EOI = -39;
        public static final short JPG = -56;
        public static final short SOF0 = -64;
        public static final short SOF15 = -49;
        public static final short SOI = -40;

        public static boolean isSofMarker(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public j(OutputStream outputStream, ExifData exifData) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f2963b = new byte[1];
        this.f2964c = ByteBuffer.allocate(4);
        this.f2965d = 0;
        this.f2962a = exifData;
    }

    public final int a(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.f2964c.position());
        this.f2964c.put(bArr, i11, iMin);
        return iMin;
    }

    public final void b(c cVar) throws IOException {
        k[][] kVarArr = ExifData.f2883i;
        int[] iArr = new int[kVarArr.length];
        int[] iArr2 = new int[kVarArr.length];
        for (k kVar : ExifData.f2881g) {
            for (int i10 = 0; i10 < ExifData.f2883i.length; i10++) {
                this.f2962a.b(i10).remove(kVar.name);
            }
        }
        if (!this.f2962a.b(1).isEmpty()) {
            this.f2962a.b(0).put(ExifData.f2881g[1].name, i.createULong(0L, this.f2962a.getByteOrder()));
        }
        if (!this.f2962a.b(2).isEmpty()) {
            this.f2962a.b(0).put(ExifData.f2881g[2].name, i.createULong(0L, this.f2962a.getByteOrder()));
        }
        if (!this.f2962a.b(3).isEmpty()) {
            this.f2962a.b(1).put(ExifData.f2881g[3].name, i.createULong(0L, this.f2962a.getByteOrder()));
        }
        for (int i11 = 0; i11 < ExifData.f2883i.length; i11++) {
            Iterator it = this.f2962a.b(i11).entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int size = ((i) ((Map.Entry) it.next()).getValue()).size();
                if (size > 4) {
                    i12 += size;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size2 = 8;
        for (int i13 = 0; i13 < ExifData.f2883i.length; i13++) {
            if (!this.f2962a.b(i13).isEmpty()) {
                iArr[i13] = size2;
                size2 += (this.f2962a.b(i13).size() * 12) + 6 + iArr2[i13];
            }
        }
        int i14 = size2 + 8;
        if (!this.f2962a.b(1).isEmpty()) {
            this.f2962a.b(0).put(ExifData.f2881g[1].name, i.createULong(iArr[1], this.f2962a.getByteOrder()));
        }
        if (!this.f2962a.b(2).isEmpty()) {
            this.f2962a.b(0).put(ExifData.f2881g[2].name, i.createULong(iArr[2], this.f2962a.getByteOrder()));
        }
        if (!this.f2962a.b(3).isEmpty()) {
            this.f2962a.b(1).put(ExifData.f2881g[3].name, i.createULong(iArr[3], this.f2962a.getByteOrder()));
        }
        cVar.writeUnsignedShort(i14);
        cVar.write(f2961g);
        cVar.writeShort(this.f2962a.getByteOrder() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.setByteOrder(this.f2962a.getByteOrder());
        cVar.writeUnsignedShort(42);
        cVar.writeUnsignedInt(8L);
        for (int i15 = 0; i15 < ExifData.f2883i.length; i15++) {
            if (!this.f2962a.b(i15).isEmpty()) {
                cVar.writeUnsignedShort(this.f2962a.b(i15).size());
                int size3 = iArr[i15] + 2 + (this.f2962a.b(i15).size() * 12) + 4;
                for (Map.Entry entry : this.f2962a.b(i15).entrySet()) {
                    int i16 = ((k) androidx.core.util.i.checkNotNull((k) ((HashMap) ExifData.b.f2892f.get(i15)).get(entry.getKey()), "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).number;
                    i iVar = (i) entry.getValue();
                    int size4 = iVar.size();
                    cVar.writeUnsignedShort(i16);
                    cVar.writeUnsignedShort(iVar.format);
                    cVar.writeInt(iVar.numberOfComponents);
                    if (size4 > 4) {
                        cVar.writeUnsignedInt(size3);
                        size3 += size4;
                    } else {
                        cVar.write(iVar.bytes);
                        if (size4 < 4) {
                            while (size4 < 4) {
                                cVar.writeByte(0);
                                size4++;
                            }
                        }
                    }
                }
                cVar.writeUnsignedInt(0L);
                Iterator it2 = this.f2962a.b(i15).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((i) ((Map.Entry) it2.next()).getValue()).bytes;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        cVar.setByteOrder(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x010a, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.j.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f2963b;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
