package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes6.dex */
public enum i2 {
    HTML(TJAdUnitConstants.String.HTML),
    NATIVE("native"),
    JAVASCRIPT("javascript");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22741a;

    i2(String str) {
        this.f22741a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f22741a;
    }
}
