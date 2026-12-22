package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class z8 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i9 f23490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputStream f23491b;

    public z8(i9 i9Var, InputStream inputStream) {
        this.f23490a = i9Var;
        this.f23491b = inputStream;
    }

    @Override // com.tapjoy.internal.h9
    public long b(u8 u8Var, long j10) throws IOException {
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            this.f23490a.a();
            d9 d9VarB = u8Var.b(1);
            int i10 = this.f23491b.read(d9VarB.f22551a, d9VarB.f22553c, (int) Math.min(j10, 8192 - d9VarB.f22553c));
            if (i10 == -1) {
                return -1L;
            }
            d9VarB.f22553c += i10;
            long j11 = i10;
            u8Var.f23245b += j11;
            return j11;
        } catch (AssertionError e10) {
            if (a9.a(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // com.tapjoy.internal.h9, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23491b.close();
    }

    public String toString() {
        StringBuilder sbA = w1.a("source(");
        sbA.append(this.f23491b);
        sbA.append(")");
        return sbA.toString();
    }
}
