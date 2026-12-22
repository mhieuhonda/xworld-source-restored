package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f18240b;

    public k(Object obj, k kVar) {
        this.f18239a = obj;
        this.f18240b = kVar;
    }

    public static <ST> boolean contains(k kVar, ST st) {
        while (kVar != null) {
            if (kVar.value() == st) {
                return true;
            }
            kVar = kVar.next();
        }
        return false;
    }

    public void linkNext(k kVar) {
        if (this.f18240b != null) {
            throw new IllegalStateException();
        }
        this.f18240b = kVar;
    }

    public k next() {
        return this.f18240b;
    }

    public Object value() {
        return this.f18239a;
    }
}
