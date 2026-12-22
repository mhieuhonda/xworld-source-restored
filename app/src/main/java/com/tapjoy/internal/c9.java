package com.tapjoy.internal;

import java.io.EOFException;

/* JADX INFO: loaded from: classes6.dex */
public final class c9 implements w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u8 f22502a = new u8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h9 f22503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22504c;

    public c9(h9 h9Var) {
        if (h9Var == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.f22503b = h9Var;
    }

    @Override // com.tapjoy.internal.w8
    public int a() throws EOFException {
        d(4L);
        return this.f22502a.a();
    }

    @Override // com.tapjoy.internal.h9
    public long b(u8 u8Var, long j10) {
        if (u8Var == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        if (this.f22504c) {
            throw new IllegalStateException("closed");
        }
        u8 u8Var2 = this.f22502a;
        if (u8Var2.f23245b == 0 && this.f22503b.b(u8Var2, 8192L) == -1) {
            return -1L;
        }
        return this.f22502a.b(u8Var, Math.min(j10, this.f22502a.f23245b));
    }

    @Override // com.tapjoy.internal.w8
    public boolean c() {
        if (this.f22504c) {
            throw new IllegalStateException("closed");
        }
        return this.f22502a.c() && this.f22503b.b(this.f22502a, 8192L) == -1;
    }

    @Override // com.tapjoy.internal.h9, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f22504c) {
            return;
        }
        this.f22504c = true;
        this.f22503b.close();
        this.f22502a.d();
    }

    @Override // com.tapjoy.internal.w8
    public void d(long j10) throws EOFException {
        u8 u8Var;
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        if (this.f22504c) {
            throw new IllegalStateException("closed");
        }
        do {
            u8Var = this.f22502a;
            if (u8Var.f23245b >= j10) {
                return;
            }
        } while (this.f22503b.b(u8Var, 8192L) != -1);
        throw new EOFException();
    }

    @Override // com.tapjoy.internal.w8
    public byte readByte() throws EOFException {
        d(1L);
        return this.f22502a.readByte();
    }

    @Override // com.tapjoy.internal.w8
    public void skip(long j10) throws EOFException {
        if (this.f22504c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            u8 u8Var = this.f22502a;
            if (u8Var.f23245b == 0 && this.f22503b.b(u8Var, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f22502a.f23245b);
            this.f22502a.skip(jMin);
            j10 -= jMin;
        }
    }

    public String toString() {
        StringBuilder sbA = w1.a("buffer(");
        sbA.append(this.f22503b);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // com.tapjoy.internal.w8
    public String c(long j10) throws EOFException {
        d(j10);
        return this.f22502a.c(j10);
    }

    @Override // com.tapjoy.internal.w8
    public x8 b(long j10) throws EOFException {
        d(j10);
        return this.f22502a.b(j10);
    }

    @Override // com.tapjoy.internal.w8
    public long b() throws EOFException {
        d(8L);
        return this.f22502a.b();
    }
}
