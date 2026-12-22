package io.adjoe.protection.core;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f27451b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f27452a = new c();

    private b() {
    }

    public static b a() {
        if (f27451b == null) {
            f27451b = new b();
        }
        return f27451b;
    }

    public final h<?> b(Runnable runnable) {
        a aVar = a.IO;
        h<?> hVar = new h<>(runnable);
        a(aVar).submit(hVar);
        return hVar;
    }

    public final void c(Runnable runnable) {
        a(a.MAIN).execute(runnable);
    }

    public final h a(Runnable runnable) {
        a aVar = a.NETWORK;
        h hVar = new h(runnable);
        a(aVar).submit(hVar);
        return hVar;
    }

    public final h a(Callable callable, final f fVar) {
        final a aVar = a.NETWORK;
        final a aVar2 = a.MAIN;
        final h hVar = new h(callable);
        a(aVar).execute(new Runnable() { // from class: io.adjoe.protection.core.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f27492a.a(hVar, aVar, aVar2, fVar);
            }
        });
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, a aVar, a aVar2, f fVar) {
        try {
            hVar.run();
            a(aVar, aVar2, hVar.get(), (f<Object>) fVar);
        } catch (Exception e10) {
            a(aVar, aVar2, e10, fVar);
        }
    }

    public final void a(Runnable runnable, long j10) {
        ((c) this.f27452a).d().schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    public final ExecutorService a(a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return ((c) this.f27452a).c();
        }
        if (iOrdinal != 2) {
            return ((c) this.f27452a).a();
        }
        return ((c) this.f27452a).b();
    }

    private <T> void a(a aVar, a aVar2, final T t10, final f<T> fVar) {
        if (fVar == null) {
            return;
        }
        if (aVar == aVar2) {
            fVar.a(t10);
        }
        a(aVar2).execute(new Runnable() { // from class: io.adjoe.protection.core.z
            @Override // java.lang.Runnable
            public final void run() {
                fVar.a(t10);
            }
        });
    }

    private <T> void a(a aVar, a aVar2, final Exception exc, final f<T> fVar) {
        if (fVar == null) {
            return;
        }
        if (aVar == aVar2) {
            fVar.onFailure(exc);
        }
        a(aVar2).execute(new Runnable() { // from class: io.adjoe.protection.core.a0
            @Override // java.lang.Runnable
            public final void run() {
                fVar.onFailure(exc);
            }
        });
    }
}
