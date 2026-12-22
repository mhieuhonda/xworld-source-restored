package com.tapjoy.internal;

import com.google.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w8 f22509a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22512d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z3 f22516h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22510b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22511c = LongCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22513e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22514f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f22515g = -1;

    public d4(w8 w8Var) {
        this.f22509a = w8Var;
    }

    public void a(long j10) throws IOException {
        if (this.f22513e != 6) {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
        int i10 = this.f22512d - 1;
        this.f22512d = i10;
        if (i10 < 0 || this.f22515g != -1) {
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        if (this.f22510b == this.f22511c || i10 == 0) {
            this.f22511c = j10;
            return;
        }
        StringBuilder sbA = w1.a("Expected to end at ");
        sbA.append(this.f22511c);
        sbA.append(" but was ");
        sbA.append(this.f22510b);
        throw new IOException(sbA.toString());
    }

    public long b() throws IOException {
        if (this.f22513e != 2) {
            throw new IllegalStateException("Unexpected call to beginMessage()");
        }
        int i10 = this.f22512d + 1;
        this.f22512d = i10;
        if (i10 > 65) {
            throw new IOException("Wire recursion limit exceeded");
        }
        long j10 = this.f22515g;
        this.f22515g = -1L;
        this.f22513e = 6;
        return j10;
    }

    public final int c() throws ProtocolException {
        int i10;
        this.f22510b++;
        byte b10 = this.f22509a.readByte();
        if (b10 >= 0) {
            return b10;
        }
        int i11 = b10 & 127;
        this.f22510b++;
        byte b11 = this.f22509a.readByte();
        if (b11 >= 0) {
            i10 = b11 << 7;
        } else {
            i11 |= (b11 & 127) << 7;
            this.f22510b++;
            byte b12 = this.f22509a.readByte();
            if (b12 >= 0) {
                i10 = b12 << Ascii.SO;
            } else {
                i11 |= (b12 & 127) << 14;
                this.f22510b++;
                byte b13 = this.f22509a.readByte();
                if (b13 < 0) {
                    int i12 = i11 | ((b13 & 127) << 21);
                    this.f22510b++;
                    byte b14 = this.f22509a.readByte();
                    int i13 = i12 | (b14 << Ascii.FS);
                    if (b14 < 0) {
                        for (int i14 = 0; i14 < 5; i14++) {
                            this.f22510b++;
                            if (this.f22509a.readByte() < 0) {
                            }
                        }
                        throw new ProtocolException("Malformed VARINT");
                    }
                    return i13;
                }
                i10 = b13 << Ascii.NAK;
            }
        }
        return i11 | i10;
    }

    public int d() throws IOException {
        int i10 = this.f22513e;
        if (i10 == 7) {
            this.f22513e = 2;
            return this.f22514f;
        }
        if (i10 != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.f22510b < this.f22511c && !this.f22509a.c()) {
            int iC = c();
            if (iC == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i11 = iC >> 3;
            this.f22514f = i11;
            int i12 = iC & 7;
            if (i12 == 0) {
                this.f22516h = z3.VARINT;
                this.f22513e = 0;
                return i11;
            }
            if (i12 == 1) {
                this.f22516h = z3.FIXED64;
                this.f22513e = 1;
                return i11;
            }
            if (i12 == 2) {
                this.f22516h = z3.LENGTH_DELIMITED;
                this.f22513e = 2;
                int iC2 = c();
                if (iC2 < 0) {
                    throw new ProtocolException("Negative length: " + iC2);
                }
                if (this.f22515g != -1) {
                    throw new IllegalStateException();
                }
                long j10 = this.f22511c;
                this.f22515g = j10;
                long j11 = this.f22510b + ((long) iC2);
                this.f22511c = j11;
                if (j11 <= j10) {
                    return this.f22514f;
                }
                throw new EOFException();
            }
            if (i12 != 3) {
                if (i12 == 4) {
                    throw new ProtocolException("Unexpected end group");
                }
                if (i12 == 5) {
                    this.f22516h = z3.FIXED32;
                    this.f22513e = 5;
                    return i11;
                }
                throw new ProtocolException("Unexpected field encoding: " + i12);
            }
            b(i11);
        }
        return -1;
    }

    public int e() throws IOException {
        int i10 = this.f22513e;
        if (i10 != 5 && i10 != 2) {
            StringBuilder sbA = w1.a("Expected FIXED32 or LENGTH_DELIMITED but was ");
            sbA.append(this.f22513e);
            throw new ProtocolException(sbA.toString());
        }
        this.f22509a.d(4L);
        this.f22510b += 4;
        int iA = this.f22509a.a();
        a(5);
        return iA;
    }

    public long f() throws IOException {
        int i10 = this.f22513e;
        if (i10 != 1 && i10 != 2) {
            StringBuilder sbA = w1.a("Expected FIXED64 or LENGTH_DELIMITED but was ");
            sbA.append(this.f22513e);
            throw new ProtocolException(sbA.toString());
        }
        this.f22509a.d(8L);
        this.f22510b += 8;
        long jB = this.f22509a.b();
        a(1);
        return jB;
    }

    public int g() {
        int i10 = this.f22513e;
        if (i10 == 0 || i10 == 2) {
            int iC = c();
            a(0);
            return iC;
        }
        StringBuilder sbA = w1.a("Expected VARINT or LENGTH_DELIMITED but was ");
        sbA.append(this.f22513e);
        throw new ProtocolException(sbA.toString());
    }

    public long h() {
        int i10 = this.f22513e;
        if (i10 != 0 && i10 != 2) {
            StringBuilder sbA = w1.a("Expected VARINT or LENGTH_DELIMITED but was ");
            sbA.append(this.f22513e);
            throw new ProtocolException(sbA.toString());
        }
        long j10 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            this.f22510b++;
            byte b10 = this.f22509a.readByte();
            j10 |= ((long) (b10 & 127)) << i11;
            if ((b10 & 128) == 0) {
                a(0);
                return j10;
            }
        }
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    public final void a(int i10) throws IOException {
        if (this.f22513e == i10) {
            this.f22513e = 6;
            return;
        }
        long j10 = this.f22510b;
        long j11 = this.f22511c;
        if (j10 > j11) {
            StringBuilder sbA = w1.a("Expected to end at ");
            sbA.append(this.f22511c);
            sbA.append(" but was ");
            sbA.append(this.f22510b);
            throw new IOException(sbA.toString());
        }
        if (j10 == j11) {
            this.f22511c = this.f22515g;
            this.f22515g = -1L;
            this.f22513e = 6;
            return;
        }
        this.f22513e = 7;
    }

    public final void b(int i10) throws IOException {
        while (this.f22510b < this.f22511c && !this.f22509a.c()) {
            int iC = c();
            if (iC == 0) {
                throw new ProtocolException("Unexpected tag 0");
            }
            int i11 = iC >> 3;
            int i12 = iC & 7;
            if (i12 == 0) {
                this.f22513e = 0;
                h();
            } else if (i12 == 1) {
                this.f22513e = 1;
                f();
            } else if (i12 == 2) {
                long jC = c();
                this.f22510b += jC;
                this.f22509a.skip(jC);
            } else if (i12 == 3) {
                b(i11);
            } else if (i12 == 4) {
                if (i11 != i10) {
                    throw new ProtocolException("Unexpected end group");
                }
                return;
            } else if (i12 == 5) {
                this.f22513e = 5;
                e();
            } else {
                throw new ProtocolException("Unexpected field encoding: " + i12);
            }
        }
        throw new EOFException();
    }

    public final long a() {
        if (this.f22513e == 2) {
            long j10 = this.f22511c - this.f22510b;
            this.f22509a.d(j10);
            this.f22513e = 6;
            this.f22510b = this.f22511c;
            this.f22511c = this.f22515g;
            this.f22515g = -1L;
            return j10;
        }
        StringBuilder sbA = w1.a("Expected LENGTH_DELIMITED but was ");
        sbA.append(this.f22513e);
        throw new ProtocolException(sbA.toString());
    }
}
