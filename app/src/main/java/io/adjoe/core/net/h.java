package io.adjoe.core.net;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile h f26151b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f26152a = new i();

    public final v5 a(Callable callable, final p pVar) {
        final g gVar = g.NETWORK;
        final g gVar2 = g.MAIN;
        final v5 v5Var = new v5(callable);
        a(gVar).execute(new Runnable() { // from class: db.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f24086a.a(v5Var, gVar, gVar2, pVar);
            }
        });
        return v5Var;
    }

    public final /* synthetic */ void a(v5 v5Var, g gVar, g gVar2, p pVar) {
        try {
            v5Var.run();
            a(gVar, gVar2, v5Var.get(), pVar);
        } catch (Exception e10) {
            a(gVar, gVar2, e10, pVar);
        }
    }

    public final ExecutorService a(g gVar) {
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            this.f26152a.getClass();
            return i.f26192a;
        }
        if (iOrdinal != 2) {
            this.f26152a.getClass();
            return i.f26193b;
        }
        this.f26152a.getClass();
        return i.f26194c;
    }

    public final void a(g gVar, g gVar2, final Object obj, final p pVar) {
        if (pVar == null) {
            return;
        }
        if (gVar == gVar2) {
            pVar.a(obj);
        }
        a(gVar2).execute(new Runnable() { // from class: db.k
            @Override // java.lang.Runnable
            public final void run() {
                pVar.a(obj);
            }
        });
    }

    public static void a(p pVar, Exception exc) {
        r rVar = pVar.f26397a;
        r.a(exc);
    }

    public final void a(g gVar, g gVar2, final Exception exc, final p pVar) {
        if (pVar == null) {
            return;
        }
        if (gVar == gVar2) {
            r.a(exc);
        }
        a(gVar2).execute(new Runnable() { // from class: db.j
            @Override // java.lang.Runnable
            public final void run() {
                io.adjoe.core.net.h.a(pVar, exc);
            }
        });
    }
}
