package com.google.android.play.integrity.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f18704a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f18705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f18706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18707d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Intent f18712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z f18713j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ServiceConnection f18717n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private IInterface f18718o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f18708e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f18709f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f18710g = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IBinder.DeathRecipient f18715l = new IBinder.DeathRecipient() { // from class: com.google.android.play.integrity.internal.u
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ae.k(this.f18744a);
        }
    };

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicInteger f18716m = new AtomicInteger(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final WeakReference f18714k = new WeakReference(null);

    public ae(Context context, s sVar, String str, Intent intent, z zVar, y yVar) {
        this.f18705b = context;
        this.f18706c = sVar;
        this.f18707d = str;
        this.f18712i = intent;
        this.f18713j = zVar;
    }

    public static /* synthetic */ void k(ae aeVar) {
        s sVar = aeVar.f18706c;
        sVar.d("reportBinderDeath", new Object[0]);
        y yVar = (y) aeVar.f18714k.get();
        if (yVar != null) {
            sVar.d("calling onBinderDied", new Object[0]);
            yVar.a();
        } else {
            sVar.d("%s : Binder has died.", aeVar.f18707d);
            List list = aeVar.f18708e;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((t) it.next()).a(aeVar.w());
            }
            list.clear();
        }
        synchronized (aeVar.f18710g) {
            aeVar.x();
        }
    }

    public static /* synthetic */ void l(ae aeVar, TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (aeVar.f18710g) {
            aeVar.f18709f.remove(taskCompletionSource);
        }
    }

    public static /* bridge */ /* synthetic */ void p(final ae aeVar, final TaskCompletionSource taskCompletionSource) {
        aeVar.f18709f.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.integrity.internal.v
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ae.l(this.f18745a, taskCompletionSource, task);
            }
        });
    }

    public static /* bridge */ /* synthetic */ void r(ae aeVar, t tVar) {
        if (aeVar.f18718o != null || aeVar.f18711h) {
            if (!aeVar.f18711h) {
                tVar.run();
                return;
            } else {
                aeVar.f18706c.d("Waiting to bind to the service.", new Object[0]);
                aeVar.f18708e.add(tVar);
                return;
            }
        }
        s sVar = aeVar.f18706c;
        sVar.d("Initiate binding to the service.", new Object[0]);
        List list = aeVar.f18708e;
        list.add(tVar);
        ac acVar = new ac(aeVar, null);
        aeVar.f18717n = acVar;
        aeVar.f18711h = true;
        if (aeVar.f18705b.bindService(aeVar.f18712i, acVar, 1)) {
            return;
        }
        sVar.d("Failed to bind to the service.", new Object[0]);
        aeVar.f18711h = false;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a(new af());
        }
        list.clear();
    }

    public static /* bridge */ /* synthetic */ void s(ae aeVar) {
        aeVar.f18706c.d("linkToDeath", new Object[0]);
        try {
            aeVar.f18718o.asBinder().linkToDeath(aeVar.f18715l, 0);
        } catch (RemoteException e10) {
            aeVar.f18706c.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void t(ae aeVar) {
        aeVar.f18706c.d("unlinkToDeath", new Object[0]);
        aeVar.f18718o.asBinder().unlinkToDeath(aeVar.f18715l, 0);
    }

    private final RemoteException w() {
        return new RemoteException(String.valueOf(this.f18707d).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Set set = this.f18709f;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(w());
        }
        set.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f18704a;
        synchronized (map) {
            try {
                String str = this.f18707d;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f18718o;
    }

    public final void u(t tVar, TaskCompletionSource taskCompletionSource) {
        c().post(new w(this, tVar.c(), taskCompletionSource, tVar));
    }

    public final void v(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f18710g) {
            this.f18709f.remove(taskCompletionSource);
        }
        c().post(new x(this));
    }
}
