package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.background.systemalarm.d;
import androidx.work.j;
import s6.r;

/* JADX INFO: loaded from: classes3.dex */
public class SystemAlarmService extends LifecycleService implements d.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15810d = j.tagWithPrefix("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f15811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15812c;

    public final void a() {
        d dVar = new d(this);
        this.f15811b = dVar;
        dVar.k(this);
    }

    @Override // androidx.work.impl.background.systemalarm.d.c
    public void onAllCommandsCompleted() {
        this.f15812c = true;
        j.get().debug(f15810d, "All commands completed in dispatcher", new Throwable[0]);
        r.checkWakeLocks();
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        a();
        this.f15812c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f15812c = true;
        this.f15811b.h();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f15812c) {
            j.get().info(f15810d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f15811b.h();
            a();
            this.f15812c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f15811b.add(intent, i11);
        return 3;
    }
}
