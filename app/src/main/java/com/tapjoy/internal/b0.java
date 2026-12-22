package com.tapjoy.internal;

import io.ipfs.multibase.CharEncoding;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f22378a;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        f22378a = Charset.forName("UTF-8");
        Charset.forName(CharEncoding.UTF_16BE);
        Charset.forName(CharEncoding.UTF_16LE);
        Charset.forName("UTF-16");
    }
}
