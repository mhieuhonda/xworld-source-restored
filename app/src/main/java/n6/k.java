package n6;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.c;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f33431b = androidx.work.j.tagWithPrefix("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f33432a;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33433a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f33433a = iArr;
            try {
                iArr[NetworkType.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33433a[NetworkType.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33433a[NetworkType.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33433a[NetworkType.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33433a[NetworkType.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public k(Context context) {
        this.f33432a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    public static JobInfo.TriggerContentUri b(c.a aVar) {
        boolean zShouldTriggerForDescendants = aVar.shouldTriggerForDescendants();
        i.a();
        return h.a(aVar.getUri(), zShouldTriggerForDescendants ? 1 : 0);
    }

    public static int c(NetworkType networkType) {
        int i10 = a.f33433a[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 != 4) {
            if (i10 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        androidx.work.j.get().debug(f33431b, String.format("API version too low. Cannot convert network type value %s", networkType), new Throwable[0]);
        return 1;
    }

    public static void d(JobInfo.Builder builder, NetworkType networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(networkType));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    public JobInfo a(r rVar, int i10) {
        androidx.work.b bVar = rVar.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", rVar.f45089id);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", rVar.isPeriodic());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f33432a).setRequiresCharging(bVar.requiresCharging()).setRequiresDeviceIdle(bVar.requiresDeviceIdle()).setExtras(persistableBundle);
        d(extras, bVar.getRequiredNetworkType());
        if (!bVar.requiresDeviceIdle()) {
            extras.setBackoffCriteria(rVar.backoffDelayDuration, rVar.backoffPolicy == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(rVar.calculateNextRunTime() - System.currentTimeMillis(), 0L);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!rVar.expedited) {
            extras.setImportantWhileForeground(true);
        }
        if (i11 >= 24 && bVar.hasContentUriTriggers()) {
            Iterator<c.a> it = bVar.getContentUriTriggers().getTriggers().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(bVar.getTriggerContentUpdateDelay());
            extras.setTriggerContentMaxDelay(bVar.getTriggerMaxContentDelay());
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(bVar.requiresBatteryNotLow());
            extras.setRequiresStorageNotLow(bVar.requiresStorageNotLow());
        }
        boolean z10 = rVar.runAttemptCount > 0;
        boolean z11 = jMax > 0;
        if (androidx.core.os.a.isAtLeastS() && rVar.expedited && !z10 && !z11) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
