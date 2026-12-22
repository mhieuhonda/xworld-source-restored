package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import o6.c;
import o6.d;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class a implements c, k6.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f15890k = j.tagWithPrefix("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f15891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k6.j f15892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t6.a f15893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15894d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f15896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f15897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f15898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f15899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f15900j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    public class RunnableC0239a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WorkDatabase f15901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f15902b;

        public RunnableC0239a(WorkDatabase workDatabase, String str) {
            this.f15901a = workDatabase;
            this.f15902b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            r workSpec = this.f15901a.workSpecDao().getWorkSpec(this.f15902b);
            if (workSpec == null || !workSpec.hasConstraints()) {
                return;
            }
            synchronized (a.this.f15894d) {
                a.this.f15897g.put(this.f15902b, workSpec);
                a.this.f15898h.add(workSpec);
                a aVar = a.this;
                aVar.f15899i.replace(aVar.f15898h);
            }
        }
    }

    public interface b {
        void cancelNotification(int i10);

        void notify(int i10, @NonNull Notification notification);

        void startForeground(int i10, int i11, @NonNull Notification notification);

        void stop();
    }

    public a(Context context) {
        this.f15891a = context;
        k6.j jVar = k6.j.getInstance(context);
        this.f15892b = jVar;
        t6.a workTaskExecutor = jVar.getWorkTaskExecutor();
        this.f15893c = workTaskExecutor;
        this.f15895e = null;
        this.f15896f = new LinkedHashMap();
        this.f15898h = new HashSet();
        this.f15897g = new HashMap();
        this.f15899i = new d(this.f15891a, workTaskExecutor, this);
        this.f15892b.getProcessor().addExecutionListener(this);
    }

    @NonNull
    public static Intent createCancelWorkIntent(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_CANCEL_WORK");
        intent.setData(Uri.parse(String.format("workspec://%s", str)));
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @NonNull
    public static Intent createNotifyIntent(@NonNull Context context, @NonNull String str, @NonNull e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.getNotificationId());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.getForegroundServiceType());
        intent.putExtra("KEY_NOTIFICATION", eVar.getNotification());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @NonNull
    public static Intent createStartForegroundIntent(@NonNull Context context, @NonNull String str, @NonNull e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.getNotificationId());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.getForegroundServiceType());
        intent.putExtra("KEY_NOTIFICATION", eVar.getNotification());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @NonNull
    public static Intent createStopForegroundIntent(@NonNull Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    public final void a(Intent intent) {
        j.get().info(f15890k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f15892b.cancelWorkById(UUID.fromString(stringExtra));
    }

    public final void b(Intent intent) {
        int foregroundServiceType = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        j.get().debug(f15890k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f15900j == null) {
            return;
        }
        this.f15896f.put(stringExtra, new e(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f15895e)) {
            this.f15895e = stringExtra;
            this.f15900j.startForeground(intExtra, intExtra2, notification);
            return;
        }
        this.f15900j.notify(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f15896f.entrySet().iterator();
        while (it.hasNext()) {
            foregroundServiceType |= ((e) ((Map.Entry) it.next()).getValue()).getForegroundServiceType();
        }
        e eVar = (e) this.f15896f.get(this.f15895e);
        if (eVar != null) {
            this.f15900j.startForeground(eVar.getNotificationId(), foregroundServiceType, eVar.getNotification());
        }
    }

    public final void c(Intent intent) {
        j.get().info(f15890k, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.f15893c.executeOnBackgroundThread(new RunnableC0239a(this.f15892b.getWorkDatabase(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    public void d(Intent intent) {
        j.get().info(f15890k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f15900j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    public void e() {
        this.f15900j = null;
        synchronized (this.f15894d) {
            this.f15899i.reset();
        }
        this.f15892b.getProcessor().removeExecutionListener(this);
    }

    public void f(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            c(intent);
            b(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            b(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            a(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            d(intent);
        }
    }

    public void g(b bVar) {
        if (this.f15900j != null) {
            j.get().error(f15890k, "A callback already exists.", new Throwable[0]);
        } else {
            this.f15900j = bVar;
        }
    }

    @Override // o6.c
    public void onAllConstraintsMet(@NonNull List<String> list) {
    }

    @Override // o6.c
    public void onAllConstraintsNotMet(@NonNull List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            j.get().debug(f15890k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f15892b.stopForegroundWork(str);
        }
    }

    @Override // k6.b
    public void onExecuted(@NonNull String str, boolean z10) {
        Map.Entry entry;
        synchronized (this.f15894d) {
            try {
                r rVar = (r) this.f15897g.remove(str);
                if (rVar != null ? this.f15898h.remove(rVar) : false) {
                    this.f15899i.replace(this.f15898h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        e eVar = (e) this.f15896f.remove(str);
        if (str.equals(this.f15895e) && this.f15896f.size() > 0) {
            Iterator it = this.f15896f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f15895e = (String) entry.getKey();
            if (this.f15900j != null) {
                e eVar2 = (e) entry.getValue();
                this.f15900j.startForeground(eVar2.getNotificationId(), eVar2.getForegroundServiceType(), eVar2.getNotification());
                this.f15900j.cancelNotification(eVar2.getNotificationId());
            }
        }
        b bVar = this.f15900j;
        if (eVar == null || bVar == null) {
            return;
        }
        j.get().debug(f15890k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(eVar.getNotificationId()), str, Integer.valueOf(eVar.getForegroundServiceType())), new Throwable[0]);
        bVar.cancelNotification(eVar.getNotificationId());
    }
}
