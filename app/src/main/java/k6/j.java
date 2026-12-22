package k6;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.g0;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.R$bool;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.j;
import androidx.work.l;
import androidx.work.m;
import androidx.work.p;
import androidx.work.q;
import androidx.work.s;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import r6.r;
import s6.o;

/* JADX INFO: loaded from: classes3.dex */
public class j extends q {
    public static final int MAX_PRE_JOB_SCHEDULER_API_LEVEL = 22;
    public static final int MIN_JOB_SCHEDULER_API_LEVEL = 23;
    public static final String REMOTE_WORK_MANAGER_CLIENT = "androidx.work.multiprocess.RemoteWorkManagerClient";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f30029k = androidx.work.j.tagWithPrefix("WorkManagerImpl");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static j f30030l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static j f30031m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f30032n = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.work.a f30034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WorkDatabase f30035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t6.a f30036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f30037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f30038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s6.i f30039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f30041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile u6.b f30042j;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.a f30043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ s6.i f30044b;

        public a(androidx.work.impl.utils.futures.a aVar, s6.i iVar) {
            this.f30043a = aVar;
            this.f30044b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f30043a.set(Long.valueOf(this.f30044b.getLastCancelAllTimeMillis()));
            } catch (Throwable th2) {
                this.f30043a.setException(th2);
            }
        }
    }

    public class b implements v1.a {
        public b() {
        }

        @Override // v1.a
        public WorkInfo apply(List<r.c> list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0).toWorkInfo();
        }
    }

    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull t6.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(R$bool.workmanager_test_configuration));
    }

    @Deprecated
    public static j getInstance() {
        synchronized (f30032n) {
            try {
                j jVar = f30030l;
                if (jVar != null) {
                    return jVar;
                }
                return f30031m;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void initialize(@NonNull Context context, @NonNull androidx.work.a aVar) {
        synchronized (f30032n) {
            try {
                j jVar = f30030l;
                if (jVar != null && f30031m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (jVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f30031m == null) {
                        f30031m = new j(applicationContext, aVar, new t6.b(aVar.getTaskExecutor()));
                    }
                    f30030l = f30031m;
                }
            } finally {
            }
        }
    }

    public static void setDelegate(j jVar) {
        synchronized (f30032n) {
            f30030l = jVar;
        }
    }

    public g0 a(List list) {
        return s6.g.dedupedMappedLiveDataFor(this.f30035c.workSpecDao().getWorkStatusPojoLiveDataForIds(list), r.WORK_INFO_MAPPER, this.f30036d);
    }

    public final void b(Context context, androidx.work.a aVar, t6.a aVar2, WorkDatabase workDatabase, List list, d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.f30033a = applicationContext;
        this.f30034b = aVar;
        this.f30036d = aVar2;
        this.f30035c = workDatabase;
        this.f30037e = list;
        this.f30038f = dVar;
        this.f30039g = new s6.i(workDatabase);
        this.f30040h = false;
        if (Build.VERSION.SDK_INT >= 24 && applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f30036d.executeOnBackgroundThread(new ForceStopRunnable(applicationContext, this));
    }

    @Override // androidx.work.q
    @NonNull
    public p beginUniqueWork(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<androidx.work.k> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new g(this, str, existingWorkPolicy, list);
    }

    @Override // androidx.work.q
    @NonNull
    public p beginWith(@NonNull List<androidx.work.k> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new g(this, list);
    }

    public final void c() {
        try {
            this.f30042j = (u6.b) Class.forName(REMOTE_WORK_MANAGER_CLIENT).getConstructor(Context.class, j.class).newInstance(this.f30033a, this);
        } catch (Throwable th2) {
            androidx.work.j.get().debug(f30029k, "Unable to initialize multi-process support", th2);
        }
    }

    @Override // androidx.work.q
    @NonNull
    public l cancelAllWork() {
        s6.a aVarForAll = s6.a.forAll(this);
        this.f30036d.executeOnBackgroundThread(aVarForAll);
        return aVarForAll.getOperation();
    }

    @Override // androidx.work.q
    @NonNull
    public l cancelAllWorkByTag(@NonNull String str) {
        s6.a aVarForTag = s6.a.forTag(str, this);
        this.f30036d.executeOnBackgroundThread(aVarForTag);
        return aVarForTag.getOperation();
    }

    @Override // androidx.work.q
    @NonNull
    public l cancelUniqueWork(@NonNull String str) {
        s6.a aVarForName = s6.a.forName(str, this, true);
        this.f30036d.executeOnBackgroundThread(aVarForName);
        return aVarForName.getOperation();
    }

    @Override // androidx.work.q
    @NonNull
    public l cancelWorkById(@NonNull UUID uuid) {
        s6.a aVarForId = s6.a.forId(uuid, this);
        this.f30036d.executeOnBackgroundThread(aVarForId);
        return aVarForId.getOperation();
    }

    @Override // androidx.work.q
    @NonNull
    public PendingIntent createCancelPendingIntent(@NonNull UUID uuid) {
        return PendingIntent.getService(this.f30033a, 0, androidx.work.impl.foreground.a.createCancelWorkIntent(this.f30033a, uuid.toString()), androidx.core.os.a.isAtLeastS() ? 167772160 : 134217728);
    }

    @NonNull
    public List<e> createSchedulers(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull t6.a aVar2) {
        return Arrays.asList(f.a(context, this), new l6.b(context, aVar, aVar2, this));
    }

    @NonNull
    public g createWorkContinuationForUniquePeriodicWork(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull m mVar) {
        return new g(this, str, existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP ? ExistingWorkPolicy.KEEP : ExistingWorkPolicy.REPLACE, Collections.singletonList(mVar));
    }

    @Override // androidx.work.q
    @NonNull
    public l enqueue(@NonNull List<? extends s> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).enqueue();
    }

    @Override // androidx.work.q
    @NonNull
    public l enqueueUniquePeriodicWork(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull m mVar) {
        return createWorkContinuationForUniquePeriodicWork(str, existingPeriodicWorkPolicy, mVar).enqueue();
    }

    @Override // androidx.work.q
    @NonNull
    public l enqueueUniqueWork(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<androidx.work.k> list) {
        return new g(this, str, existingWorkPolicy, list).enqueue();
    }

    @NonNull
    public Context getApplicationContext() {
        return this.f30033a;
    }

    @NonNull
    public androidx.work.a getConfiguration() {
        return this.f30034b;
    }

    @Override // androidx.work.q
    @NonNull
    public ListenableFuture<Long> getLastCancelAllTimeMillis() {
        androidx.work.impl.utils.futures.a aVarCreate = androidx.work.impl.utils.futures.a.create();
        this.f30036d.executeOnBackgroundThread(new a(aVarCreate, this.f30039g));
        return aVarCreate;
    }

    @Override // androidx.work.q
    @NonNull
    public g0 getLastCancelAllTimeMillisLiveData() {
        return this.f30039g.getLastCancelAllTimeMillisLiveData();
    }

    @NonNull
    public s6.i getPreferenceUtils() {
        return this.f30039g;
    }

    @NonNull
    public d getProcessor() {
        return this.f30038f;
    }

    public u6.b getRemoteWorkManager() {
        if (this.f30042j == null) {
            synchronized (f30032n) {
                try {
                    if (this.f30042j == null) {
                        c();
                        if (this.f30042j == null && !TextUtils.isEmpty(this.f30034b.getDefaultProcessName())) {
                            throw new IllegalStateException("Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f30042j;
    }

    @NonNull
    public List<e> getSchedulers() {
        return this.f30037e;
    }

    @NonNull
    public WorkDatabase getWorkDatabase() {
        return this.f30035c;
    }

    @Override // androidx.work.q
    @NonNull
    public ListenableFuture<WorkInfo> getWorkInfoById(@NonNull UUID uuid) {
        s6.p pVarForUUID = s6.p.forUUID(this, uuid);
        this.f30036d.getBackgroundExecutor().execute(pVarForUUID);
        return pVarForUUID.getFuture();
    }

    @Override // androidx.work.q
    @NonNull
    public g0 getWorkInfoByIdLiveData(@NonNull UUID uuid) {
        return s6.g.dedupedMappedLiveDataFor(this.f30035c.workSpecDao().getWorkStatusPojoLiveDataForIds(Collections.singletonList(uuid.toString())), new b(), this.f30036d);
    }

    @Override // androidx.work.q
    @NonNull
    public ListenableFuture<List<WorkInfo>> getWorkInfos(@NonNull androidx.work.r rVar) {
        s6.p pVarForWorkQuerySpec = s6.p.forWorkQuerySpec(this, rVar);
        this.f30036d.getBackgroundExecutor().execute(pVarForWorkQuerySpec);
        return pVarForWorkQuerySpec.getFuture();
    }

    @Override // androidx.work.q
    @NonNull
    public ListenableFuture<List<WorkInfo>> getWorkInfosByTag(@NonNull String str) {
        s6.p pVarForTag = s6.p.forTag(this, str);
        this.f30036d.getBackgroundExecutor().execute(pVarForTag);
        return pVarForTag.getFuture();
    }

    @Override // androidx.work.q
    @NonNull
    public g0 getWorkInfosByTagLiveData(@NonNull String str) {
        return s6.g.dedupedMappedLiveDataFor(this.f30035c.workSpecDao().getWorkStatusPojoLiveDataForTag(str), r.WORK_INFO_MAPPER, this.f30036d);
    }

    @Override // androidx.work.q
    @NonNull
    public ListenableFuture<List<WorkInfo>> getWorkInfosForUniqueWork(@NonNull String str) {
        s6.p pVarForUniqueWork = s6.p.forUniqueWork(this, str);
        this.f30036d.getBackgroundExecutor().execute(pVarForUniqueWork);
        return pVarForUniqueWork.getFuture();
    }

    @Override // androidx.work.q
    @NonNull
    public g0 getWorkInfosForUniqueWorkLiveData(@NonNull String str) {
        return s6.g.dedupedMappedLiveDataFor(this.f30035c.workSpecDao().getWorkStatusPojoLiveDataForName(str), r.WORK_INFO_MAPPER, this.f30036d);
    }

    @Override // androidx.work.q
    @NonNull
    public g0 getWorkInfosLiveData(@NonNull androidx.work.r rVar) {
        return s6.g.dedupedMappedLiveDataFor(this.f30035c.rawWorkInfoDao().getWorkInfoPojosLiveData(s6.m.workQueryToRawQuery(rVar)), r.WORK_INFO_MAPPER, this.f30036d);
    }

    @NonNull
    public t6.a getWorkTaskExecutor() {
        return this.f30036d;
    }

    public void onForceStopRunnableCompleted() {
        synchronized (f30032n) {
            try {
                this.f30040h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f30041i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f30041i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.work.q
    @NonNull
    public l pruneWork() {
        s6.l lVar = new s6.l(this);
        this.f30036d.executeOnBackgroundThread(lVar);
        return lVar.getOperation();
    }

    public void rescheduleEligibleWork() {
        n6.l.cancelAll(getApplicationContext());
        getWorkDatabase().workSpecDao().resetScheduledState();
        f.schedule(getConfiguration(), getWorkDatabase(), getSchedulers());
    }

    public void setReschedulePendingResult(@NonNull BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f30032n) {
            try {
                this.f30041i = pendingResult;
                if (this.f30040h) {
                    pendingResult.finish();
                    this.f30041i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void startWork(@NonNull String str) {
        startWork(str, null);
    }

    public void stopForegroundWork(@NonNull String str) {
        this.f30036d.executeOnBackgroundThread(new s6.q(this, str, true));
    }

    public void stopWork(@NonNull String str) {
        this.f30036d.executeOnBackgroundThread(new s6.q(this, str, false));
    }

    public void startWork(@NonNull String str, WorkerParameters.a aVar) {
        this.f30036d.executeOnBackgroundThread(new o(this, str, aVar));
    }

    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull t6.a aVar2, boolean z10) {
        this(context, aVar, aVar2, WorkDatabase.create(context.getApplicationContext(), aVar2.getBackgroundExecutor(), z10));
    }

    @NonNull
    public static j getInstance(@NonNull Context context) {
        j jVar;
        synchronized (f30032n) {
            try {
                jVar = getInstance();
                if (jVar == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull t6.a aVar2, @NonNull WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        androidx.work.j.setLogger(new j.a(aVar.getMinimumLoggingLevel()));
        List<e> listCreateSchedulers = createSchedulers(applicationContext, aVar, aVar2);
        b(context, aVar, aVar2, workDatabase, listCreateSchedulers, new d(context, aVar, aVar2, workDatabase, listCreateSchedulers));
    }

    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull t6.a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<e> list, @NonNull d dVar) {
        b(context, aVar, aVar2, workDatabase, list, dVar);
    }
}
