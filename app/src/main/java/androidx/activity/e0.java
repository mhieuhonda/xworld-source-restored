package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Runnable f555h;

    public e0(@NotNull Executor executor, @NotNull Function0<Unit> reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f548a = executor;
        this.f549b = reportFullyDrawn;
        this.f550c = new Object();
        this.f554g = new ArrayList();
        this.f555h = new Runnable() { // from class: androidx.activity.d0
            @Override // java.lang.Runnable
            public final void run() {
                e0.c(this.f546a);
            }
        };
    }

    public static final void c(e0 e0Var) {
        synchronized (e0Var.f550c) {
            try {
                e0Var.f552e = false;
                if (e0Var.f551d == 0 && !e0Var.f553f) {
                    e0Var.f549b.invoke();
                    e0Var.fullyDrawnReported();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void addOnReportDrawnListener(@NotNull Function0<Unit> callback) {
        boolean z10;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.f550c) {
            if (this.f553f) {
                z10 = true;
            } else {
                this.f554g.add(callback);
                z10 = false;
            }
        }
        if (z10) {
            callback.invoke();
        }
    }

    public final void addReporter() {
        synchronized (this.f550c) {
            try {
                if (!this.f553f) {
                    this.f551d++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (this.f552e || this.f551d != 0) {
            return;
        }
        this.f552e = true;
        this.f548a.execute(this.f555h);
    }

    public final void fullyDrawnReported() {
        synchronized (this.f550c) {
            try {
                this.f553f = true;
                Iterator it = this.f554g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f554g.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean isFullyDrawnReported() {
        boolean z10;
        synchronized (this.f550c) {
            z10 = this.f553f;
        }
        return z10;
    }

    public final void removeOnReportDrawnListener(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.f550c) {
            this.f554g.remove(callback);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeReporter() {
        int i10;
        synchronized (this.f550c) {
            try {
                if (!this.f553f && (i10 = this.f551d) > 0) {
                    this.f551d = i10 - 1;
                    b();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
