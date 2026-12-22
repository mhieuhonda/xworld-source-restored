package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.internal.w1;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyGpsHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22287d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22288e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f22290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f22291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f22292i;

    public TapjoyGpsHelper(Context context) {
        this.f22284a = context;
    }

    public void checkGooglePlayIntegration() throws TapjoyIntegrationException {
        if (!isGooglePlayServicesAvailable()) {
            throw new TapjoyIntegrationException("Tapjoy SDK is disabled because Google Play Services was not found. For more information about including the Google Play services client library visit http://developer.android.com/google/play-services/setup.html or http://tech.tapjoy.com/product-overview/sdk-change-log/tapjoy-and-identifiers");
        }
        if (!isGooglePlayManifestConfigured()) {
            throw new TapjoyIntegrationException("Failed to load manifest.xml meta-data, 'com.google.android.gms.version' not found. For more information about including the Google Play services client library visit http://developer.android.com/google/play-services/setup.html or http://tech.tapjoy.com/product-overview/sdk-change-log/tapjoy-and-identifiers");
        }
    }

    public String getAdvertisingId() {
        return this.f22285b;
    }

    public int getDeviceGooglePlayServicesVersion() {
        return this.f22287d;
    }

    public int getPackagedGooglePlayServicesVersion() {
        return this.f22288e;
    }

    public boolean isAdIdAvailable() {
        return this.f22289f;
    }

    public boolean isAdTrackingEnabled() {
        return this.f22286c;
    }

    public boolean isAdvertisingIdAllowed() {
        SharedPreferences sharedPreferences = this.f22284a.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        if (!sharedPreferences.contains(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID)) {
            return true;
        }
        this.f22292i = Boolean.valueOf(sharedPreferences.getBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, false));
        return !r0.booleanValue();
    }

    public boolean isGooglePlayManifestConfigured() {
        if (this.f22291h == null) {
            try {
                this.f22288e = this.f22284a.getPackageManager().getApplicationInfo(this.f22284a.getPackageName(), 128).metaData.getInt("com.google.android.gms.version");
                this.f22291h = Boolean.TRUE;
            } catch (Exception unused) {
                this.f22291h = Boolean.FALSE;
            }
        }
        return this.f22291h.booleanValue();
    }

    public boolean isGooglePlayServicesAvailable() {
        if (this.f22290g == null) {
            try {
                this.f22284a.getClassLoader().loadClass("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                this.f22290g = Boolean.TRUE;
            } catch (Error unused) {
                this.f22290g = Boolean.FALSE;
            } catch (Exception unused2) {
                this.f22290g = Boolean.FALSE;
            }
        }
        return this.f22290g.booleanValue();
    }

    public void loadAdvertisingId(boolean z10) {
        TapjoyLog.i("TapjoyGpsHelper", "Looking for Google Play Services...");
        if (!isGooglePlayServicesAvailable() || !isGooglePlayManifestConfigured()) {
            TapjoyLog.i("TapjoyGpsHelper", "Google Play Services not found");
            return;
        }
        TapjoyLog.i("TapjoyGpsHelper", "Packaged Google Play Services found, fetching advertisingID...");
        TapjoyLog.i("TapjoyGpsHelper", "Packaged Google Play Services version: " + this.f22288e);
        TapjoyAdIdClient tapjoyAdIdClient = new TapjoyAdIdClient(this.f22284a);
        if (isAdvertisingIdAllowed()) {
            this.f22289f = tapjoyAdIdClient.setupAdIdInfo();
        } else {
            this.f22289f = false;
        }
        try {
            this.f22287d = this.f22284a.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            TapjoyLog.i("TapjoyGpsHelper", "Device's Google Play Services version: " + this.f22287d);
        } catch (Exception unused) {
            TapjoyLog.i("TapjoyGpsHelper", "Error getting device's Google Play Services version");
        }
        if (this.f22289f) {
            this.f22286c = tapjoyAdIdClient.isAdTrackingEnabled();
            this.f22285b = tapjoyAdIdClient.getAdvertisingId();
            StringBuilder sbA = w1.a("Found advertising ID: ");
            sbA.append(this.f22285b);
            TapjoyLog.i("TapjoyGpsHelper", sbA.toString());
            TapjoyLog.i("TapjoyGpsHelper", "Is ad tracking enabled: " + Boolean.toString(this.f22286c));
            return;
        }
        TapjoyLog.i("TapjoyGpsHelper", "Error getting advertisingID from Google Play Services");
        if (z10) {
            this.f22286c = false;
            if (isAdvertisingIdAllowed()) {
                this.f22285b = "00000000-0000-0000-0000-000000000000";
                this.f22289f = true;
            } else {
                resetAdvertisingID();
                this.f22289f = false;
            }
        }
    }

    public void resetAdvertisingID() {
        this.f22285b = "";
    }
}
