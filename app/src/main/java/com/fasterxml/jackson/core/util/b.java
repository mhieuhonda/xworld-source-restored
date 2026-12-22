package com.fasterxml.jackson.core.util;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final String SYSTEM_PROPERTY_TRACK_REUSABLE_BUFFERS = "com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers";
    protected static final ThreadLocal<SoftReference<a>> _recyclerRef;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f18000a;

    static {
        boolean zEquals;
        try {
            zEquals = "true".equals(System.getProperty(SYSTEM_PROPERTY_TRACK_REUSABLE_BUFFERS));
        } catch (SecurityException unused) {
            zEquals = false;
        }
        f18000a = zEquals ? j.instance() : null;
        _recyclerRef = new ThreadLocal<>();
    }

    @Deprecated
    public static byte[] encodeAsUTF8(String str) {
        return com.fasterxml.jackson.core.io.e.getInstance().encodeAsUTF8(str);
    }

    public static a getBufferRecycler() {
        ThreadLocal<SoftReference<a>> threadLocal = _recyclerRef;
        SoftReference<a> softReference = threadLocal.get();
        a aVar = softReference == null ? null : softReference.get();
        if (aVar == null) {
            aVar = new a();
            j jVar = f18000a;
            threadLocal.set(jVar != null ? jVar.wrapAndTrack(aVar) : new SoftReference<>(aVar));
        }
        return aVar;
    }

    @Deprecated
    public static com.fasterxml.jackson.core.io.e getJsonStringEncoder() {
        return com.fasterxml.jackson.core.io.e.getInstance();
    }

    @Deprecated
    public static char[] quoteAsJsonText(String str) {
        return com.fasterxml.jackson.core.io.e.getInstance().quoteAsString(str);
    }

    @Deprecated
    public static byte[] quoteAsJsonUTF8(String str) {
        return com.fasterxml.jackson.core.io.e.getInstance().quoteAsUTF8(str);
    }

    public static int releaseBuffers() {
        j jVar = f18000a;
        if (jVar != null) {
            return jVar.releaseBuffers();
        }
        return -1;
    }

    @Deprecated
    public static void quoteAsJsonText(CharSequence charSequence, StringBuilder sb2) {
        com.fasterxml.jackson.core.io.e.getInstance().quoteAsString(charSequence, sb2);
    }
}
