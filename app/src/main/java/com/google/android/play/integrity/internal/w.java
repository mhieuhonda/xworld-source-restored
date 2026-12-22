package com.google.android.play.integrity.internal;

import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class w extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t f18748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ae f18749c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ae aeVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, t tVar) {
        super(taskCompletionSource);
        this.f18747a = taskCompletionSource2;
        this.f18748b = tVar;
        Objects.requireNonNull(aeVar);
        this.f18749c = aeVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        ae aeVar = this.f18749c;
        synchronized (aeVar.f18710g) {
            try {
                ae.p(aeVar, this.f18747a);
                if (aeVar.f18716m.getAndIncrement() > 0) {
                    aeVar.f18706c.d("Already connected to the service.", new Object[0]);
                }
                ae.r(aeVar, this.f18748b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
