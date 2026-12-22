package com.google.android.play.integrity.internal;

import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class x extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f18750a;

    public x(ae aeVar) {
        Objects.requireNonNull(aeVar);
        this.f18750a = aeVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        ae aeVar = this.f18750a;
        synchronized (aeVar.f18710g) {
            try {
                if (aeVar.f18716m.get() > 0 && aeVar.f18716m.decrementAndGet() > 0) {
                    aeVar.f18706c.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (aeVar.f18718o != null) {
                    aeVar.f18706c.d("Unbind from service.", new Object[0]);
                    aeVar.f18705b.unbindService(aeVar.f18717n);
                    aeVar.f18711h = false;
                    aeVar.f18718o = null;
                    aeVar.f18717n = null;
                }
                aeVar.x();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
