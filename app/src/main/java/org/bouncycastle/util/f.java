package org.bouncycastle.util;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    public static IllegalArgumentException illegalArgumentException(String str, Throwable th2) {
        return new IllegalArgumentException(str, th2);
    }

    public static IllegalStateException illegalStateException(String str, Throwable th2) {
        return new IllegalStateException(str, th2);
    }

    public static IOException ioException(String str, Throwable th2) {
        return new IOException(str, th2);
    }
}
