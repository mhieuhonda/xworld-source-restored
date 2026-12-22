package org.msgpack.core;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static /* synthetic */ long a(long j10, long j11) {
        long j12 = j10 / j11;
        return (j10 - (j11 * j12) != 0 && (((j10 ^ j11) >> 63) | 1) < 0) ? j12 - 1 : j12;
    }
}
