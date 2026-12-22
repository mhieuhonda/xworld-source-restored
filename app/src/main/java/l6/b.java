package l6;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo;
import androidx.work.j;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k6.e;
import o6.c;
import o6.d;
import r6.r;
import s6.k;

/* JADX INFO: loaded from: classes3.dex */
public class b implements e, c, k6.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f32876i = j.tagWithPrefix("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k6.j f32878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f32879c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f32881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32882f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f32884h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f32880d = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f32883g = new Object();

    public b(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull t6.a aVar2, @NonNull k6.j jVar) {
        this.f32877a = context;
        this.f32878b = jVar;
        this.f32879c = new d(context, aVar2, this);
        this.f32881e = new a(this, aVar.getRunnableScheduler());
    }

    public final void a() {
        this.f32884h = Boolean.valueOf(k.isDefaultProcess(this.f32877a, this.f32878b.getConfiguration()));
    }

    public final void b() {
        if (this.f32882f) {
            return;
        }
        this.f32878b.getProcessor().addExecutionListener(this);
        this.f32882f = true;
    }

    public final void c(String str) {
        synchronized (this.f32883g) {
            try {
                Iterator it = this.f32880d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    r rVar = (r) it.next();
                    if (rVar.f45089id.equals(str)) {
                        j.get().debug(f32876i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f32880d.remove(rVar);
                        this.f32879c.replace(this.f32880d);
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // k6.e
    public void cancel(@NonNull String str) {
        if (this.f32884h == null) {
            a();
        }
        if (!this.f32884h.booleanValue()) {
            j.get().info(f32876i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        b();
        j.get().debug(f32876i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f32881e;
        if (aVar != null) {
            aVar.unschedule(str);
        }
        this.f32878b.stopWork(str);
    }

    @Override // k6.e
    public boolean hasLimitedSchedulingSlots() {
        return false;
    }

    @Override // o6.c
    public void onAllConstraintsMet(@NonNull List<String> list) {
        for (String str : list) {
            j.get().debug(f32876i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f32878b.startWork(str);
        }
    }

    @Override // o6.c
    public void onAllConstraintsNotMet(@NonNull List<String> list) {
        for (String str : list) {
            j.get().debug(f32876i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f32878b.stopWork(str);
        }
    }

    @Override // k6.b
    public void onExecuted(@NonNull String str, boolean z10) {
        c(str);
    }

    @Override // k6.e
    public void schedule(@NonNull r... rVarArr) {
        if (this.f32884h == null) {
            a();
        }
        if (!this.f32884h.booleanValue()) {
            j.get().info(f32876i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        b();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (r rVar : rVarArr) {
            long jCalculateNextRunTime = rVar.calculateNextRunTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (rVar.state == WorkInfo.State.ENQUEUED) {
                if (jCurrentTimeMillis < jCalculateNextRunTime) {
                    a aVar = this.f32881e;
                    if (aVar != null) {
                        aVar.schedule(rVar);
                    }
                } else if (rVar.hasConstraints()) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (rVar.constraints.requiresDeviceIdle()) {
                        j.get().debug(f32876i, String.format("Ignoring WorkSpec %s, Requires device idle.", rVar), new Throwable[0]);
                    } else if (i10 < 24 || !rVar.constraints.hasContentUriTriggers()) {
                        hashSet.add(rVar);
                        hashSet2.add(rVar.f45089id);
                    } else {
                        j.get().debug(f32876i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", rVar), new Throwable[0]);
                    }
                } else {
                    j.get().debug(f32876i, String.format("Starting work for %s", rVar.f45089id), new Throwable[0]);
                    this.f32878b.startWork(rVar.f45089id);
                }
            }
        }
        synchronized (this.f32883g) {
            try {
                if (!hashSet.isEmpty()) {
                    j.get().debug(f32876i, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f32880d.addAll(hashSet);
                    this.f32879c.replace(this.f32880d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setDelayedWorkTracker(@NonNull a aVar) {
        this.f32881e = aVar;
    }

    public b(@NonNull Context context, @NonNull k6.j jVar, @NonNull d dVar) {
        this.f32877a = context;
        this.f32878b = jVar;
        this.f32879c = dVar;
    }
}
