package org.slf4j.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static c NULL = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f36555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f36556c;

    public c(String str) {
        this(str, null, null);
    }

    public Object[] getArgArray() {
        return this.f36556c;
    }

    public String getMessage() {
        return this.f36554a;
    }

    public Throwable getThrowable() {
        return this.f36555b;
    }

    public c(String str, Object[] objArr, Throwable th2) {
        this.f36554a = str;
        this.f36555b = th2;
        this.f36556c = objArr;
    }
}
