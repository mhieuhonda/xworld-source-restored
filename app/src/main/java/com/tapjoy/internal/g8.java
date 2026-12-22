package com.tapjoy.internal;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class g8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f22698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f8 f22699c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f22697a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22700d = 0;

    public g8 a(byte[] bArr) {
        if (bArr == null) {
            this.f22698b = null;
            this.f22699c.f22665b = 2;
            return this;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f22698b = null;
        Arrays.fill(this.f22697a, (byte) 0);
        this.f22699c = new f8();
        this.f22700d = 0;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBufferWrap.asReadOnlyBuffer();
        this.f22698b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f22698b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public f8 b() {
        if (this.f22698b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f22699c;
        }
        String string = "";
        for (int i10 = 0; i10 < 6; i10++) {
            StringBuilder sbA = w1.a(string);
            sbA.append((char) c());
            string = sbA.toString();
        }
        if (string.startsWith("GIF")) {
            this.f22699c.f22669f = e();
            this.f22699c.f22670g = e();
            int iC = c();
            f8 f8Var = this.f22699c;
            f8Var.f22671h = (iC & 128) != 0;
            f8Var.f22672i = 2 << (iC & 7);
            f8Var.f22673j = c();
            this.f22699c.f22674k = c();
            if (this.f22699c.f22671h && !a()) {
                f8 f8Var2 = this.f22699c;
                f8Var2.f22664a = a(f8Var2.f22672i);
                f8 f8Var3 = this.f22699c;
                f8Var3.f22675l = f8Var3.f22664a[f8Var3.f22673j];
            }
        } else {
            this.f22699c.f22665b = 1;
        }
        if (!a()) {
            boolean z10 = false;
            while (!z10 && !a() && this.f22699c.f22666c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.f22699c.f22667d = new e8();
                        c();
                        int iC4 = c();
                        e8 e8Var = this.f22699c.f22667d;
                        int i11 = (iC4 & 28) >> 2;
                        e8Var.f22637g = i11;
                        if (i11 == 0) {
                            e8Var.f22637g = 1;
                        }
                        e8Var.f22636f = (iC4 & 1) != 0;
                        int iE = e();
                        if (iE < 2) {
                            iE = 10;
                        }
                        e8 e8Var2 = this.f22699c.f22667d;
                        e8Var2.f22639i = iE * 10;
                        e8Var2.f22638h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        String string2 = "";
                        for (int i12 = 0; i12 < 11; i12++) {
                            StringBuilder sbA2 = w1.a(string2);
                            sbA2.append((char) this.f22697a[i12]);
                            string2 = sbA2.toString();
                        }
                        if (string2.equals("NETSCAPE2.0")) {
                            do {
                                d();
                                byte[] bArr = this.f22697a;
                                if (bArr[0] == 1) {
                                    int i13 = bArr[1] & 255;
                                    int i14 = bArr[2] & 255;
                                    f8 f8Var4 = this.f22699c;
                                    int i15 = (i14 << 8) | i13;
                                    f8Var4.f22676m = i15;
                                    if (i15 == 0) {
                                        f8Var4.f22676m = -1;
                                    }
                                }
                                if (this.f22700d > 0) {
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    f8 f8Var5 = this.f22699c;
                    if (f8Var5.f22667d == null) {
                        f8Var5.f22667d = new e8();
                    }
                    this.f22699c.f22667d.f22631a = e();
                    this.f22699c.f22667d.f22632b = e();
                    this.f22699c.f22667d.f22633c = e();
                    this.f22699c.f22667d.f22634d = e();
                    int iC5 = c();
                    boolean z11 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    e8 e8Var3 = this.f22699c.f22667d;
                    e8Var3.f22635e = (iC5 & 64) != 0;
                    if (z11) {
                        e8Var3.f22641k = a(iPow);
                    } else {
                        e8Var3.f22641k = null;
                    }
                    this.f22699c.f22667d.f22640j = this.f22698b.position();
                    c();
                    f();
                    if (!a()) {
                        f8 f8Var6 = this.f22699c;
                        f8Var6.f22666c++;
                        f8Var6.f22668e.add(f8Var6.f22667d);
                    }
                } else if (iC2 != 59) {
                    this.f22699c.f22665b = 1;
                } else {
                    z10 = true;
                }
            }
            f8 f8Var7 = this.f22699c;
            if (f8Var7.f22666c < 0) {
                f8Var7.f22665b = 1;
            }
        }
        return this.f22699c;
    }

    public final int c() {
        try {
            return this.f22698b.get() & 255;
        } catch (Exception unused) {
            this.f22699c.f22665b = 1;
            return 0;
        }
    }

    public final int d() {
        int iC = c();
        this.f22700d = iC;
        int i10 = 0;
        if (iC > 0) {
            while (true) {
                try {
                    int i11 = this.f22700d;
                    if (i10 >= i11) {
                        break;
                    }
                    int i12 = i11 - i10;
                    this.f22698b.get(this.f22697a, i10, i12);
                    i10 += i12;
                } catch (Exception unused) {
                    this.f22699c.f22665b = 1;
                }
            }
        }
        return i10;
    }

    public final int e() {
        return this.f22698b.getShort();
    }

    public final void f() {
        int iC;
        do {
            try {
                iC = c();
                ByteBuffer byteBuffer = this.f22698b;
                byteBuffer.position(byteBuffer.position() + iC);
            } catch (IllegalArgumentException unused) {
                return;
            }
        } while (iC > 0);
    }

    public final int[] a(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f22698b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            this.f22699c.f22665b = 1;
            return iArr;
        }
    }

    public final boolean a() {
        return this.f22699c.f22665b != 0;
    }
}
