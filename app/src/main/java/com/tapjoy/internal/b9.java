package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class b9 implements v8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8 f22446a = new u8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g9 f22447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22448c;

    public b9(g9 g9Var) {
        if (g9Var == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.f22447b = g9Var;
    }

    @Override // com.tapjoy.internal.g9
    public void a(u8 u8Var, long j10) {
        if (this.f22448c) {
            throw new IllegalStateException("closed");
        }
        this.f22446a.a(u8Var, j10);
        a();
    }

    @Override // com.tapjoy.internal.g9, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f22448c) {
            return;
        }
        try {
            u8 u8Var = this.f22446a;
            long j10 = u8Var.f23245b;
            if (j10 > 0) {
                this.f22447b.a(u8Var, j10);
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f22447b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f22448c = true;
        if (th == null) {
            return;
        }
        j9.a(th);
        throw null;
    }

    @Override // com.tapjoy.internal.g9, java.io.Flushable
    public void flush() {
        if (this.f22448c) {
            throw new IllegalStateException("closed");
        }
        u8 u8Var = this.f22446a;
        long j10 = u8Var.f23245b;
        if (j10 > 0) {
            this.f22447b.a(u8Var, j10);
        }
        this.f22447b.flush();
    }

    public String toString() {
        StringBuilder sbA = w1.a("buffer(");
        sbA.append(this.f22447b);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // com.tapjoy.internal.v8
    public v8 writeByte(int i10) {
        if (this.f22448c) {
            throw new IllegalStateException("closed");
        }
        this.f22446a.writeByte(i10);
        return a();
    }

    @Override // com.tapjoy.internal.v8
    public v8 a(x8 x8Var) {
        if (!this.f22448c) {
            this.f22446a.a(x8Var);
            return a();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.tapjoy.internal.v8
    public v8 a(String str) {
        if (!this.f22448c) {
            this.f22446a.a(str);
            return a();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.tapjoy.internal.v8
    public v8 a(int i10) {
        if (!this.f22448c) {
            this.f22446a.a(i10);
            return a();
        }
        throw new IllegalStateException("closed");
    }

    @Override // com.tapjoy.internal.v8
    public v8 a(long j10) {
        if (!this.f22448c) {
            this.f22446a.a(j10);
            return a();
        }
        throw new IllegalStateException("closed");
    }

    public v8 a() {
        if (!this.f22448c) {
            u8 u8Var = this.f22446a;
            long j10 = u8Var.f23245b;
            if (j10 == 0) {
                j10 = 0;
            } else {
                d9 d9Var = u8Var.f23244a.f22557g;
                int i10 = d9Var.f22553c;
                if (i10 < 8192 && d9Var.f22555e) {
                    j10 -= (long) (i10 - d9Var.f22552b);
                }
            }
            if (j10 > 0) {
                this.f22447b.a(u8Var, j10);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }
}
