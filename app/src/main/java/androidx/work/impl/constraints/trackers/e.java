package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.j;

/* JADX INFO: loaded from: classes3.dex */
public class e extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f15862h = j.tagWithPrefix("NetworkStateTracker");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConnectivityManager f15863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f15864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f15865g;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            j.get().debug(e.f15862h, "Network broadcast received", new Throwable[0]);
            e eVar = e.this;
            eVar.setState(eVar.a());
        }
    }

    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
            j.get().debug(e.f15862h, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.setState(eVar.a());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            j.get().debug(e.f15862h, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.setState(eVar.a());
        }
    }

    public e(@NonNull Context context, @NonNull t6.a aVar) {
        super(context, aVar);
        this.f15863e = (ConnectivityManager) this.mAppContext.getSystemService("connectivity");
        if (c()) {
            this.f15864f = new b();
        } else {
            this.f15865g = new a();
        }
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public o6.b a() {
        NetworkInfo activeNetworkInfo = this.f15863e.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zB = b();
        boolean zIsActiveNetworkMetered = a5.a.isActiveNetworkMetered(this.f15863e);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new o6.b(z11, zB, zIsActiveNetworkMetered, z10);
    }

    public boolean b() {
        try {
            NetworkCapabilities networkCapabilities = this.f15863e.getNetworkCapabilities(this.f15863e.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e10) {
            j.get().error(f15862h, "Unable to validate active network", e10);
            return false;
        }
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void startTracking() {
        if (!c()) {
            j.get().debug(f15862h, "Registering broadcast receiver", new Throwable[0]);
            this.mAppContext.registerReceiver(this.f15865g, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            j.get().debug(f15862h, "Registering network callback", new Throwable[0]);
            this.f15863e.registerDefaultNetworkCallback(this.f15864f);
        } catch (IllegalArgumentException | SecurityException e10) {
            j.get().error(f15862h, "Received exception while registering network callback", e10);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void stopTracking() {
        if (!c()) {
            j.get().debug(f15862h, "Unregistering broadcast receiver", new Throwable[0]);
            this.mAppContext.unregisterReceiver(this.f15865g);
            return;
        }
        try {
            j.get().debug(f15862h, "Unregistering network callback", new Throwable[0]);
            this.f15863e.unregisterNetworkCallback(this.f15864f);
        } catch (IllegalArgumentException | SecurityException e10) {
            j.get().error(f15862h, "Received exception while unregistering network callback", e10);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public o6.b getInitialState() {
        return a();
    }
}
