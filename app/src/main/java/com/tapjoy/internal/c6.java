package com.tapjoy.internal;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.tapjoy.TJConnectListener;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f22468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Condition f22469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c f22470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedList<TJConnectListener> f22471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f22472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f22473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f22474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f22475h;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f22476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Hashtable<String, ?> f22478c;

        public a(c6 c6Var, Context context, String str, Hashtable<String, ?> hashtable) {
            this.f22476a = c6Var.a(context);
            this.f22477b = str;
            this.f22478c = hashtable;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f22479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f22480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Context f22481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public BroadcastReceiver f22482d = new C0336b();

        public class a implements Observer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CountDownLatch f22484a;

            public a(CountDownLatch countDownLatch) {
                this.f22484a = countDownLatch;
            }

            @Override // java.util.Observer
            public void update(Observable observable, Object obj) {
                s5.f23172b.deleteObserver(this);
                b.this.f22480b = Boolean.TRUE.equals(obj);
                this.f22484a.countDown();
            }
        }

        /* JADX INFO: renamed from: com.tapjoy.internal.c6$b$b, reason: collision with other inner class name */
        public class C0336b extends BroadcastReceiver {
            public C0336b() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
                c6.this.a();
            }
        }

        public /* synthetic */ b(a6 a6Var) {
        }

        public final void b() {
            this.f22481c.unregisterReceiver(this.f22482d);
        }

        @Override // java.lang.Runnable
        public void run() {
            c6.this.a(c.RETRYING);
            this.f22481c = c6.a(c6.this).f22476a;
            this.f22481c.registerReceiver(this.f22482d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            while (!this.f22479a) {
                try {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    s5.f23172b.addObserver(new a(countDownLatch));
                    a aVarA = c6.a(c6.this);
                    c6 c6Var = c6.this;
                    if (!super/*com.tapjoy.internal.p4*/.a(aVarA.f22476a, aVarA.f22477b, aVarA.f22478c, (TJConnectListener) null)) {
                        c6.this.a(false);
                        return;
                    }
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException unused) {
                    }
                    if (this.f22480b) {
                        c6.this.a(c.CONNECTED);
                        c6.this.a(true);
                        return;
                    } else {
                        c6.this.a(false);
                        long jMax = Math.max(c6.this.f22473f, 1000L);
                        c6.this.f22473f = Math.min(jMax << 2, 3600000L);
                        c6.this.a(jMax);
                    }
                } finally {
                    b();
                    a();
                }
            }
        }

        public void a() {
            c6 c6Var = c6.this;
            if (c6Var.f22472e == this) {
                c6Var.f22472e = null;
            }
            if (c6Var.f22470c == c.RETRYING) {
                c6.this.a(c.STOPPED);
            }
        }
    }

    public enum c {
        STOPPED,
        TRYING,
        RETRYING,
        BACKOFF,
        CONNECTED
    }

    public c6() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f22468a = reentrantLock;
        this.f22469b = reentrantLock.newCondition();
        this.f22470c = c.STOPPED;
        this.f22471d = new LinkedList<>();
        this.f22473f = 1000L;
    }

    public abstract boolean a(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener);

    public final Context a(Context context) {
        Context applicationContext = context != null ? context instanceof Application ? context : context.getApplicationContext() : null;
        return applicationContext != null ? applicationContext : context;
    }

    public final void a(c cVar) {
        this.f22468a.lock();
        try {
            this.f22470c = cVar;
        } finally {
            this.f22468a.unlock();
        }
    }

    public static /* synthetic */ a a(c6 c6Var) {
        c6Var.f22468a.lock();
        try {
            a aVar = c6Var.f22475h;
            if (aVar != null) {
                c6Var.f22474g = aVar;
                c6Var.f22475h = null;
            }
            a aVar2 = c6Var.f22474g;
            c6Var.f22468a.unlock();
            return aVar2;
        } catch (Throwable th2) {
            c6Var.f22468a.unlock();
            throw th2;
        }
    }

    public final void a(boolean z10) {
        this.f22468a.lock();
        try {
            if (this.f22471d.size() == 0) {
                return;
            }
            ArrayList<TJConnectListener> arrayList = new ArrayList(this.f22471d);
            this.f22471d.clear();
            this.f22468a.unlock();
            for (TJConnectListener tJConnectListener : arrayList) {
                if (z10) {
                    tJConnectListener.onConnectSuccess();
                } else {
                    tJConnectListener.onConnectFailure();
                }
            }
        } finally {
            this.f22468a.unlock();
        }
    }

    public void a() {
        this.f22468a.lock();
        try {
            this.f22473f = 1000L;
            this.f22469b.signal();
        } finally {
            this.f22468a.unlock();
        }
    }

    public boolean a(long j10) {
        this.f22468a.lock();
        try {
            a(c.BACKOFF);
            if (this.f22469b.await(j10, TimeUnit.MILLISECONDS)) {
                this.f22473f = 1000L;
            }
            return false;
        } catch (InterruptedException unused) {
            return false;
        } finally {
            a(c.RETRYING);
            this.f22468a.unlock();
        }
    }
}
