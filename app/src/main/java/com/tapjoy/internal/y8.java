package com.tapjoy.internal;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class y8 implements g9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i9 f23439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OutputStream f23440b;

    public y8(i9 i9Var, OutputStream outputStream) {
        this.f23439a = i9Var;
        this.f23440b = outputStream;
    }

    @Override // com.tapjoy.internal.g9
    public void a(u8 u8Var, long j10) throws IOException {
        j9.a(u8Var.f23245b, 0L, j10);
        while (j10 > 0) {
            this.f23439a.a();
            d9 d9Var = u8Var.f23244a;
            int iMin = (int) Math.min(j10, d9Var.f22553c - d9Var.f22552b);
            this.f23440b.write(d9Var.f22551a, d9Var.f22552b, iMin);
            int i10 = d9Var.f22552b + iMin;
            d9Var.f22552b = i10;
            long j11 = iMin;
            j10 -= j11;
            u8Var.f23245b -= j11;
            if (i10 == d9Var.f22553c) {
                u8Var.f23244a = d9Var.a();
                e9.a(d9Var);
            }
        }
    }

    @Override // com.tapjoy.internal.g9, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23440b.close();
    }

    @Override // com.tapjoy.internal.g9, java.io.Flushable
    public void flush() throws IOException {
        this.f23440b.flush();
    }

    public String toString() {
        StringBuilder sbA = w1.a("sink(");
        sbA.append(this.f23440b);
        sbA.append(")");
        return sbA.toString();
    }
}
