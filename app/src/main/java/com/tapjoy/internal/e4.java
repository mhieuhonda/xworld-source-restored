package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v8 f22574a;

    public e4(v8 v8Var) {
        this.f22574a = v8Var;
    }

    public static int b(int i10, z3 z3Var) {
        return (i10 << 3) | z3Var.f23453a;
    }

    public static int c(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int d(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public void a(int i10, z3 z3Var) {
        b((i10 << 3) | z3Var.f23453a);
    }

    public static long c(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int d(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public void b(int i10) {
        while ((i10 & (-128)) != 0) {
            this.f22574a.writeByte((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f22574a.writeByte(i10);
    }

    public void a(x8 x8Var) {
        this.f22574a.a(x8Var);
    }

    public void a(int i10) {
        this.f22574a.a(i10);
    }

    public void b(long j10) {
        while (((-128) & j10) != 0) {
            this.f22574a.writeByte((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f22574a.writeByte((int) j10);
    }

    public void a(long j10) {
        this.f22574a.a(j10);
    }
}
