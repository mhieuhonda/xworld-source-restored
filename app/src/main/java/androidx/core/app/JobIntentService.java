package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import com.facebook.AuthenticationTokenClaims;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class JobIntentService extends Service {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f12198h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f12199i = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f12200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f12201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f12202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12203d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12204e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12205f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f12206g;

    public final class a extends AsyncTask {
        public a() {
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e eVarA = JobIntentService.this.a();
                if (eVarA == null) {
                    return null;
                }
                JobIntentService.this.onHandleWork(eVarA.getIntent());
                eVarA.complete();
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled(Void r12) {
            JobIntentService.this.e();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r12) {
            JobIntentService.this.e();
        }
    }

    public interface b {
        IBinder compatGetBinder();

        e dequeueWork();
    }

    public static final class c extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f12208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final PowerManager.WakeLock f12209e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final PowerManager.WakeLock f12210f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f12211g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f12212h;

        public c(Context context, ComponentName componentName) {
            super(componentName);
            this.f12208d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f12209e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f12210f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.h
        public void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f12223a);
            if (this.f12208d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f12211g) {
                            this.f12211g = true;
                            if (!this.f12212h) {
                                this.f12209e.acquire(60000L);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void serviceProcessingFinished() {
            synchronized (this) {
                try {
                    if (this.f12212h) {
                        if (this.f12211g) {
                            this.f12209e.acquire(60000L);
                        }
                        this.f12212h = false;
                        this.f12210f.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void serviceProcessingStarted() {
            synchronized (this) {
                try {
                    if (!this.f12212h) {
                        this.f12212h = true;
                        this.f12210f.acquire(AuthenticationTokenClaims.MAX_TIME_SINCE_TOKEN_ISSUED);
                        this.f12209e.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void serviceStartReceived() {
            synchronized (this) {
                this.f12211g = false;
            }
        }
    }

    public final class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f12213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12214b;

        public d(Intent intent, int i10) {
            this.f12213a = intent;
            this.f12214b = i10;
        }

        @Override // androidx.core.app.JobIntentService.e
        public void complete() {
            JobIntentService.this.stopSelf(this.f12214b);
        }

        @Override // androidx.core.app.JobIntentService.e
        public Intent getIntent() {
            return this.f12213a;
        }
    }

    public interface e {
        void complete();

        Intent getIntent();
    }

    public static final class f extends JobServiceEngine implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final JobIntentService f12216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f12217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public JobParameters f12218c;

        public final class a implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final JobWorkItem f12219a;

            public a(JobWorkItem jobWorkItem) {
                this.f12219a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.e
            public void complete() {
                synchronized (f.this.f12217b) {
                    try {
                        JobParameters jobParameters = f.this.f12218c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f12219a);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.e
            public Intent getIntent() {
                return this.f12219a.getIntent();
            }
        }

        public f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f12217b = new Object();
            this.f12216a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.b
        public IBinder compatGetBinder() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.b
        public e dequeueWork() {
            synchronized (this.f12217b) {
                try {
                    JobParameters jobParameters = this.f12218c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f12216a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean onStartJob(JobParameters jobParameters) {
            this.f12218c = jobParameters;
            this.f12216a.c(false);
            return true;
        }

        public boolean onStopJob(JobParameters jobParameters) {
            boolean zB = this.f12216a.b();
            synchronized (this.f12217b) {
                this.f12218c = null;
            }
            return zB;
        }
    }

    public static final class g extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final JobInfo f12221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final JobScheduler f12222e;

        public g(Context context, ComponentName componentName, int i10) {
            super(componentName);
            b(i10);
            this.f12221d = new JobInfo.Builder(i10, this.f12223a).setOverrideDeadline(0L).build();
            this.f12222e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.h
        public void a(Intent intent) {
            this.f12222e.enqueue(this.f12221d, m.a(intent));
        }
    }

    public static abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f12223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12225c;

        public h(ComponentName componentName) {
            this.f12223a = componentName;
        }

        public abstract void a(Intent intent);

        public void b(int i10) {
            if (!this.f12224b) {
                this.f12224b = true;
                this.f12225c = i10;
            } else {
                if (this.f12225c == i10) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i10 + " is different than previous " + this.f12225c);
            }
        }

        public void serviceProcessingFinished() {
        }

        public void serviceProcessingStarted() {
        }

        public void serviceStartReceived() {
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f12206g = null;
        } else {
            this.f12206g = new ArrayList();
        }
    }

    public static h d(Context context, ComponentName componentName, boolean z10, int i10) {
        h cVar;
        HashMap map = f12199i;
        h hVar = (h) map.get(componentName);
        if (hVar != null) {
            return hVar;
        }
        if (Build.VERSION.SDK_INT < 26) {
            cVar = new c(context, componentName);
        } else {
            if (!z10) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            cVar = new g(context, componentName, i10);
        }
        map.put(componentName, cVar);
        return cVar;
    }

    public static void enqueueWork(@NonNull Context context, @NonNull Class<?> cls, int i10, @NonNull Intent intent) {
        enqueueWork(context, new ComponentName(context, cls), i10, intent);
    }

    public e a() {
        b bVar = this.f12200a;
        if (bVar != null) {
            return bVar.dequeueWork();
        }
        synchronized (this.f12206g) {
            try {
                if (this.f12206g.size() <= 0) {
                    return null;
                }
                return (e) this.f12206g.remove(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean b() {
        a aVar = this.f12202c;
        if (aVar != null) {
            aVar.cancel(this.f12203d);
        }
        this.f12204e = true;
        return onStopCurrentWork();
    }

    public void c(boolean z10) {
        if (this.f12202c == null) {
            this.f12202c = new a();
            h hVar = this.f12201b;
            if (hVar != null && z10) {
                hVar.serviceProcessingStarted();
            }
            this.f12202c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public void e() {
        ArrayList arrayList = this.f12206g;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f12202c = null;
                    ArrayList arrayList2 = this.f12206g;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        c(false);
                    } else if (!this.f12205f) {
                        this.f12201b.serviceProcessingFinished();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public boolean isStopped() {
        return this.f12204e;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.f12200a;
        if (bVar != null) {
            return bVar.compatGetBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f12200a = new f(this);
            this.f12201b = null;
        } else {
            this.f12200a = null;
            this.f12201b = d(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f12206g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f12205f = true;
                this.f12201b.serviceProcessingFinished();
            }
        }
    }

    public abstract void onHandleWork(@NonNull Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (this.f12206g == null) {
            return 2;
        }
        this.f12201b.serviceStartReceived();
        synchronized (this.f12206g) {
            ArrayList arrayList = this.f12206g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i11));
            c(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public void setInterruptIfStopped(boolean z10) {
        this.f12203d = z10;
    }

    public static void enqueueWork(@NonNull Context context, @NonNull ComponentName componentName, int i10, @NonNull Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f12198h) {
            h hVarD = d(context, componentName, true, i10);
            hVarD.b(i10);
            hVarD.a(intent);
        }
    }
}
