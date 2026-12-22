package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public enum z3 {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23453a;

    z3(int i10) {
        this.f23453a = i10;
    }

    public b4<?> a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return b4.f22394h;
        }
        if (iOrdinal == 1) {
            return b4.f22395i;
        }
        if (iOrdinal == 2) {
            return b4.f22398l;
        }
        if (iOrdinal == 3) {
            return b4.f22392f;
        }
        throw new AssertionError();
    }
}
