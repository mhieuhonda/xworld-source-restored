package com.google.crypto.tink.internal;

import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
final class BuildDispatchedCode {
    private BuildDispatchedCode() {
    }

    public static Integer getApiLevel() {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }
}
