package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.j;
import s6.h;

/* JADX INFO: loaded from: classes3.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15804a = j.tagWithPrefix("ConstrntProxyUpdtRecvr");

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f15805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f15806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BroadcastReceiver.PendingResult f15807c;

        public a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f15805a = intent;
            this.f15806b = context;
            this.f15807c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f15805a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f15805a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f15805a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f15805a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                j.get().debug(ConstraintProxyUpdateReceiver.f15804a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                h.setComponentEnabled(this.f15806b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                h.setComponentEnabled(this.f15806b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                h.setComponentEnabled(this.f15806b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                h.setComponentEnabled(this.f15806b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f15807c.finish();
            }
        }
    }

    public static Intent newConstraintProxyUpdateIntent(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            k6.j.getInstance(context).getWorkTaskExecutor().executeOnBackgroundThread(new a(intent, context, goAsync()));
        } else {
            j.get().debug(f15804a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
        }
    }
}
