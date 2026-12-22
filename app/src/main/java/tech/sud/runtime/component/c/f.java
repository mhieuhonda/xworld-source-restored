package tech.sud.runtime.component.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f46215a = {"none", TapjoyConstants.TJC_CONNECTION_TYPE_WIFI, "mobile", "ethernet", "unknown"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f46216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f46217c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final tech.sud.runtime.core.g f46218d;

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<b> f46219a;

        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            int iB = f.b(context);
            tech.sud.runtime.component.h.f.c("SudNative", "J: Network state changed to " + f.b(iB));
            WeakReference<b> weakReference = this.f46219a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f46219a.get().a(iB);
        }
    }

    public class b {
        public b() {
        }

        public void a(int i10) {
            f.this.f46218d.b(2, i10);
        }
    }

    public f(tech.sud.runtime.core.g gVar, Context context) {
        this.f46218d = gVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        a aVar = new a();
        this.f46216b = aVar;
        context.registerReceiver(aVar, intentFilter);
    }

    public static int b(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")) == null) {
            return 0;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (SecurityException e10) {
            tech.sud.runtime.component.h.f.e("SudNative", "J: NetworkState: " + e10.toString());
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            switch (a((TelephonyManager) context.getApplicationContext().getSystemService("phone"), connectivityManager)) {
            }
            return 0;
        }
        if (type != 1) {
            return type != 9 ? 4 : 3;
        }
        return 1;
    }

    public void a(Context context) {
        this.f46217c = null;
        a aVar = this.f46216b;
        if (aVar != null) {
            aVar.f46219a = null;
            try {
                context.unregisterReceiver(aVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f46216b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i10) {
        int i11;
        int i12 = i10 & 255;
        if (i12 > 4) {
            i12 = 4;
        }
        String str = f46215a[i12];
        if (i12 != 2 || (i11 = (i10 >> 8) & 255) == 0) {
            return str;
        }
        return str + "_" + i11 + "g";
    }

    private static int a(TelephonyManager telephonyManager, ConnectivityManager connectivityManager) {
        if (telephonyManager != null) {
            try {
                return telephonyManager.getNetworkType();
            } catch (Exception unused) {
            }
        }
        try {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            if (networkInfo == null) {
                return 0;
            }
            NetworkInfo.State state = networkInfo.getState();
            if (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING) {
                return networkInfo.getSubtype();
            }
            return 0;
        } catch (Exception unused2) {
            return 0;
        }
    }

    public void a() {
        this.f46217c = new b();
        this.f46216b.f46219a = new WeakReference<>(this.f46217c);
    }
}
