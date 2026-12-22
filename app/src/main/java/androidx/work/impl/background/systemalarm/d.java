package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s6.n;
import s6.r;
import s6.v;

/* JADX INFO: loaded from: classes3.dex */
public class d implements k6.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f15832k = j.tagWithPrefix("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t6.a f15834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f15835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k6.d f15836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k6.j f15837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.impl.background.systemalarm.a f15838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f15839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f15840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Intent f15841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f15842j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            RunnableC0238d runnableC0238d;
            synchronized (d.this.f15840h) {
                d dVar2 = d.this;
                dVar2.f15841i = (Intent) dVar2.f15840h.get(0);
            }
            Intent intent = d.this.f15841i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = d.this.f15841i.getIntExtra("KEY_START_ID", 0);
                j jVar = j.get();
                String str = d.f15832k;
                jVar.debug(str, String.format("Processing command %s, %s", d.this.f15841i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockNewWakeLock = r.newWakeLock(d.this.f15833a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    j.get().debug(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                    wakeLockNewWakeLock.acquire();
                    d dVar3 = d.this;
                    dVar3.f15838f.n(dVar3.f15841i, intExtra, dVar3);
                    j.get().debug(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                    wakeLockNewWakeLock.release();
                    dVar = d.this;
                    runnableC0238d = new RunnableC0238d(dVar);
                } catch (Throwable th2) {
                    try {
                        j jVar2 = j.get();
                        String str2 = d.f15832k;
                        jVar2.error(str2, "Unexpected error in onHandleIntent", th2);
                        j.get().debug(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                        wakeLockNewWakeLock.release();
                        dVar = d.this;
                        runnableC0238d = new RunnableC0238d(dVar);
                    } catch (Throwable th3) {
                        j.get().debug(d.f15832k, String.format("Releasing operation wake lock (%s) %s", action, wakeLockNewWakeLock), new Throwable[0]);
                        wakeLockNewWakeLock.release();
                        d dVar4 = d.this;
                        dVar4.i(new RunnableC0238d(dVar4));
                        throw th3;
                    }
                }
                dVar.i(runnableC0238d);
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f15844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Intent f15845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15846c;

        public b(d dVar, Intent intent, int i10) {
            this.f15844a = dVar;
            this.f15845b = intent;
            this.f15846c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15844a.add(this.f15845b, this.f15846c);
        }
    }

    public interface c {
        void onAllCommandsCompleted();
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d$d, reason: collision with other inner class name */
    public static class RunnableC0238d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f15847a;

        public RunnableC0238d(d dVar) {
            this.f15847a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15847a.b();
        }
    }

    public d(Context context) {
        this(context, null, null);
    }

    public final void a() {
        if (this.f15839g.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public boolean add(@NonNull Intent intent, int i10) {
        j jVar = j.get();
        String str = f15832k;
        jVar.debug(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        a();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            j.get().warning(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && g("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f15840h) {
            try {
                boolean zIsEmpty = this.f15840h.isEmpty();
                this.f15840h.add(intent);
                if (zIsEmpty) {
                    j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public void b() {
        j jVar = j.get();
        String str = f15832k;
        jVar.debug(str, "Checking if commands are complete.", new Throwable[0]);
        a();
        synchronized (this.f15840h) {
            try {
                if (this.f15841i != null) {
                    j.get().debug(str, String.format("Removing command %s", this.f15841i), new Throwable[0]);
                    if (!((Intent) this.f15840h.remove(0)).equals(this.f15841i)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f15841i = null;
                }
                n backgroundExecutor = this.f15834b.getBackgroundExecutor();
                if (!this.f15838f.m() && this.f15840h.isEmpty() && !backgroundExecutor.hasPendingTasks()) {
                    j.get().debug(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f15842j;
                    if (cVar != null) {
                        cVar.onAllCommandsCompleted();
                    }
                } else if (!this.f15840h.isEmpty()) {
                    j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public k6.d c() {
        return this.f15836d;
    }

    public t6.a d() {
        return this.f15834b;
    }

    public k6.j e() {
        return this.f15837e;
    }

    public v f() {
        return this.f15835c;
    }

    public final boolean g(String str) {
        a();
        synchronized (this.f15840h) {
            try {
                Iterator it = this.f15840h.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void h() {
        j.get().debug(f15832k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f15836d.removeExecutionListener(this);
        this.f15835c.onDestroy();
        this.f15842j = null;
    }

    public void i(Runnable runnable) {
        this.f15839g.post(runnable);
    }

    public final void j() {
        a();
        PowerManager.WakeLock wakeLockNewWakeLock = r.newWakeLock(this.f15833a, "ProcessCommand");
        try {
            wakeLockNewWakeLock.acquire();
            this.f15837e.getWorkTaskExecutor().executeOnBackgroundThread(new a());
        } finally {
            wakeLockNewWakeLock.release();
        }
    }

    public void k(c cVar) {
        if (this.f15842j != null) {
            j.get().error(f15832k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f15842j = cVar;
        }
    }

    @Override // k6.b
    public void onExecuted(@NonNull String str, boolean z10) {
        i(new b(this, androidx.work.impl.background.systemalarm.a.c(this.f15833a, str, z10), 0));
    }

    public d(Context context, k6.d dVar, k6.j jVar) {
        Context applicationContext = context.getApplicationContext();
        this.f15833a = applicationContext;
        this.f15838f = new androidx.work.impl.background.systemalarm.a(applicationContext);
        this.f15835c = new v();
        jVar = jVar == null ? k6.j.getInstance(context) : jVar;
        this.f15837e = jVar;
        dVar = dVar == null ? jVar.getProcessor() : dVar;
        this.f15836d = dVar;
        this.f15834b = jVar.getWorkTaskExecutor();
        dVar.addExecutionListener(this);
        this.f15840h = new ArrayList();
        this.f15841i = null;
        this.f15839g = new Handler(Looper.getMainLooper());
    }
}
