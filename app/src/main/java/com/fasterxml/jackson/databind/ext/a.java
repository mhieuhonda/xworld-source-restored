package com.fasterxml.jackson.databind.ext;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18096a;

    static {
        a aVar;
        try {
            aVar = (a) com.fasterxml.jackson.databind.util.g.createInstance(c.class, false);
        } catch (Throwable unused) {
            aVar = null;
        }
        f18096a = aVar;
    }

    public static a instance() {
        return f18096a;
    }

    public abstract Class<?> getClassJavaNioFilePath();

    public abstract com.fasterxml.jackson.databind.d getDeserializerForJavaNioFilePath(Class<?> cls);

    public abstract com.fasterxml.jackson.databind.g getSerializerForJavaNioFilePath(Class<?> cls);
}
