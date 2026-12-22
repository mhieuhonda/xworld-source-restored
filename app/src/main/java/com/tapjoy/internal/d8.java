package com.tapjoy.internal;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f22527a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer f22529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f22530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f22531e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g8 f22534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public short[] f22535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f22536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f22537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f22538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f22539m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f22540n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22541o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f22543q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f22544r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f22545s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f22546t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f22547u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f22548v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f22549w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f22550x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f22528b = new int[256];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22532f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22533g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f8 f22542p = new f8();

    public interface a {
    }

    public d8(a aVar) {
        this.f22543q = aVar;
    }

    public int a() {
        return this.f22542p.f22666c;
    }

    public final Bitmap b() {
        Bitmap bitmapA = ((i8) this.f22543q).a(this.f22549w, this.f22548v, this.f22550x ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0217 A[Catch: all -> 0x000f, TryCatch #2 {all -> 0x000f, blocks: (B:4:0x0003, B:6:0x000a, B:12:0x0014, B:17:0x001e, B:19:0x0032, B:21:0x003e, B:25:0x0047, B:27:0x004b, B:30:0x004f, B:32:0x0053, B:33:0x0061, B:35:0x0065, B:38:0x006b, B:41:0x0071, B:43:0x0075, B:45:0x007d, B:51:0x008c, B:48:0x0085, B:50:0x0089, B:53:0x0092, B:55:0x0096, B:56:0x009a, B:57:0x00b7, B:59:0x00cb, B:62:0x00d8, B:64:0x00de, B:65:0x00e2, B:67:0x00e6, B:68:0x00ea, B:70:0x00ee, B:71:0x00f4, B:73:0x0105, B:78:0x0130, B:81:0x0138, B:83:0x013c, B:84:0x013e, B:85:0x0140, B:86:0x0146, B:88:0x014d, B:100:0x018e, B:104:0x019c, B:107:0x01bd, B:111:0x01d0, B:117:0x01f2, B:119:0x0209, B:123:0x0217, B:124:0x0228, B:126:0x0242, B:130:0x0253, B:134:0x025f, B:89:0x015a, B:91:0x0163, B:92:0x0167, B:95:0x0184, B:97:0x0187, B:139:0x0294, B:140:0x029b, B:146:0x02b9, B:149:0x02bf, B:158:0x02d5, B:160:0x02dc, B:162:0x02e1, B:165:0x02ec, B:167:0x02f9, B:169:0x0300, B:199:0x03bd, B:204:0x03c9, B:200:0x03c0, B:203:0x03c6, B:170:0x0314, B:171:0x0323, B:173:0x0328, B:176:0x0331, B:178:0x033c, B:180:0x0358, B:183:0x0365, B:184:0x0368, B:186:0x036d, B:189:0x0374, B:191:0x037f, B:193:0x039d, B:197:0x03a9, B:205:0x03d6, B:206:0x03e9, B:208:0x03ed, B:214:0x03f8, B:216:0x03fc, B:217:0x0402, B:218:0x0411, B:61:0x00ce, B:24:0x0043, B:11:0x0012), top: B:230:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0228 A[Catch: all -> 0x000f, TryCatch #2 {all -> 0x000f, blocks: (B:4:0x0003, B:6:0x000a, B:12:0x0014, B:17:0x001e, B:19:0x0032, B:21:0x003e, B:25:0x0047, B:27:0x004b, B:30:0x004f, B:32:0x0053, B:33:0x0061, B:35:0x0065, B:38:0x006b, B:41:0x0071, B:43:0x0075, B:45:0x007d, B:51:0x008c, B:48:0x0085, B:50:0x0089, B:53:0x0092, B:55:0x0096, B:56:0x009a, B:57:0x00b7, B:59:0x00cb, B:62:0x00d8, B:64:0x00de, B:65:0x00e2, B:67:0x00e6, B:68:0x00ea, B:70:0x00ee, B:71:0x00f4, B:73:0x0105, B:78:0x0130, B:81:0x0138, B:83:0x013c, B:84:0x013e, B:85:0x0140, B:86:0x0146, B:88:0x014d, B:100:0x018e, B:104:0x019c, B:107:0x01bd, B:111:0x01d0, B:117:0x01f2, B:119:0x0209, B:123:0x0217, B:124:0x0228, B:126:0x0242, B:130:0x0253, B:134:0x025f, B:89:0x015a, B:91:0x0163, B:92:0x0167, B:95:0x0184, B:97:0x0187, B:139:0x0294, B:140:0x029b, B:146:0x02b9, B:149:0x02bf, B:158:0x02d5, B:160:0x02dc, B:162:0x02e1, B:165:0x02ec, B:167:0x02f9, B:169:0x0300, B:199:0x03bd, B:204:0x03c9, B:200:0x03c0, B:203:0x03c6, B:170:0x0314, B:171:0x0323, B:173:0x0328, B:176:0x0331, B:178:0x033c, B:180:0x0358, B:183:0x0365, B:184:0x0368, B:186:0x036d, B:189:0x0374, B:191:0x037f, B:193:0x039d, B:197:0x03a9, B:205:0x03d6, B:206:0x03e9, B:208:0x03ed, B:214:0x03f8, B:216:0x03fc, B:217:0x0402, B:218:0x0411, B:61:0x00ce, B:24:0x0043, B:11:0x0012), top: B:230:0x0003 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0217 -> B:120:0x0211). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized android.graphics.Bitmap c() {
        /*
            Method dump skipped, instruction units count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.d8.c():android.graphics.Bitmap");
    }

    public final int d() {
        try {
            e();
            byte[] bArr = this.f22531e;
            int i10 = this.f22533g;
            this.f22533g = i10 + 1;
            return bArr[i10] & 255;
        } catch (Exception unused) {
            this.f22546t = 1;
            return 0;
        }
    }

    public final void e() {
        if (this.f22532f > this.f22533g) {
            return;
        }
        if (this.f22531e == null) {
            this.f22531e = ((i8) this.f22543q).a(16384);
        }
        this.f22533g = 0;
        int iMin = Math.min(this.f22529c.remaining(), 16384);
        this.f22532f = iMin;
        this.f22529c.get(this.f22531e, 0, iMin);
    }

    public boolean a(int i10) {
        if (i10 < -1 || i10 >= this.f22542p.f22666c) {
            return false;
        }
        this.f22540n = i10;
        return true;
    }

    public synchronized void a(f8 f8Var, byte[] bArr) {
        a(f8Var, ByteBuffer.wrap(bArr));
    }

    public synchronized void a(f8 f8Var, ByteBuffer byteBuffer) {
        a(f8Var, byteBuffer, 1);
    }

    public synchronized void a(f8 f8Var, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 > 0) {
                int iHighestOneBit = Integer.highestOneBit(i10);
                this.f22546t = 0;
                this.f22542p = f8Var;
                this.f22550x = false;
                this.f22540n = -1;
                this.f22541o = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f22529c = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f22529c.order(ByteOrder.LITTLE_ENDIAN);
                this.f22545s = false;
                Iterator<e8> it = f8Var.f22668e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next().f22637g == 3) {
                        this.f22545s = true;
                        break;
                    }
                }
                this.f22547u = iHighestOneBit;
                int i11 = f8Var.f22669f;
                this.f22549w = i11 / iHighestOneBit;
                int i12 = f8Var.f22670g;
                this.f22548v = i12 / iHighestOneBit;
                this.f22538l = ((i8) this.f22543q).a(i11 * i12);
                this.f22539m = ((i8) this.f22543q).b(this.f22549w * this.f22548v);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized int a(byte[] bArr) {
        try {
            if (this.f22534h == null) {
                this.f22534h = new g8();
            }
            f8 f8VarB = this.f22534h.a(bArr).b();
            this.f22542p = f8VarB;
            if (bArr != null) {
                a(f8VarB, bArr);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f22546t;
    }

    public final void a(int[] iArr, e8 e8Var, int i10) {
        int i11 = e8Var.f22634d;
        int i12 = this.f22547u;
        int i13 = i11 / i12;
        int i14 = e8Var.f22632b / i12;
        int i15 = e8Var.f22633c / i12;
        int i16 = e8Var.f22631a / i12;
        int i17 = this.f22549w;
        int i18 = (i14 * i17) + i16;
        int i19 = (i13 * i17) + i18;
        while (i18 < i19) {
            int i20 = i18 + i15;
            for (int i21 = i18; i21 < i20; i21++) {
                iArr[i21] = i10;
            }
            i18 += this.f22549w;
        }
    }
}
