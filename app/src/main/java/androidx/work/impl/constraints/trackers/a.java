package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.work.j;

/* JADX INFO: loaded from: classes3.dex */
public class a extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f15851g = j.tagWithPrefix("BatteryChrgTracker");

    public a(@NonNull Context context, @NonNull t6.a aVar) {
        super(context, aVar);
    }

    public final boolean a(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public IntentFilter getIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public void onBroadcastReceive(Context context, @NonNull Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        j.get().debug(f15851g, String.format("Received %s", action), new Throwable[0]);
        switch (action) {
            case "android.intent.action.ACTION_POWER_DISCONNECTED":
                setState(Boolean.FALSE);
                break;
            case "android.os.action.DISCHARGING":
                setState(Boolean.FALSE);
                break;
            case "android.os.action.CHARGING":
                setState(Boolean.TRUE);
                break;
            case "android.intent.action.ACTION_POWER_CONNECTED":
                setState(Boolean.TRUE);
                break;
        }
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public Boolean getInitialState() {
        Intent intentRegisterReceiver = this.mAppContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(a(intentRegisterReceiver));
        }
        j.get().error(f15851g, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }
}
