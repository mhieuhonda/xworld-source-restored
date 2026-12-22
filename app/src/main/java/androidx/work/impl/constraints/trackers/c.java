package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.work.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f15853f = j.tagWithPrefix("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BroadcastReceiver f15854e;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.onBroadcastReceive(context, intent);
            }
        }
    }

    public c(@NonNull Context context, @NonNull t6.a aVar) {
        super(context, aVar);
        this.f15854e = new a();
    }

    public abstract IntentFilter getIntentFilter();

    public abstract void onBroadcastReceive(Context context, @NonNull Intent intent);

    @Override // androidx.work.impl.constraints.trackers.d
    public void startTracking() {
        j.get().debug(f15853f, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.mAppContext.registerReceiver(this.f15854e, getIntentFilter());
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void stopTracking() {
        j.get().debug(f15853f, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.mAppContext.unregisterReceiver(this.f15854e);
    }
}
