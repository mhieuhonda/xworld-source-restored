package com.tapjoy.internal;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes6.dex */
public interface g9 extends Closeable, Flushable {
    void a(u8 u8Var, long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
