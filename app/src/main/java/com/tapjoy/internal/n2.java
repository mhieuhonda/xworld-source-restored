package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public enum n2 {
    NATIVE("native"),
    JAVASCRIPT("javascript"),
    NONE("none");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22948a;

    n2(String str) {
        this.f22948a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f22948a;
    }
}
