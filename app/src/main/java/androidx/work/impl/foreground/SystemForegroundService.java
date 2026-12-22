package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.foreground.a;
import androidx.work.j;

/* JADX INFO: loaded from: classes3.dex */
public class SystemForegroundService extends LifecycleService implements a.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f15875f = j.tagWithPrefix("SystemFgService");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static SystemForegroundService f15876g = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f15877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.work.impl.foreground.a f15879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public NotificationManager f15880e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f15881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Notification f15882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f15883c;

        public a(int i10, Notification notification, int i11) {
            this.f15881a = i10;
            this.f15882b = notification;
            this.f15883c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.f15881a, this.f15882b, this.f15883c);
            } else {
                SystemForegroundService.this.startForeground(this.f15881a, this.f15882b);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f15885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Notification f15886b;

        public b(int i10, Notification notification) {
            this.f15885a = i10;
            this.f15886b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f15880e.notify(this.f15885a, this.f15886b);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f15888a;

        public c(int i10) {
            this.f15888a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f15880e.cancel(this.f15888a);
        }
    }

    private void a() {
        this.f15877b = new Handler(Looper.getMainLooper());
        this.f15880e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f15879d = aVar;
        aVar.g(this);
    }

    public static SystemForegroundService getInstance() {
        return f15876g;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void cancelNotification(int i10) {
        this.f15877b.post(new c(i10));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void notify(int i10, @NonNull Notification notification) {
        this.f15877b.post(new b(i10, notification));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        f15876g = this;
        a();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f15879d.e();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f15878c) {
            j.get().info(f15875f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f15879d.e();
            a();
            this.f15878c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f15879d.f(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void startForeground(int i10, int i11, @NonNull Notification notification) {
        this.f15877b.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f15878c = true;
        j.get().debug(f15875f, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f15876g = null;
        stopSelf();
    }
}
