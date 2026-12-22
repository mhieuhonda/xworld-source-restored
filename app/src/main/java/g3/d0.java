package g3;

import android.content.Context;
import android.view.OrientationEventListener;
import g3.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OrientationEventListener f24986b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24985a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f24987c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24988d = false;

    public class a extends OrientationEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24989a;

        public a(Context context) {
            super(context);
            this.f24989a = -1;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            int iA;
            ArrayList arrayList;
            if (i10 == -1 || this.f24989a == (iA = d0.a(i10))) {
                return;
            }
            this.f24989a = iA;
            synchronized (d0.this.f24985a) {
                arrayList = new ArrayList(d0.this.f24987c.values());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((c) it.next()).c(iA);
            }
        }
    }

    public interface b {
        void onRotationChanged(int i10);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f24991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f24992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f24993c = new AtomicBoolean(true);

        public c(b bVar, Executor executor) {
            this.f24991a = bVar;
            this.f24992b = executor;
        }

        public static /* synthetic */ void a(c cVar, int i10) {
            if (cVar.f24993c.get()) {
                cVar.f24991a.onRotationChanged(i10);
            }
        }

        public void b() {
            this.f24993c.set(false);
        }

        public void c(final int i10) {
            this.f24992b.execute(new Runnable() { // from class: g3.e0
                @Override // java.lang.Runnable
                public final void run() {
                    d0.c.a(this.f24994a, i10);
                }
            });
        }
    }

    public d0(Context context) {
        this.f24986b = new a(context);
    }

    public static int a(int i10) {
        if (i10 >= 315 || i10 < 45) {
            return 0;
        }
        if (i10 >= 225) {
            return 1;
        }
        return i10 >= 135 ? 2 : 3;
    }

    public boolean addListener(Executor executor, b bVar) {
        synchronized (this.f24985a) {
            try {
                if (!this.f24986b.canDetectOrientation() && !this.f24988d) {
                    return false;
                }
                this.f24987c.put(bVar, new c(bVar, executor));
                this.f24986b.enable();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void removeListener(b bVar) {
        synchronized (this.f24985a) {
            try {
                c cVar = (c) this.f24987c.get(bVar);
                if (cVar != null) {
                    cVar.b();
                    this.f24987c.remove(bVar);
                }
                if (this.f24987c.isEmpty()) {
                    this.f24986b.disable();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
