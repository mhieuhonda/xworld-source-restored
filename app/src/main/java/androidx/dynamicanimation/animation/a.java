package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final ThreadLocal<a> sAnimatorHandler = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f13642d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f13639a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13640b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0198a f13641c = new C0198a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13643e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13644f = false;

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$a, reason: collision with other inner class name */
    public class C0198a {
        public C0198a() {
        }

        public void a() {
            a.this.f13643e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.b(aVar.f13643e);
            if (a.this.f13640b.size() > 0) {
                a.this.c().a();
            }
        }
    }

    public interface b {
        boolean doAnimationFrame(long j10);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0198a f13646a;

        public c(C0198a c0198a) {
            this.f13646a = c0198a;
        }

        public abstract void a();
    }

    public static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Choreographer f13647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Choreographer.FrameCallback f13648c;

        /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$d$a, reason: collision with other inner class name */
        public class ChoreographerFrameCallbackC0199a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0199a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j10) {
                d.this.f13646a.a();
            }
        }

        public d(C0198a c0198a) {
            super(c0198a);
            this.f13647b = Choreographer.getInstance();
            this.f13648c = new ChoreographerFrameCallbackC0199a();
        }

        @Override // androidx.dynamicanimation.animation.a.c
        public void a() {
            this.f13647b.postFrameCallback(this.f13648c);
        }
    }

    public static long getFrameTime() {
        ThreadLocal<a> threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            return 0L;
        }
        return threadLocal.get().f13643e;
    }

    public static a getInstance() {
        ThreadLocal<a> threadLocal = sAnimatorHandler;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }

    public final void a() {
        if (this.f13644f) {
            for (int size = this.f13640b.size() - 1; size >= 0; size--) {
                if (this.f13640b.get(size) == null) {
                    this.f13640b.remove(size);
                }
            }
            this.f13644f = false;
        }
    }

    public void addAnimationFrameCallback(b bVar, long j10) {
        if (this.f13640b.size() == 0) {
            c().a();
        }
        if (!this.f13640b.contains(bVar)) {
            this.f13640b.add(bVar);
        }
        if (j10 > 0) {
            this.f13639a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    public void b(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f13640b.size(); i10++) {
            b bVar = (b) this.f13640b.get(i10);
            if (bVar != null && d(bVar, jUptimeMillis)) {
                bVar.doAnimationFrame(j10);
            }
        }
        a();
    }

    public c c() {
        if (this.f13642d == null) {
            this.f13642d = new d(this.f13641c);
        }
        return this.f13642d;
    }

    public final boolean d(b bVar, long j10) {
        Long l10 = (Long) this.f13639a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f13639a.remove(bVar);
        return true;
    }

    public void removeCallback(b bVar) {
        this.f13639a.remove(bVar);
        int iIndexOf = this.f13640b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f13640b.set(iIndexOf, null);
            this.f13644f = true;
        }
    }

    public void setProvider(c cVar) {
        this.f13642d = cVar;
    }
}
