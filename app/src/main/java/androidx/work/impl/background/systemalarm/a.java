package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.d;
import androidx.work.j;
import java.util.HashMap;
import java.util.Map;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class a implements k6.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15813d = j.tagWithPrefix("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f15815b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15816c = new Object();

    public a(Context context) {
        this.f15814a = context;
    }

    public static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return intent;
    }

    public static Intent d(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent e(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static boolean l(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    public final void f(Intent intent, int i10, d dVar) {
        j.get().debug(f15813d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new b(this.f15814a, i10, dVar).a();
    }

    public final void g(Intent intent, int i10, d dVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.f15816c) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                j jVar = j.get();
                String str = f15813d;
                jVar.debug(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.f15815b.containsKey(string)) {
                    j.get().debug(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    c cVar = new c(this.f15814a, i10, string, dVar);
                    this.f15815b.put(string, cVar);
                    cVar.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(Intent intent, int i10) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z10 = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        j.get().debug(f15813d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
        onExecuted(string, z10);
    }

    public final void i(Intent intent, int i10, d dVar) {
        j.get().debug(f15813d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
        dVar.e().rescheduleEligibleWork();
    }

    public final void j(Intent intent, int i10, d dVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        j jVar = j.get();
        String str = f15813d;
        jVar.debug(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase workDatabase = dVar.e().getWorkDatabase();
        workDatabase.beginTransaction();
        try {
            r workSpec = workDatabase.workSpecDao().getWorkSpec(string);
            if (workSpec == null) {
                j.get().warning(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (workSpec.state.isFinished()) {
                j.get().warning(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long jCalculateNextRunTime = workSpec.calculateNextRunTime();
            if (workSpec.hasConstraints()) {
                j.get().debug(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jCalculateNextRunTime)), new Throwable[0]);
                m6.a.setAlarm(this.f15814a, dVar.e(), string, jCalculateNextRunTime);
                dVar.i(new d.b(dVar, a(this.f15814a), i10));
            } else {
                j.get().debug(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jCalculateNextRunTime)), new Throwable[0]);
                m6.a.setAlarm(this.f15814a, dVar.e(), string, jCalculateNextRunTime);
            }
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
        }
    }

    public final void k(Intent intent, d dVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        j.get().debug(f15813d, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        dVar.e().stopWork(string);
        m6.a.cancelAlarm(this.f15814a, dVar.e(), string);
        dVar.onExecuted(string, false);
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f15816c) {
            z10 = !this.f15815b.isEmpty();
        }
        return z10;
    }

    public void n(Intent intent, int i10, d dVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            f(intent, i10, dVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            i(intent, i10, dVar);
            return;
        }
        if (!l(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            j.get().error(f15813d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            j(intent, i10, dVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            g(intent, i10, dVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            k(intent, dVar);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            h(intent, i10);
        } else {
            j.get().warning(f15813d, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }

    @Override // k6.b
    public void onExecuted(@NonNull String str, boolean z10) {
        synchronized (this.f15816c) {
            try {
                k6.b bVar = (k6.b) this.f15815b.remove(str);
                if (bVar != null) {
                    bVar.onExecuted(str, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
