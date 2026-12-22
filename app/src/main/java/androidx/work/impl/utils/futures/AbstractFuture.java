package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractFuture implements ListenableFuture {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f15910d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TJAdUnitConstants.String.FALSE));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f15911e = Logger.getLogger(AbstractFuture.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f15912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f15913g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f15914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile d f15915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h f15916c;

    public static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Failure f15917b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f15918a;

        public Failure(Throwable th2) {
            this.f15918a = (Throwable) AbstractFuture.c(th2);
        }
    }

    public static abstract class b {
        public b() {
        }

        public abstract boolean a(AbstractFuture abstractFuture, d dVar, d dVar2);

        public abstract boolean b(AbstractFuture abstractFuture, Object obj, Object obj2);

        public abstract boolean c(AbstractFuture abstractFuture, h hVar, h hVar2);

        public abstract void d(h hVar, h hVar2);

        public abstract void e(h hVar, Thread thread);
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f15919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f15920d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f15921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Throwable f15922b;

        static {
            if (AbstractFuture.f15910d) {
                f15920d = null;
                f15919c = null;
            } else {
                f15920d = new c(false, null);
                f15919c = new c(true, null);
            }
        }

        public c(boolean z10, Throwable th2) {
            this.f15921a = z10;
            this.f15922b = th2;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f15923d = new d(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f15924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f15925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f15926c;

        public d(Runnable runnable, Executor executor) {
            this.f15924a = runnable;
            this.f15925b = executor;
        }
    }

    public static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f15927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f15928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f15929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f15930d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReferenceFieldUpdater f15931e;

        public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f15927a = atomicReferenceFieldUpdater;
            this.f15928b = atomicReferenceFieldUpdater2;
            this.f15929c = atomicReferenceFieldUpdater3;
            this.f15930d = atomicReferenceFieldUpdater4;
            this.f15931e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            return androidx.concurrent.futures.a.a(this.f15930d, abstractFuture, dVar, dVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return androidx.concurrent.futures.a.a(this.f15931e, abstractFuture, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public boolean c(AbstractFuture abstractFuture, h hVar, h hVar2) {
            return androidx.concurrent.futures.a.a(this.f15929c, abstractFuture, hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public void d(h hVar, h hVar2) {
            this.f15928b.lazySet(hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public void e(h hVar, Thread thread) {
            this.f15927a.lazySet(hVar, thread);
        }
    }

    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractFuture f15932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ListenableFuture f15933b;

        public f(AbstractFuture abstractFuture, ListenableFuture listenableFuture) {
            this.f15932a = abstractFuture;
            this.f15933b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15932a.f15914a != this) {
                return;
            }
            if (AbstractFuture.f15912f.b(this.f15932a, this, AbstractFuture.h(this.f15933b))) {
                AbstractFuture.e(this.f15932a);
            }
        }
    }

    public static final class g extends b {
        public g() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f15915b != dVar) {
                        return false;
                    }
                    abstractFuture.f15915b = dVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f15914a != obj) {
                        return false;
                    }
                    abstractFuture.f15914a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public boolean c(AbstractFuture abstractFuture, h hVar, h hVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f15916c != hVar) {
                        return false;
                    }
                    abstractFuture.f15916c = hVar2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public void d(h hVar, h hVar2) {
            hVar.f15936b = hVar2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.b
        public void e(h hVar, Thread thread) {
            hVar.f15935a = thread;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f15934c = new h(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Thread f15935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile h f15936b;

        public h(boolean z10) {
        }

        public void a(h hVar) {
            AbstractFuture.f15912f.d(this, hVar);
        }

        public void b() {
            Thread thread = this.f15935a;
            if (thread != null) {
                this.f15935a = null;
                LockSupport.unpark(thread);
            }
        }

        public h() {
            AbstractFuture.f15912f.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            gVar = new g();
        }
        f15912f = gVar;
        if (th != null) {
            f15911e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f15913g = new Object();
    }

    private void a(StringBuilder sb2) {
        try {
            Object objI = i(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(l(objI));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException b(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    public static Object c(Object obj) {
        obj.getClass();
        return obj;
    }

    public static void e(AbstractFuture abstractFuture) {
        d dVar = null;
        while (true) {
            abstractFuture.j();
            abstractFuture.afterDone();
            d dVarD = abstractFuture.d(dVar);
            while (dVarD != null) {
                dVar = dVarD.f15926c;
                Runnable runnable = dVarD.f15924a;
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    abstractFuture = fVar.f15932a;
                    if (abstractFuture.f15914a == fVar) {
                        if (f15912f.b(abstractFuture, fVar, h(fVar.f15933b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    f(runnable, dVarD.f15925b);
                }
                dVarD = dVar;
            }
            return;
        }
    }

    private static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f15911e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object g(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw b("Task was cancelled.", ((c) obj).f15922b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f15918a);
        }
        if (obj == f15913g) {
            return null;
        }
        return obj;
    }

    public static Object h(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) listenableFuture).f15914a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f15921a ? cVar.f15922b != null ? new c(false, cVar.f15922b) : c.f15920d : obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f15910d) && zIsCancelled) {
            return c.f15920d;
        }
        try {
            Object objI = i(listenableFuture);
            return objI == null ? f15913g : objI;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e10));
        } catch (ExecutionException e11) {
            return new Failure(e11.getCause());
        } catch (Throwable th2) {
            return new Failure(th2);
        }
    }

    private static Object i(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void j() {
        h hVar;
        do {
            hVar = this.f15916c;
        } while (!f15912f.c(this, hVar, h.f15934c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f15936b;
        }
    }

    private String l(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        c(runnable);
        c(executor);
        d dVar = this.f15915b;
        if (dVar != d.f15923d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f15926c = dVar;
                if (f15912f.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f15915b;
                }
            } while (dVar != d.f15923d);
        }
        f(runnable, executor);
    }

    public void afterDone() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        Object obj = this.f15914a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        c cVar = f15910d ? new c(z10, new CancellationException("Future.cancel() was called.")) : z10 ? c.f15919c : c.f15920d;
        AbstractFuture abstractFuture = this;
        boolean z11 = false;
        while (true) {
            if (f15912f.b(abstractFuture, obj, cVar)) {
                if (z10) {
                    abstractFuture.interruptTask();
                }
                e(abstractFuture);
                if (!(obj instanceof f)) {
                    break;
                }
                ListenableFuture listenableFuture = ((f) obj).f15933b;
                if (!(listenableFuture instanceof AbstractFuture)) {
                    listenableFuture.cancel(z10);
                    break;
                }
                abstractFuture = (AbstractFuture) listenableFuture;
                obj = abstractFuture.f15914a;
                if (!(obj == null) && !(obj instanceof f)) {
                    break;
                }
                z11 = true;
            } else {
                obj = abstractFuture.f15914a;
                if (!(obj instanceof f)) {
                    return z11;
                }
            }
        }
        return true;
    }

    public final d d(d dVar) {
        d dVar2;
        do {
            dVar2 = this.f15915b;
        } while (!f15912f.a(this, dVar2, d.f15923d));
        d dVar3 = dVar;
        d dVar4 = dVar2;
        while (dVar4 != null) {
            d dVar5 = dVar4.f15926c;
            dVar4.f15926c = dVar3;
            dVar3 = dVar4;
            dVar4 = dVar5;
        }
        return dVar3;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f15914a;
        if ((obj != null) && (!(obj instanceof f))) {
            return g(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f15916c;
            if (hVar != h.f15934c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f15912f.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                k(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f15914a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        k(hVar2);
                    } else {
                        hVar = this.f15916c;
                    }
                } while (hVar != h.f15934c);
            }
            return g(this.f15914a);
        }
        while (nanos > 0) {
            Object obj3 = this.f15914a;
            if ((obj3 != null) && (!(obj3 instanceof f))) {
                return g(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f15914a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof f)) & (this.f15914a != null);
    }

    public final void k(h hVar) {
        hVar.f15935a = null;
        while (true) {
            h hVar2 = this.f15916c;
            if (hVar2 == h.f15934c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f15936b;
                if (hVar2.f15935a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f15936b = hVar4;
                    if (hVar3.f15935a == null) {
                        break;
                    }
                } else if (!f15912f.c(this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        Object obj = this.f15914a;
        if (obj instanceof f) {
            return "setFuture=[" + l(((f) obj).f15933b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = f15913g;
        }
        if (!f15912f.b(this, null, obj)) {
            return false;
        }
        e(this);
        return true;
    }

    public boolean setException(Throwable th2) {
        if (!f15912f.b(this, null, new Failure((Throwable) c(th2)))) {
            return false;
        }
        e(this);
        return true;
    }

    public boolean setFuture(ListenableFuture<Object> listenableFuture) {
        Failure failure;
        c(listenableFuture);
        Object obj = this.f15914a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f15912f.b(this, null, h(listenableFuture))) {
                    return false;
                }
                e(this);
                return true;
            }
            f fVar = new f(this, listenableFuture);
            if (f15912f.b(this, null, fVar)) {
                try {
                    listenableFuture.addListener(fVar, DirectExecutor.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        failure = new Failure(th2);
                    } catch (Throwable unused) {
                        failure = Failure.f15917b;
                    }
                    f15912f.b(this, fVar, failure);
                }
                return true;
            }
            obj = this.f15914a;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f15921a);
        }
        return false;
    }

    public String toString() {
        String strPendingToString;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strPendingToString = pendingToString();
            } catch (RuntimeException e10) {
                strPendingToString = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strPendingToString != null && !strPendingToString.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strPendingToString);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean wasInterrupted() {
        Object obj = this.f15914a;
        return (obj instanceof c) && ((c) obj).f15921a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f15914a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return g(obj2);
            }
            h hVar = this.f15916c;
            if (hVar != h.f15934c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f15912f.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f15914a;
                            } else {
                                k(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return g(obj);
                    }
                    hVar = this.f15916c;
                } while (hVar != h.f15934c);
            }
            return g(this.f15914a);
        }
        throw new InterruptedException();
    }
}
