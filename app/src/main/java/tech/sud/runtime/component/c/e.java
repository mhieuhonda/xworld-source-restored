package tech.sud.runtime.component.c;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Process;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import tech.sud.runtime.core.JNIShell;

/* JADX INFO: loaded from: classes8.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f46205a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityManager f46208d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f46210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduledExecutorService f46211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ComponentCallbacks2 f46212h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicLong f46206b = new AtomicLong(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f46207c = new int[1];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46209e = false;

    public e(Context context) {
        this.f46205a = 0L;
        this.f46210f = false;
        ComponentCallbacks2 componentCallbacks2 = new ComponentCallbacks2() { // from class: tech.sud.runtime.component.c.e.1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i10) {
                e.this.a(i10);
            }
        };
        this.f46212h = componentCallbacks2;
        this.f46208d = (ActivityManager) context.getSystemService("activity");
        int iMyPid = Process.myPid();
        boolean zDeviceIs64Bit = JNIShell.deviceIs64Bit();
        this.f46210f = false;
        if (!zDeviceIs64Bit) {
            long jB = b();
            this.f46205a = jB;
            if (jB > 3000000) {
                this.f46205a = 3000000L;
                this.f46210f = true;
            }
            this.f46207c[0] = iMyPid;
        }
        context.registerComponentCallbacks(componentCallbacks2);
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.f46211g = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: tech.sud.runtime.component.c.e.2
            @Override // java.lang.Runnable
            public void run() {
                e.this.a(e.this.f46208d.getProcessMemoryInfo(e.this.f46207c)[0].getTotalPss());
            }
        }, 2L, 2L, TimeUnit.SECONDS);
    }

    private void c() {
        this.f46209e = true;
    }

    private long b() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
            } while (!line.contains("MemTotal"));
            bufferedReader.close();
            String[] strArrSplit = line.split(" kB")[0].split(" ");
            return Integer.parseInt(strArrSplit[strArrSplit.length - 1]);
        } catch (Exception unused) {
            tech.sud.runtime.component.h.f.d("Memory", "getTotalMemory failed");
            return 0L;
        }
    }

    public void a(Context context) {
        this.f46211g.shutdown();
        try {
            context.unregisterComponentCallbacks(this.f46212h);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public boolean a() {
        if (!this.f46209e) {
            return this.f46210f && this.f46206b.get() >= this.f46205a;
        }
        this.f46209e = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10) {
        this.f46206b.set(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        if (i10 == 5 || i10 == 10 || i10 == 15) {
            c();
        } else if (i10 == 40 || i10 == 60 || i10 == 80) {
            c();
        }
    }
}
