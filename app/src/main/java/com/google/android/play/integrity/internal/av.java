package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class av implements az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f18736a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile az f18737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f18738c = f18736a;

    private av(az azVar) {
        this.f18737b = azVar;
    }

    public static az b(az azVar) {
        return azVar instanceof av ? azVar : new av(azVar);
    }

    private final synchronized Object c() {
        try {
            Object obj = this.f18738c;
            Object obj2 = f18736a;
            if (obj != obj2) {
                return obj;
            }
            Object objA = this.f18737b.a();
            Object obj3 = this.f18738c;
            if (obj3 != obj2 && obj3 != objA) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
            }
            this.f18738c = objA;
            this.f18737b = null;
            return objA;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.play.integrity.internal.bb, com.google.android.play.integrity.internal.ba
    public final Object a() {
        Object obj = this.f18738c;
        return obj == f18736a ? c() : obj;
    }
}
