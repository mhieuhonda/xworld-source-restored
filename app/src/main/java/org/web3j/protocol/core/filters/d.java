package org.web3j.protocol.core.filters;

import j$.util.Optional;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.web3j.protocol.core.l;
import org.web3j.protocol.core.m;
import pm.d0;
import pm.n0;
import pm.p;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final hk.d f37317d = hk.e.getLogger((Class<?>) d.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile BigInteger f37318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScheduledExecutorService f37319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f37320c;
    protected b callback;
    protected ScheduledFuture<?> schedule;
    protected final org.web3j.protocol.f web3j;

    public d(org.web3j.protocol.f fVar, b bVar) {
        this.web3j = fVar;
        this.callback = bVar;
    }

    public static /* synthetic */ void a(d dVar, p pVar) {
        dVar.getClass();
        try {
            dVar.c(pVar);
        } catch (Throwable th2) {
            f37317d.error("Error sending request", th2);
        }
    }

    public final void b() {
        d0 d0Var;
        try {
            Optional<l> filterLogs = getFilterLogs(this.f37318a);
            if (filterLogs.isPresent()) {
                d0Var = (d0) filterLogs.get().send();
            } else {
                d0Var = new d0();
                d0Var.setResult(Collections.EMPTY_LIST);
            }
            if (d0Var.hasError()) {
                f(d0Var.getError());
            }
            process(d0Var.getLogs());
        } catch (IOException e10) {
            e(e10);
        }
    }

    public final void c(p pVar) {
        d0 d0Var;
        try {
            d0Var = (d0) this.web3j.ethGetFilterChanges(this.f37318a).send();
        } catch (IOException e10) {
            e(e10);
            d0Var = null;
        }
        if (!d0Var.hasError()) {
            process(d0Var.getLogs());
            return;
        }
        m.a error = d0Var.getError();
        if (error.getCode() != -32000) {
            f(error);
        } else {
            d();
        }
    }

    public void cancel() {
        this.schedule.cancel(false);
        try {
            n0 n0VarUninstallFilter = uninstallFilter(this.f37318a);
            if (n0VarUninstallFilter.hasError()) {
                f(n0VarUninstallFilter.getError());
            }
            if (n0VarUninstallFilter.isUninstalled()) {
                return;
            }
            throw new FilterException("Filter with id '" + this.f37318a + "' failed to uninstall");
        } catch (IOException e10) {
            e(e10);
        }
    }

    public final void d() {
        f37317d.warn("The filter has not been found. Filter id: " + this.f37318a);
        this.schedule.cancel(false);
        run(this.f37319b, this.f37320c);
    }

    public void e(Throwable th2) {
        throw new FilterException("Error sending request", th2);
    }

    public void f(m.a aVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Invalid request: ");
        sb2.append(aVar == null ? "Unknown Error" : aVar.getMessage());
        throw new FilterException(sb2.toString());
    }

    public abstract Optional<l> getFilterLogs(BigInteger bigInteger);

    public abstract void process(List<d0.c> list);

    public void run(ScheduledExecutorService scheduledExecutorService, long j10) {
        try {
            final p pVarSendRequest = sendRequest();
            if (pVarSendRequest.hasError()) {
                f(pVarSendRequest.getError());
            }
            this.f37318a = pVarSendRequest.getFilterId();
            this.f37319b = scheduledExecutorService;
            this.f37320c = j10;
            b();
            this.schedule = scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: org.web3j.protocol.core.filters.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.a(this.f37315a, pVarSendRequest);
                }
            }, 0L, j10, TimeUnit.MILLISECONDS);
        } catch (IOException e10) {
            e(e10);
        }
    }

    public abstract p sendRequest() throws IOException;

    public n0 uninstallFilter(BigInteger bigInteger) throws IOException {
        return (n0) this.web3j.ethUninstallFilter(bigInteger).send();
    }
}
