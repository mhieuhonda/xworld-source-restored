package io.adjoe.sdk.internal;

import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import androidx.core.content.ContextCompat;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.r4;
import io.adjoe.core.net.z3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceStatusService extends Service {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LogTag f27761c = f7.f26069k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DeviceStatusTracker f27762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r4 f27763b;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f27763b;
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.f27763b = new r4();
        try {
            IntentFilter intentFilter = new IntentFilter();
            int i10 = Build.VERSION.SDK_INT;
            intentFilter.addAction("android.intent.action.DREAMING_STARTED");
            intentFilter.addAction("android.intent.action.DREAMING_STOPPED");
            if (i10 >= 26) {
                intentFilter.addAction("android.intent.action.USER_PRESENT");
            }
            if (intentFilter.countActions() > 0) {
                this.f27762a = new DeviceStatusTracker();
                ContextCompat.registerReceiver(getApplicationContext(), this.f27762a, intentFilter, 4);
                ((JoeLogger) e7.f26033a.getValue()).trace("Registered DeviceStatusTracker Intent Receiver").withTag(f27761c).log();
            }
        } catch (Exception e10) {
            io.adjoe.core.net.o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error in DeviceStatusService onCreate"), new LogTag[]{f27761c}, e10);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        try {
            ((cf) z3.Z.getValue()).a("o", Boolean.FALSE);
            DeviceStatusTracker deviceStatusTracker = this.f27762a;
            if (deviceStatusTracker != null) {
                unregisterReceiver(deviceStatusTracker);
            }
        } catch (Exception e10) {
            io.adjoe.core.net.o.a(((JoeLogger) e7.f26033a.getValue()).warn("Error in DeviceStatusService onDestroy"), new LogTag[]{f27761c}, e10);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        PushAutoTrackHelper.onServiceStartCommand(this, intent, i10, i11);
        super.onStartCommand(intent, i10, i11);
        return 1;
    }
}
