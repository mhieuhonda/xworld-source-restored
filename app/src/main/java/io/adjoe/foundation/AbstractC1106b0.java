package io.adjoe.foundation;

import io.adjoe.logger.LogTag;

/* JADX INFO: renamed from: io.adjoe.foundation.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1106b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f27002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LogTag f27003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LogTag f27004c;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i10 = 2;
        LogTag logTag = new LogTag("Passkey", null, i10, 0 == true ? 1 : 0);
        f27002a = new LogTag("Registration", logTag);
        f27003b = new LogTag("Login", logTag);
        f27004c = new LogTag("Repository", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
    }
}
