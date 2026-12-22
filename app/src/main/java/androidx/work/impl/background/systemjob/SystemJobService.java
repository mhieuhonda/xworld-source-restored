package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import androidx.work.j;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import k6.b;

/* JADX INFO: loaded from: classes3.dex */
public class SystemJobService extends JobService implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f15848c = j.tagWithPrefix("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k6.j f15849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f15850b = new HashMap();

    public static String a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            k6.j jVar = k6.j.getInstance(getApplicationContext());
            this.f15849a = jVar;
            jVar.getProcessor().addExecutionListener(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            j.get().warning(f15848c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        k6.j jVar = this.f15849a;
        if (jVar != null) {
            jVar.getProcessor().removeExecutionListener(this);
        }
    }

    @Override // k6.b
    public void onExecuted(@NonNull String str, boolean z10) {
        JobParameters jobParameters;
        j.get().debug(f15848c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f15850b) {
            jobParameters = (JobParameters) this.f15850b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        WorkerParameters.a aVar;
        if (this.f15849a == null) {
            j.get().debug(f15848c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            j.get().error(f15848c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f15850b) {
            try {
                if (this.f15850b.containsKey(strA)) {
                    j.get().debug(f15848c, String.format("Job is already being executed by SystemJobService: %s", strA), new Throwable[0]);
                    return false;
                }
                j.get().debug(f15848c, String.format("onStartJob for %s", strA), new Throwable[0]);
                this.f15850b.put(strA, jobParameters);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 24) {
                    aVar = new WorkerParameters.a();
                    if (jobParameters.getTriggeredContentUris() != null) {
                        aVar.triggeredContentUris = Arrays.asList(jobParameters.getTriggeredContentUris());
                    }
                    if (jobParameters.getTriggeredContentAuthorities() != null) {
                        aVar.triggeredContentAuthorities = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                    }
                    if (i10 >= 28) {
                        aVar.network = jobParameters.getNetwork();
                    }
                } else {
                    aVar = null;
                }
                this.f15849a.startWork(strA, aVar);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        if (this.f15849a == null) {
            j.get().debug(f15848c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            j.get().error(f15848c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        j.get().debug(f15848c, String.format("onStopJob for %s", strA), new Throwable[0]);
        synchronized (this.f15850b) {
            this.f15850b.remove(strA);
        }
        this.f15849a.stopWork(strA);
        return !this.f15849a.getProcessor().isCancelled(strA);
    }
}
