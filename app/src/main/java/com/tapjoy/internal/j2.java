package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public enum j2 {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    HTML_DISPLAY("htmlDisplay"),
    NATIVE_DISPLAY("nativeDisplay"),
    VIDEO("video"),
    AUDIO("audio");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22815a;

    j2(String str) {
        this.f22815a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f22815a;
    }
}
