package com.tapjoy;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyAdIdClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22192c;

    public TapjoyAdIdClient(Context context) {
        this.f22190a = context;
    }

    public String getAdvertisingId() {
        return this.f22191b;
    }

    public boolean isAdTrackingEnabled() {
        return this.f22192c;
    }

    public boolean setupAdIdInfo() {
        try {
            this.f22191b = AdvertisingIdClient.getAdvertisingIdInfo(this.f22190a).getId();
            this.f22192c = !r1.isLimitAdTrackingEnabled();
            return true;
        } catch (Error | Exception unused) {
            return false;
        }
    }

    public boolean setupAdIdInfoReflection() {
        try {
            int i10 = AdvertisingIdClient.f18364a;
            Method method = AdvertisingIdClient.class.getMethod("getAdvertisingIdInfo", Context.class);
            TapjoyLog.d("TapjoyAdIdClient", "Found method: " + method);
            Object objInvoke = method.invoke(AdvertisingIdClient.class, this.f22190a);
            Method method2 = objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", null);
            Method method3 = objInvoke.getClass().getMethod("getId", null);
            this.f22192c = !((Boolean) method2.invoke(objInvoke, null)).booleanValue();
            this.f22191b = (String) method3.invoke(objInvoke, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
