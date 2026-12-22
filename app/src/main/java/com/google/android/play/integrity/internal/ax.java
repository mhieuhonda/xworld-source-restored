package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class ax implements aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18739a;

    private ax(Object obj) {
        this.f18739a = obj;
    }

    public static aw b(Object obj) {
        if (obj != null) {
            return new ax(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final Object a() {
        return this.f18739a;
    }
}
