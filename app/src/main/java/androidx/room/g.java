package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.room.c;
import androidx.room.d;
import androidx.room.f;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.room.f f15029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f.c f15030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.room.d f15031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f15032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.room.c f15033h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f15034i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ServiceConnection f15035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Runnable f15036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Runnable f15037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Runnable f15038m;

    public class a extends c.a {

        /* JADX INFO: renamed from: androidx.room.g$a$a, reason: collision with other inner class name */
        public class RunnableC0223a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String[] f15040a;

            public RunnableC0223a(String[] strArr) {
                this.f15040a = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.f15029d.notifyObserversByTableNames(this.f15040a);
            }
        }

        public a() {
        }

        @Override // androidx.room.c.a, androidx.room.c
        public void onInvalidation(String[] strArr) {
            g.this.f15032g.execute(new RunnableC0223a(strArr));
        }
    }

    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            g.this.f15031f = d.a.asInterface(iBinder);
            g gVar = g.this;
            gVar.f15032g.execute(gVar.f15036k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            g gVar = g.this;
            gVar.f15032g.execute(gVar.f15037l);
            g.this.f15031f = null;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g gVar = g.this;
                androidx.room.d dVar = gVar.f15031f;
                if (dVar != null) {
                    gVar.f15028c = dVar.registerCallback(gVar.f15033h, gVar.f15027b);
                    g gVar2 = g.this;
                    gVar2.f15029d.addObserver(gVar2.f15030e);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f15029d.removeObserver(gVar.f15030e);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.f15029d.removeObserver(gVar.f15030e);
            try {
                g gVar2 = g.this;
                androidx.room.d dVar = gVar2.f15031f;
                if (dVar != null) {
                    dVar.unregisterCallback(gVar2.f15033h, gVar2.f15028c);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            g gVar3 = g.this;
            gVar3.f15026a.unbindService(gVar3.f15035j);
        }
    }

    public class f extends f.c {
        public f(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.f.c
        public boolean a() {
            return true;
        }

        @Override // androidx.room.f.c
        public void onInvalidated(@NonNull Set<String> set) {
            if (g.this.f15034i.get()) {
                return;
            }
            try {
                g gVar = g.this;
                androidx.room.d dVar = gVar.f15031f;
                if (dVar != null) {
                    dVar.broadcastInvalidation(gVar.f15028c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    public g(Context context, String str, androidx.room.f fVar, Executor executor) {
        b bVar = new b();
        this.f15035j = bVar;
        this.f15036k = new c();
        this.f15037l = new d();
        this.f15038m = new e();
        Context applicationContext = context.getApplicationContext();
        this.f15026a = applicationContext;
        this.f15027b = str;
        this.f15029d = fVar;
        this.f15032g = executor;
        this.f15030e = new f((String[]) fVar.f15001a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), bVar, 1);
    }

    public void a() {
        if (this.f15034i.compareAndSet(false, true)) {
            this.f15032g.execute(this.f15038m);
        }
    }
}
