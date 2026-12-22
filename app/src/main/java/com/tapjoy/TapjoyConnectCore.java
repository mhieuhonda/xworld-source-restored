package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.a1;
import com.tapjoy.internal.b5;
import com.tapjoy.internal.c5;
import com.tapjoy.internal.e6;
import com.tapjoy.internal.h6;
import com.tapjoy.internal.i5;
import com.tapjoy.internal.i6;
import com.tapjoy.internal.p;
import com.tapjoy.internal.p5;
import com.tapjoy.internal.s4;
import com.tapjoy.internal.s5;
import com.tapjoy.internal.u4;
import com.tapjoy.internal.v4;
import com.tapjoy.internal.w1;
import com.tapjoy.internal.x1;
import com.tapjoy.internal.y5;
import com.tapjoy.internal.z0;
import com.tapjoy.internal.z5;
import com.tapjoy.internal.z6;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.CRC32;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes6.dex */
public class TapjoyConnectCore {
    public static Integer A0 = null;
    public static Long B0 = null;
    public static final String BEACON = "sdk_beacons";
    public static final String BEACON_ENABLED = "enabled";
    public static Long C0 = null;
    public static Long D0 = null;
    public static String E0 = null;
    public static Integer F0 = null;
    public static Double G0 = null;
    public static Double H0 = null;
    public static Long I0 = null;
    public static Integer J0 = null;
    public static Integer K0 = null;
    public static Integer L0 = null;
    public static String M0 = null;
    public static String N0 = null;
    public static String O0 = null;
    public static boolean W = false;
    public static PackageManager X = null;
    public static TapjoyGpsHelper Y = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Context f22226c = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static boolean f22227c0 = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f22228d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static TapjoyConnectCore f22230e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static TapjoyURLConnection f22232f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static TJConnectListener f22234g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static TJSetUserIDListener f22236h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f22238i = false;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static String f22239i0 = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f22240j = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static String f22241j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static String f22243k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static String f22245l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static Integer f22247m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static String f22249n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static Long f22251o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static String f22253p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static Integer f22255q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static Integer f22257r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static String f22259s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static String f22261t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static String f22263u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static String f22265v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static String f22267w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static Set<String> f22269x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static Integer f22271y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static Integer f22273z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22274a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22275b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Vector<String> f22242k = new Vector<>(Arrays.asList(TapjoyConstants.dependencyClassNames));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f22244l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f22246m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f22248n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f22250o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f22252p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f22254q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f22256r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f22258s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String f22260t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String f22262u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static String f22264v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static String f22266w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f22268x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static float f22270y = 1.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f22272z = 1;
    public static String A = "";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static String f22220B = "";
    public static String C = "";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static String f22221D = "";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static String f22222E = "";
    public static String F = "";
    public static String G = "";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static String f22223H = "";
    public static String I = "";
    public static String J = "";
    public static String K = "";
    public static String L = "";
    public static String M = "native";
    public static String N = "";
    public static String O = "";
    public static boolean P = false;
    public static String Q = "";
    public static String R = "";
    public static String S = "";
    public static String T = "";
    public static Map<String, Object> U = new HashMap();
    public static long V = 0;
    public static int Z = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static int f22224a0 = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static String f22225b0 = "";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static String f22229d0 = "";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static String f22231e0 = "";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static String f22233f0 = "";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static Hashtable<String, Object> f22235g0 = TapjoyConnectFlag.CONNECT_FLAG_DEFAULTS;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static Map<String, Integer> f22237h0 = new ConcurrentHashMap();
    public static String P0 = "";
    public static String Q0 = "";
    public static String R0 = "";
    public static boolean S0 = false;
    public static TJConnectListener T0 = null;
    public static boolean U0 = false;

    public class PPAThread implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map<String, String> f22276a;

        public PPAThread(Map<String, String> map) {
            this.f22276a = map;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str = TapjoyConnectCore.f22232f.getResponseFromURL(TapjoyConnectCore.getHostURL() + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map<String, String>) null, (Map<String, String>) null, this.f22276a).response;
            if (str != null) {
                TapjoyConnectCore.this.b(str);
            }
        }
    }

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sbA = w1.a("Setting userID to ");
            sbA.append(TapjoyConnectCore.A);
            TapjoyLog.i("TapjoyConnect", sbA.toString());
            String hostURL = TapjoyConnectCore.getHostURL();
            String str = TapjoyConnectCore.f22232f.getResponseFromURL(hostURL + TapjoyConstants.TJC_USER_ID_URL_PATH, TapjoyConnectCore.getURLParams()).response;
            boolean zC = str != null ? TapjoyConnectCore.c(str) : false;
            if (!zC && !TapjoyConnectCore.f22240j && !hostURL.equalsIgnoreCase(TapjoyConnectCore.getHostURL())) {
                boolean unused = TapjoyConnectCore.f22240j = true;
                TapjoyConnectCore.setUserID(TapjoyConnectCore.A, TapjoyConnectCore.f22236h);
                return;
            }
            if (zC) {
                TapjoyLog.i("TapjoyConnect", "Set userID is successful");
                TJSetUserIDListener tJSetUserIDListener = TapjoyConnectCore.f22236h;
                if (tJSetUserIDListener != null) {
                    tJSetUserIDListener.onSetUserIDSuccess();
                    return;
                }
                return;
            }
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Failed to set userID"));
            TJSetUserIDListener tJSetUserIDListener2 = TapjoyConnectCore.f22236h;
            if (tJSetUserIDListener2 != null) {
                tJSetUserIDListener2.onSetUserIDFailure("Failed to set userID");
            }
            TapjoyConnectCore.f22238i = true;
        }
    }

    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TapjoyConnectCore.f22230e.a();
        }
    }

    public static String d() {
        String str = f22260t + f22262u + f22264v + f22225b0 + f22248n;
        try {
            return TapjoyUtil.SHA1(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String e() {
        TapjoyLog.i("TapjoyConnect", "generating sessionID...");
        String strSHA256 = null;
        try {
            strSHA256 = TapjoyUtil.SHA256((System.currentTimeMillis() / 1000) + f22260t);
            V = System.currentTimeMillis();
            return strSHA256;
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("unable to generate session id: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", sbA.toString());
            return strSHA256;
        }
    }

    public static Map<String, String> f() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_PLUGIN, M, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_SDK_TYPE, N, true);
        TapjoyUtil.safePut(map3, "app_id", f22260t, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_LIBRARY_VERSION, f22264v, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_LIBRARY_REVISION, TapjoyRevision.GIT_REVISION, true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_BRIDGE_VERSION, f22266w, true);
        x1.f23373a.a();
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_OMSDK_VERSION, "1.3.16-tapjoy", true);
        TapjoyUtil.safePut(map3, TapjoyConstants.TJC_APP_VERSION_NAME, f22262u, true);
        map2.putAll(map3);
        HashMap map4 = new HashMap();
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_NAME, f22252p, true);
        TapjoyUtil.safePut(map4, "platform", C, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, f22258s, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_MANUFACTURER, f22254q, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_TYPE_NAME, f22256r, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_SCREEN_LAYOUT_SIZE, "" + f22272z, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_STORE_NAME, J, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_STORE_VIEW, String.valueOf(P), true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_CARRIER_NAME, f22221D, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_CARRIER_COUNTRY_CODE, f22222E, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_MOBILE_NETWORK_CODE, G, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_MOBILE_COUNTRY_CODE, F, true);
        TapjoyUtil.safePut(map4, "country_code", Locale.getDefault().getCountry(), true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_LANGUAGE, Locale.getDefault().getLanguage(), true);
        String connectionType = getConnectionType();
        f22223H = connectionType;
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_CONNECTION_TYPE, connectionType, true);
        String connectionSubType = getConnectionSubType();
        I = connectionSubType;
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_CONNECTION_SUBTYPE, connectionSubType, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_SCREEN_DENSITY, "" + f22268x, true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_VOLUME, TapjoyUtil.getVolume(f22226c));
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_THEME, TapjoyUtil.getTheme(f22226c), true);
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_DEVICE_SCREEN_BRIGHTNESS, TapjoyUtil.getScreenBrightness(f22226c));
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_AVAILABLE_DISK_SPACE, TapjoyUtil.getAvailableDiskSpace());
        TapjoyUtil.safePut(map4, TapjoyConstants.TJC_TOTAL_DISK_SPACE, TapjoyUtil.getTotalDiskSpace());
        map2.putAll(map4);
        HashMap map5 = new HashMap();
        if (h()) {
            if (Y.isAdvertisingIdAllowed()) {
                TapjoyUtil.safePut(map5, TapjoyConstants.TJC_ADVERTISING_ID, f22225b0, true);
            }
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_AD_TRACKING_ENABLED, String.valueOf(f22227c0), true);
        }
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_ADVERTISING_ID_OPTOUT, String.valueOf(!Y.isAdvertisingIdAllowed()), true);
        if (!TextUtils.isEmpty(f22233f0)) {
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_APP_SET_ID, f22233f0, true);
        }
        if ((j() && !h()) || !i()) {
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_ANDROID_ID, f22244l, true);
        }
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_INSTALL_ID, f22248n, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_TEST_ID, f22250o, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_USER_ID, A, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_ADVERTISING_ID_CHECK_DISABLED, f22229d0, true);
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_LEGACY_ID_FALLBACK_ALLOWED, f22231e0, true);
        int i10 = Z;
        if (i10 != 0) {
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_PACKAGED_GOOGLE_PLAY_SERVICES_VERSION, Integer.toString(i10), true);
        }
        int i11 = f22224a0;
        if (i11 != 0) {
            TapjoyUtil.safePut(map5, TapjoyConstants.TJC_DEVICE_GOOGLE_PLAY_SERVICES_VERSION, Integer.toString(i11), true);
        }
        String str = f22246m;
        if (str == null || str.length() == 0 || System.currentTimeMillis() - V > TapjoyConstants.SESSION_ID_INACTIVITY_TIME) {
            f22246m = e();
        } else {
            V = System.currentTimeMillis();
        }
        TapjoyUtil.safePut(map5, TapjoyConstants.TJC_SESSION_ID, f22246m, true);
        map2.putAll(map5);
        HashMap map6 = new HashMap();
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_APP_GROUP_ID, Q, true);
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_STORE, R, true);
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_ANALYTICS_API_KEY, S, true);
        TapjoyUtil.safePut(map6, TapjoyConstants.TJC_MANAGED_DEVICE_ID, T, true);
        map2.putAll(map6);
        map2.putAll(e6.f22605h.a());
        if (TapjoyCache.getInstance() != null && TapjoyCache.getInstance().getCachedOfferIDs() != null && TapjoyCache.getInstance().getCachedOfferIDs().length() > 0) {
            TapjoyUtil.safePut(map2, TapjoyConstants.TJC_CACHED_OFFERS, TapjoyCache.getInstance().getCachedOfferIDs(), true);
        }
        map.putAll(map2);
        HashMap map7 = new HashMap();
        k();
        HashMap map8 = new HashMap();
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_ANALYTICS_ID, f22239i0, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_PACKAGE_ID, f22241j0, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_PACKAGE_SIGN, f22243k0, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_DISPLAY_DENSITY, J0);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_DISPLAY_WIDTH, K0);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_DISPLAY_HEIGHT, L0);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_COUNTRY_SIM, M0, true);
        TapjoyUtil.safePut(map8, TapjoyConstants.TJC_DEVICE_TIMEZONE, N0, true);
        map7.putAll(map8);
        HashMap map9 = new HashMap();
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_PACKAGE_VERSION, f22245l0, true);
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_PACKAGE_REVISION, f22247m0);
        TapjoyUtil.safePut(map9, TapjoyConstants.TJC_INSTALLER, f22249n0, true);
        if (TextUtils.isEmpty(J)) {
            TapjoyUtil.safePut(map9, TapjoyConstants.TJC_STORE_NAME, O0, true);
        }
        map7.putAll(map9);
        HashMap map10 = new HashMap();
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_INSTALLED, f22251o0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_REFERRER, f22253p0, true);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_LEVEL, f22255q0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_FRIEND_COUNT, f22257r0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_VARIABLE_1, f22259s0, true);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_VARIABLE_2, f22261t0, true);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_VARIABLE_3, f22263u0, true);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_VARIABLE_4, f22265v0, true);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_VARIABLE_5, f22267w0, true);
        int i12 = 0;
        for (String str2 : f22269x0) {
            StringBuilder sbA = w1.a("user_tags[");
            sbA.append(i12);
            sbA.append("]");
            TapjoyUtil.safePut(map10, sbA.toString(), str2, true);
            i12++;
        }
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_WEEKLY_FREQUENCY, f22271y0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_USER_MONTHLY_FREQUENCY, f22273z0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_SESSION_TOTAL_COUNT, A0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_SESSION_TOTAL_LENGTH, B0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_SESSION_LAST_AT, C0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_SESSION_LAST_LENGTH, D0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_PURCHASE_CURRENCY, E0, true);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_PURCHASE_TOTAL_COUNT, F0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_PURCHASE_TOTAL_PRICE, G0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_PURCHASE_LAST_PRICE, H0);
        TapjoyUtil.safePut(map10, TapjoyConstants.TJC_PURCHASE_LAST_AT, I0);
        map7.putAll(map10);
        map.putAll(map7);
        return map;
    }

    public static String g() {
        String str;
        if (h()) {
            return f22225b0;
        }
        if ((j() || !i()) && (str = f22244l) != null && str.length() > 0) {
            return f22244l;
        }
        TapjoyLog.e("TapjoyConnect", "Error -- no valid device identifier");
        return null;
    }

    public static String getAndroidID() {
        return f22244l;
    }

    public static String getAppID() {
        return f22260t;
    }

    public static String getAwardCurrencyVerifier(long j10, int i10, String str) {
        try {
            return TapjoyUtil.SHA256(f22260t + ":" + g() + ":" + j10 + ":" + K + ":" + i10 + ":" + str);
        } catch (Exception e10) {
            TapjoyErrorMessage.ErrorType errorType = TapjoyErrorMessage.ErrorType.SDK_ERROR;
            StringBuilder sbA = w1.a("Error in computing awardCurrencyVerifier -- ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(errorType, sbA.toString()));
            return "";
        }
    }

    public static String getCarrierName() {
        return f22221D;
    }

    public static String getConnectFlagValue(String str) {
        Hashtable<String, Object> hashtable = f22235g0;
        return (hashtable == null || hashtable.get(str) == null) ? "" : f22235g0.get(str).toString();
    }

    public static String getConnectURL() {
        return TapjoyConfig.TJC_CONNECT_SERVICE_URL;
    }

    public static String getConnectionSubType() {
        String subtypeName = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f22226c.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "";
            }
            subtypeName = connectivityManager.getActiveNetworkInfo().getSubtypeName();
            TapjoyLog.d("TapjoyConnect", "connection_sub_type: " + subtypeName);
            return subtypeName;
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("getConnectionSubType error: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", sbA.toString());
            return subtypeName;
        }
    }

    public static String getConnectionType() {
        String str = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f22226c.getSystemService("connectivity");
            if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
                return "";
            }
            int type = connectivityManager.getActiveNetworkInfo().getType();
            str = (type == 1 || type == 6) ? TapjoyConstants.TJC_CONNECTION_TYPE_WIFI : "mobile";
            TapjoyLog.d("TapjoyConnect", "connectivity: " + connectivityManager.getActiveNetworkInfo().getType());
            TapjoyLog.d("TapjoyConnect", "connection_type: " + str);
            return str;
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("getConnectionType error: ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", sbA.toString());
            return str;
        }
    }

    public static Context getContext() {
        return f22226c;
    }

    public static String getCustomParameter() {
        return f22220B;
    }

    public static float getDeviceScreenDensityScale() {
        return f22270y;
    }

    public static Map<String, String> getGenericURLParams() {
        Map<String, String> mapF = f();
        TapjoyUtil.safePut(mapF, "app_id", f22260t, true);
        return mapF;
    }

    public static String getHostURL() {
        return getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL);
    }

    public static TapjoyConnectCore getInstance() {
        return f22230e;
    }

    public static String getLimitedAppID() {
        return P0;
    }

    public static Map<String, String> getLimitedGenericURLParams() {
        Map<String, String> mapF = f();
        TapjoyUtil.safePut(mapF, "app_id", P0, true);
        TapjoyUtil.safePut(mapF, TapjoyConstants.TJC_APP_GROUP_ID, R0, true);
        TapjoyUtil.safePut(mapF, TapjoyConstants.TJC_LIMITED, "true", true);
        return mapF;
    }

    public static Map<String, String> getLimitedTimeStampAndVerifierParams() {
        String strSHA256;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            strSHA256 = TapjoyUtil.SHA256(P0 + ":" + g() + ":" + jCurrentTimeMillis + ":" + Q0);
        } catch (Exception e10) {
            TapjoyErrorMessage.ErrorType errorType = TapjoyErrorMessage.ErrorType.SDK_ERROR;
            StringBuilder sbA = w1.a("Error in computing verifier value -- ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(errorType, sbA.toString()));
            strSHA256 = "";
        }
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_TIMESTAMP, String.valueOf(jCurrentTimeMillis), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_VERIFIER, strSHA256, true);
        return map;
    }

    public static Map<String, String> getLimitedURLParams() {
        Map<String, String> limitedGenericURLParams = getLimitedGenericURLParams();
        limitedGenericURLParams.putAll(getLimitedTimeStampAndVerifierParams());
        return limitedGenericURLParams;
    }

    public static String getPlacementURL() {
        return getConnectFlagValue(TapjoyConnectFlag.PLACEMENT_URL);
    }

    public static String getRedirectDomain() {
        return O;
    }

    public static String getSecretKey() {
        return K;
    }

    public static String getSupportURL(String str) {
        if (str == null) {
            str = f22260t;
        }
        return getHostURL() + "support_requests/new?" + TapjoyConstants.TJC_CURRENCY_ID + "=" + str + "&app_id=" + f22260t + "&" + TapjoyConstants.TJC_DEVICE_ID_NAME + "=" + T + "&" + TapjoyConstants.TJC_DEVICE_LANGUAGE + "=" + Locale.getDefault().getLanguage();
    }

    public static Map<String, String> getTimeStampAndVerifierParams() {
        String strSHA256;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            strSHA256 = TapjoyUtil.SHA256(f22260t + ":" + g() + ":" + jCurrentTimeMillis + ":" + K);
        } catch (Exception e10) {
            TapjoyErrorMessage.ErrorType errorType = TapjoyErrorMessage.ErrorType.SDK_ERROR;
            StringBuilder sbA = w1.a("Error in computing verifier value -- ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(errorType, sbA.toString()));
            strSHA256 = "";
        }
        HashMap map = new HashMap();
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_TIMESTAMP, String.valueOf(jCurrentTimeMillis), true);
        TapjoyUtil.safePut(map, TapjoyConstants.TJC_VERIFIER, strSHA256, true);
        return map;
    }

    public static Map<String, String> getURLParams() {
        Map<String, String> genericURLParams = getGenericURLParams();
        genericURLParams.putAll(getTimeStampAndVerifierParams());
        return genericURLParams;
    }

    public static String getUserID() {
        return A;
    }

    public static String getUserToken() {
        Map<String, Object> map = U;
        if (map == null || map.isEmpty()) {
            if (TextUtils.isEmpty(A)) {
                return T;
            }
            return T + ":" + A;
        }
        Map<String, Object> map2 = U;
        HashMap map3 = new HashMap();
        for (String str : map2.keySet()) {
            TapjoyUtil.safePut(map3, str, String.valueOf(map2.get(str)), true);
        }
        if (!TextUtils.isEmpty(A)) {
            TapjoyUtil.safePut(map3, TapjoyConstants.TJC_TOKEN_PARAM_USER_ID, A, true);
        }
        return Base64.encodeToString(TapjoyUtil.convertURLParams((Map<String, String>) map3, false).getBytes(), 2);
    }

    public static boolean h() {
        String str = f22225b0;
        return str != null && str.length() > 0;
    }

    public static boolean i() {
        return (Y.isGooglePlayServicesAvailable() && Y.isGooglePlayManifestConfigured()) || getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) == null || !getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).equals("true");
    }

    public static boolean isConnected() {
        return W;
    }

    public static boolean isFullScreenViewOpen() {
        Iterator<Integer> it = f22237h0.values().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean isLimitedConnected() {
        return S0;
    }

    public static boolean isUnitTestMode() {
        return getConnectFlagValue("unit_test_mode") == "true";
    }

    public static boolean isViewOpen() {
        StringBuilder sbA = w1.a("isViewOpen: ");
        sbA.append(f22237h0.size());
        TapjoyLog.d("TapjoyConnect", sbA.toString());
        return !f22237h0.isEmpty();
    }

    public static boolean j() {
        return getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK).equals("true");
    }

    public static void k() {
        z6 z6VarD = z6.d(f22226c);
        z6VarD.f23474f.e();
        c5 c5VarA = z6VarD.f23474f.a();
        b5 b5Var = c5VarA.f22462c;
        f22239i0 = b5Var.f22405d;
        f22241j0 = b5Var.f22415n;
        f22243k0 = b5Var.f22416o;
        J0 = b5Var.f22410i;
        K0 = b5Var.f22411j;
        L0 = b5Var.f22412k;
        M0 = b5Var.f22418q;
        N0 = b5Var.f22414m;
        v4 v4Var = c5VarA.f22463d;
        f22245l0 = v4Var.f23254c;
        f22247m0 = v4Var.f23255d;
        f22249n0 = v4Var.f23256e;
        O0 = v4Var.f23257f;
        i5 i5Var = c5VarA.f22464e;
        f22251o0 = i5Var.f22748c;
        f22253p0 = i5Var.f22749d;
        f22255q0 = i5Var.f22765t;
        f22257r0 = i5Var.f22766u;
        f22259s0 = i5Var.f22767v;
        f22261t0 = i5Var.f22768w;
        f22263u0 = i5Var.f22769x;
        f22265v0 = i5Var.f22770y;
        f22267w0 = i5Var.f22771z;
        f22269x0 = new HashSet(i5Var.A);
        f22271y0 = i5Var.f22750e;
        f22273z0 = i5Var.f22751f;
        A0 = i5Var.f22753h;
        B0 = i5Var.f22754i;
        C0 = i5Var.f22755j;
        D0 = i5Var.f22756k;
        E0 = i5Var.f22757l;
        F0 = i5Var.f22758m;
        G0 = i5Var.f22759n;
        H0 = i5Var.f22761p;
        I0 = i5Var.f22760o;
    }

    public static void optOutAdvertisingID(Context context, boolean z10) {
        if (context != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0).edit();
            editorEdit.putBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, z10);
            editorEdit.apply();
            if (Tapjoy.isConnected() || Tapjoy.isLimitedConnected()) {
                if (!z10) {
                    if (com.tapjoy.internal.a.b(f22225b0) || f22225b0.equals("00000000-0000-0000-0000-000000000000")) {
                        U0 = false;
                        new Thread(new b()).start();
                        return;
                    }
                    return;
                }
                f22225b0 = "";
                TapjoyGpsHelper tapjoyGpsHelper = Y;
                if (tapjoyGpsHelper != null) {
                    tapjoyGpsHelper.resetAdvertisingID();
                    z6.f23466r.a(f22225b0, true);
                }
            }
        }
    }

    public static void requestLimitedTapjoyConnect(Context context, String str, TJConnectListener tJConnectListener) throws TapjoyIntegrationException {
        p5.a aVar;
        try {
            int length = str.length();
            if (!str.matches("[A-Za-z0-9\\-_]*") || length < 60 || (length & 3) != 0) {
                throw new IllegalArgumentException("The given API key was malformed.");
            }
            try {
                byte[] bArrDecode = Base64.decode(str, 8);
                int length2 = bArrDecode.length;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
                byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                int length3 = bArrDecode.length - 4;
                int i10 = byteBufferWrap.getInt(length3);
                CRC32 crc32 = new CRC32();
                crc32.update(bArrDecode, 0, length3);
                if (i10 != ((int) crc32.getValue())) {
                    throw new IllegalArgumentException("The given API key was invalid.");
                }
                String string = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
                byte b10 = byteBufferWrap.get(16);
                byte b11 = byteBufferWrap.get(17);
                p5.a[] aVarArrValues = p5.a.values();
                int length4 = aVarArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length4) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i11];
                    if (aVar.f23069a == b11) {
                        break;
                    } else {
                        i11++;
                    }
                }
                String strSubstring = str.substring(24, 44);
                if (b10 != 1) {
                    if (b10 != 2 || aVar != p5.a.SDK_ANDROID) {
                        throw new IllegalArgumentException("The given API key was not supported.");
                    }
                    if (length2 < 57) {
                        throw new IllegalArgumentException("The given API key was invalid.");
                    }
                    byte[] bArr = new byte[12];
                    System.arraycopy(bArrDecode, 33, bArr, 0, 12);
                    TapjoyUtil.convertToHex(bArr);
                }
                if (aVar != p5.a.SDK_ANDROID) {
                    throw new IllegalArgumentException("The given API key was not for Android.");
                }
                P0 = string;
                Q0 = strSubstring;
                if (f22230e == null) {
                    f22230e = new TapjoyConnectCore();
                }
                T0 = tJConnectListener;
                f22230e.b(context);
                TapjoyLog.d("TapjoyConnect", "requestTapjoyConnect function complete");
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("The given API key was malformed.", e10);
            }
        } catch (IllegalArgumentException e11) {
            TapjoyLog.d("TapjoyConnect", e11.getMessage());
            throw new TapjoyIntegrationException(e11.getMessage());
        }
    }

    public static void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) throws TapjoyIntegrationException {
        String strConvertToHex;
        p5.a aVar;
        try {
            int length = str.length();
            if (!str.matches("[A-Za-z0-9\\-_]*") || length < 60 || (length & 3) != 0) {
                throw new IllegalArgumentException("The given API key was malformed.");
            }
            try {
                byte[] bArrDecode = Base64.decode(str, 8);
                int length2 = bArrDecode.length;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
                byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                int length3 = bArrDecode.length - 4;
                int i10 = byteBufferWrap.getInt(length3);
                CRC32 crc32 = new CRC32();
                crc32.update(bArrDecode, 0, length3);
                if (i10 != ((int) crc32.getValue())) {
                    throw new IllegalArgumentException("The given API key was invalid.");
                }
                String string = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
                byte b10 = byteBufferWrap.get(16);
                byte b11 = byteBufferWrap.get(17);
                p5.a[] aVarArrValues = p5.a.values();
                int length4 = aVarArrValues.length;
                int i11 = 0;
                while (true) {
                    strConvertToHex = null;
                    if (i11 >= length4) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i11];
                    if (aVar.f23069a == b11) {
                        break;
                    } else {
                        i11++;
                    }
                }
                String strSubstring = str.substring(24, 44);
                if (b10 != 1) {
                    if (b10 != 2 || aVar != p5.a.SDK_ANDROID) {
                        throw new IllegalArgumentException("The given API key was not supported.");
                    }
                    if (length2 < 57) {
                        throw new IllegalArgumentException("The given API key was invalid.");
                    }
                    byte[] bArr = new byte[12];
                    System.arraycopy(bArrDecode, 33, bArr, 0, 12);
                    strConvertToHex = TapjoyUtil.convertToHex(bArr);
                }
                if (aVar != p5.a.SDK_ANDROID) {
                    throw new IllegalArgumentException("The given API key was not for Android.");
                }
                f22228d = str;
                f22260t = string;
                K = strSubstring;
                L = strConvertToHex;
                if (hashtable != null) {
                    f22235g0.putAll(hashtable);
                    z5.b().a(hashtable);
                }
                z6.d(context).f23478j = str;
                f22234g = tJConnectListener;
                if (f22230e == null) {
                    f22230e = new TapjoyConnectCore();
                }
                f22230e.a(context);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("The given API key was malformed.", e10);
            }
        } catch (IllegalArgumentException e11) {
            throw new TapjoyIntegrationException(e11.getMessage());
        }
    }

    public static void setCustomParameter(String str) {
        f22220B = str;
    }

    public static void setPlugin(String str) {
        M = str;
    }

    public static void setSDKType(String str) {
        N = str;
    }

    public static void setUserID(String str, TJSetUserIDListener tJSetUserIDListener) {
        A = str;
        f22236h = tJSetUserIDListener;
        StringBuilder sbA = w1.a("URL parameters: ");
        sbA.append(getURLParams());
        TapjoyLog.d("TapjoyConnect", sbA.toString());
        new Thread(new a()).start();
    }

    public static void setViewShowing(boolean z10) {
        if (z10) {
            f22237h0.put("", 1);
        } else {
            f22237h0.clear();
        }
    }

    public static void viewDidClose(String str) {
        TapjoyLog.d("TapjoyConnect", "viewDidClose: " + str);
        f22237h0.remove(str);
        s5.f23175e.notifyObservers();
    }

    public static void viewWillOpen(String str, int i10) {
        TapjoyLog.d("TapjoyConnect", "viewWillOpen: " + str);
        f22237h0.put(str, Integer.valueOf(i10));
    }

    public void actionComplete(String str) {
        TapjoyLog.i("TapjoyConnect", "actionComplete: " + str);
        Map<String, String> mapF = f();
        TapjoyUtil.safePut(mapF, "app_id", str, true);
        mapF.putAll(getTimeStampAndVerifierParams());
        TapjoyLog.d("TapjoyConnect", "PPA URL parameters: " + mapF);
        new Thread(new PPAThread(mapF)).start();
    }

    public void appPause() {
        this.f22274a = true;
    }

    public void appResume() {
        if (this.f22274a) {
            e();
            this.f22274a = false;
        }
    }

    public final void b(Context context) {
        try {
            c(context);
            new Thread(new u4(this)).start();
        } catch (TapjoyIntegrationException e10) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e10.getMessage()));
            c();
            s5.f23172b.notifyObservers(Boolean.FALSE);
        } catch (TapjoyException e11) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e11.getMessage()));
            c();
            s5.f23172b.notifyObservers(Boolean.FALSE);
        }
    }

    public final void c() {
        TJConnectListener tJConnectListener = T0;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure();
        }
    }

    public void completeConnectCall() {
        boolean z10;
        String connectResult;
        TapjoyLog.d("TapjoyConnect", "starting connect call...");
        String hostURL = getHostURL() != TapjoyConfig.TJC_SERVICE_URL ? getHostURL() : TapjoyConfig.TJC_CONNECT_SERVICE_URL;
        if (isConnected() || (connectResult = TapjoyAppSettings.getInstance().getConnectResult(d(), p.a())) == null || !a(connectResult, true)) {
            z10 = false;
        } else {
            TapjoyLog.i("TapjoyConnect", "Connect using stored connect result");
            W = true;
            TJConnectListener tJConnectListener = f22234g;
            if (tJConnectListener != null) {
                tJConnectListener.onConnectSuccess();
            }
            s5.f23171a.notifyObservers();
            z10 = true;
        }
        TapjoyHttpURLResponse responseFromURL = f22232f.getResponseFromURL(hostURL + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map<String, String>) null, (Map<String, String>) null, getURLParams());
        if (responseFromURL == null || responseFromURL.statusCode != 200) {
            if (!z10) {
                b();
            }
            s5.f23172b.notifyObservers(Boolean.FALSE);
            return;
        }
        if (!a(responseFromURL.response, false)) {
            if (!z10) {
                b();
            }
            s5.f23172b.notifyObservers(Boolean.FALSE);
            return;
        }
        TapjoyLog.i("TapjoyConnect", "Successfully connected to Tapjoy");
        W = true;
        for (Map.Entry<String, String> entry : getGenericURLParams().entrySet()) {
            TapjoyLog.d("TapjoyConnect", entry.getKey() + ": " + entry.getValue());
        }
        if (!z10) {
            TJConnectListener tJConnectListener2 = f22234g;
            if (tJConnectListener2 != null) {
                tJConnectListener2.onConnectSuccess();
            }
            s5.f23171a.notifyObservers();
        }
        s5.f23172b.notifyObservers(Boolean.TRUE);
    }

    public void completeLimitedConnectCall() throws Throwable {
        z0 z0VarB;
        String str;
        String str2;
        String str3;
        String str4;
        Object obj;
        int length;
        Closeable closeable;
        Object obj2;
        String hostURL = getHostURL() != TapjoyConfig.TJC_SERVICE_URL ? getHostURL() : TapjoyConfig.TJC_CONNECT_SERVICE_URL;
        Map<String, String> limitedURLParams = getLimitedURLParams();
        z0 z0Var = null;
        TapjoyHttpURLResponse responseFromURL = f22232f.getResponseFromURL(hostURL + TapjoyConstants.TJC_CONNECT_URL_PATH, (Map<String, String>) null, (Map<String, String>) null, limitedURLParams);
        if (responseFromURL == null || responseFromURL.statusCode != 200) {
            c();
            s5.f23172b.notifyObservers(Boolean.FALSE);
            return;
        }
        try {
            try {
                z0VarB = z0.b(responseFromURL.response);
                try {
                    Map<String, Object> mapD = z0VarB.d();
                    String str5 = (String) mapD.get("override_service_url");
                    str = "";
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        try {
                            getInstance().a(TapjoyConnectFlag.SERVICE_URL, str5);
                        } catch (IOException e10) {
                            e = e10;
                            z0Var = z0VarB;
                        } catch (RuntimeException e11) {
                            e = e11;
                            z0Var = z0VarB;
                            TapjoyLog.v("TapjoyConnect", e.getMessage());
                            i6.a(z0Var);
                            c();
                            s5.f23172b.notifyObservers(Boolean.FALSE);
                        } catch (Throwable th2) {
                            th = th2;
                            z0Var = z0VarB;
                            i6.a(z0Var);
                            throw th;
                        }
                    }
                    str2 = (String) mapD.get(TapjoyConstants.TJC_APP_GROUP_ID);
                    if (str2 == null) {
                        str2 = "";
                    }
                    str3 = (String) mapD.get(TapjoyConstants.TJC_STORE);
                    if (str3 == null) {
                        str3 = "";
                    }
                    str4 = (String) mapD.get(TapjoyConstants.TJC_ANALYTICS_API_KEY);
                    if (str4 == null) {
                        str4 = "";
                    }
                    obj = mapD.get("user_token_config");
                    String str6 = (String) mapD.get(TapjoyConstants.TJC_MANAGED_DEVICE_ID);
                    if (str6 != null) {
                        str = str6;
                    }
                    length = str4.length();
                } catch (IOException e12) {
                    e = e12;
                } catch (RuntimeException e13) {
                    e = e13;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                if (!str4.matches("[A-Za-z0-9\\-_]*") || length < 60 || (length & 3) != 0) {
                    throw new IllegalArgumentException("The given API key was malformed.");
                }
                try {
                    byte[] bArrDecode = Base64.decode(str4, 8);
                    int length2 = bArrDecode.length;
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
                    byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                    int length3 = bArrDecode.length - 4;
                    int i10 = byteBufferWrap.getInt(length3);
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArrDecode, 0, length3);
                    Closeable closeable2 = null;
                    String str7 = str;
                    if (i10 != ((int) crc32.getValue())) {
                        throw new IllegalArgumentException("The given API key was invalid.");
                    }
                    String str8 = str2;
                    String string = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
                    byte b10 = byteBufferWrap.get(16);
                    byte b11 = byteBufferWrap.get(17);
                    p5.a[] aVarArrValues = p5.a.values();
                    int length4 = aVarArrValues.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length4) {
                            closeable = closeable2;
                            obj2 = closeable;
                            break;
                        }
                        p5.a aVar = aVarArrValues[i11];
                        closeable = closeable2;
                        if (aVar.f23069a == b11) {
                            obj2 = aVar;
                            break;
                        } else {
                            i11++;
                            closeable2 = closeable;
                        }
                    }
                    str4.substring(24, 44);
                    if (b10 != 1) {
                        if (b10 != 2 || obj2 != p5.a.SDK_ANDROID) {
                            throw new IllegalArgumentException("The given API key was not supported.");
                        }
                        if (length2 < 57) {
                            throw new IllegalArgumentException("The given API key was invalid.");
                        }
                        byte[] bArr = new byte[12];
                        System.arraycopy(bArrDecode, 33, bArr, 0, 12);
                        TapjoyUtil.convertToHex(bArr);
                    }
                    if (obj2 != p5.a.RPC_ANALYTICS) {
                        throw new IOException("Invalid analytics_api_key");
                    }
                    p5.a(string);
                    R0 = str8;
                    R = str3;
                    T = str7;
                    if (obj instanceof Map) {
                        U = (Map) obj;
                    }
                    ((a1) z0VarB).close();
                    i6.a(closeable);
                    TapjoyLog.i("TapjoyConnect", "Successfully connected to Tapjoy");
                    S0 = true;
                    for (Map.Entry<String, String> entry : getLimitedGenericURLParams().entrySet()) {
                        TapjoyLog.d("TapjoyConnect", entry.getKey() + ": " + entry.getValue());
                    }
                    TJConnectListener tJConnectListener = T0;
                    if (tJConnectListener != null) {
                        tJConnectListener.onConnectSuccess();
                    }
                    s5.f23171a.notifyObservers();
                    s5.f23172b.notifyObservers(Boolean.TRUE);
                    return;
                } catch (IllegalArgumentException e14) {
                    throw new IllegalArgumentException("The given API key was malformed.", e14);
                }
            } catch (IOException e15) {
                e = e15;
            } catch (RuntimeException e16) {
                e = e16;
                z0Var = z0VarB;
                TapjoyLog.v("TapjoyConnect", e.getMessage());
                i6.a(z0Var);
                c();
                s5.f23172b.notifyObservers(Boolean.FALSE);
            } catch (Throwable th5) {
                th = th5;
                z0Var = z0VarB;
                i6.a(z0Var);
                throw th;
            }
            z0Var = z0VarB;
        } catch (IOException e17) {
            e = e17;
        } catch (RuntimeException e18) {
            e = e18;
        } catch (Throwable th6) {
            th = th6;
        }
        TapjoyLog.v("TapjoyConnect", e.getMessage());
        i6.a(z0Var);
        c();
        s5.f23172b.notifyObservers(Boolean.FALSE);
    }

    public boolean isInitialized() {
        return this.f22275b;
    }

    public void release() {
        f22230e = null;
        f22232f = null;
        TapjoyLog.d("TapjoyConnect", "Releasing core static instance.");
    }

    public final void a(Context context) {
        try {
            c(context);
            new Thread(new s4(this)).start();
            this.f22275b = true;
        } catch (TapjoyIntegrationException e10) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e10.getMessage()));
            b();
            s5.f23172b.notifyObservers(Boolean.FALSE);
        } catch (TapjoyException e11) {
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e11.getMessage()));
            b();
            s5.f23172b.notifyObservers(Boolean.FALSE);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public final boolean c(Context context) throws TapjoyException {
        f22226c = context;
        X = context.getPackageManager();
        e6.f22605h.a(context);
        z5.f23462d.a(context);
        Y = new TapjoyGpsHelper(f22226c);
        if (f22232f == null) {
            f22232f = new TapjoyURLConnection();
        }
        if (f22235g0 == null) {
            f22235g0 = new Hashtable<>();
        }
        try {
            PackageManager packageManager = X;
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(f22226c.getPackageName(), 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    for (String str : TapjoyConnectFlag.FLAG_ARRAY) {
                        String string = applicationInfo.metaData.getString("tapjoy." + str);
                        if (string != null) {
                            TapjoyLog.d("TapjoyConnect", "Found manifest flag: " + str + ", " + string);
                            a(str, string);
                        }
                    }
                    TapjoyLog.d("TapjoyConnect", "Metadata successfully loaded");
                } else {
                    TapjoyLog.d("TapjoyConnect", "No metadata present.");
                }
            }
        } catch (Exception e10) {
            TapjoyErrorMessage.ErrorType errorType = TapjoyErrorMessage.ErrorType.SDK_ERROR;
            StringBuilder sbA = w1.a("Error reading manifest meta-data -- ");
            sbA.append(e10.toString());
            TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(errorType, sbA.toString()));
        }
        int identifier = f22226c.getResources().getIdentifier("raw/tapjoy_config", null, f22226c.getPackageName());
        if (identifier != 0) {
            try {
                Properties properties = new Properties();
                properties.load(f22226c.getResources().openRawResource(identifier));
                Enumeration enumerationKeys = properties.keys();
                while (enumerationKeys.hasMoreElements()) {
                    try {
                        String str2 = (String) enumerationKeys.nextElement();
                        a(str2, (String) properties.get(str2));
                    } catch (ClassCastException unused) {
                        TapjoyLog.e("TapjoyConnect", "Error parsing configuration properties in tapjoy_config.txt");
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (TextUtils.isEmpty(getConnectFlagValue("unit_test_mode"))) {
            try {
                List listAsList = Arrays.asList(X.getPackageInfo(f22226c.getPackageName(), 1).activities);
                if (listAsList != null) {
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        a((ActivityInfo) it.next());
                    }
                }
                if (f22242k.size() != 0) {
                    if (f22242k.size() == 1) {
                        StringBuilder sbA2 = w1.a("Missing ");
                        sbA2.append(f22242k.size());
                        sbA2.append(" dependency class in manifest: ");
                        sbA2.append(f22242k.toString());
                        throw new TapjoyIntegrationException(sbA2.toString());
                    }
                    StringBuilder sbA3 = w1.a("Missing ");
                    sbA3.append(f22242k.size());
                    sbA3.append(" dependency classes in manifest: ");
                    sbA3.append(f22242k.toString());
                    throw new TapjoyIntegrationException(sbA3.toString());
                }
                Vector vector = new Vector();
                for (String str3 : TapjoyConstants.dependencyPermissions) {
                    if (X.checkPermission(str3, f22226c.getPackageName()) != 0) {
                        vector.add(str3);
                    }
                }
                if (vector.size() != 0) {
                    if (vector.size() == 1) {
                        StringBuilder sbA4 = w1.a("Missing 1 permission in manifest: ");
                        sbA4.append(vector.toString());
                        throw new TapjoyIntegrationException(sbA4.toString());
                    }
                    StringBuilder sbA5 = w1.a("Missing ");
                    sbA5.append(vector.size());
                    sbA5.append(" permissions in manifest: ");
                    sbA5.append(vector.toString());
                    throw new TapjoyIntegrationException(sbA5.toString());
                }
                Vector vector2 = new Vector();
                if (vector2.size() != 0) {
                    if (vector2.size() == 1) {
                        StringBuilder sbA6 = w1.a("WARNING -- ");
                        sbA6.append(vector2.toString());
                        sbA6.append(" permission was not found in manifest. The exclusion of this permission could cause problems.");
                        TapjoyLog.w("TapjoyConnect", sbA6.toString());
                    } else {
                        StringBuilder sbA7 = w1.a("WARNING -- ");
                        sbA7.append(vector2.toString());
                        sbA7.append(" permissions were not found in manifest. The exclusion of these permissions could cause problems.");
                        TapjoyLog.w("TapjoyConnect", sbA7.toString());
                    }
                }
                try {
                    TJAdUnitJSBridge.class.getMethod(TJAdUnitConstants.String.CLOSE_REQUESTED, Boolean.class);
                    if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).equals("true")) {
                        TapjoyLog.i("TapjoyConnect", "Skipping integration check for Google Play Services and Advertising ID. Do this only if you do not have access to Google Play Services.");
                    } else {
                        Y.checkGooglePlayIntegration();
                    }
                } catch (NoSuchMethodException unused3) {
                    throw new TapjoyIntegrationException("Try configuring Proguard or other code obfuscators to ignore com.tapjoy classes. Visit http://dev.tapjoy.comfor more information.");
                }
            } catch (Exception unused4) {
                throw new TapjoyIntegrationException("Error while getting package info.");
            }
        }
        String strA = h6.a(f22226c);
        f22244l = strA;
        if (strA != null) {
            f22244l = strA.toLowerCase();
        }
        try {
            f22262u = X.getPackageInfo(f22226c.getPackageName(), 0).versionName;
            f22256r = "android";
            C = "android";
            f22252p = Build.MODEL;
            f22254q = Build.MANUFACTURER;
            f22258s = Build.VERSION.RELEASE;
            f22264v = "13.0.1";
            f22266w = "1.1.1";
            try {
                TapjoyDisplayMetricsUtil tapjoyDisplayMetricsUtil = new TapjoyDisplayMetricsUtil(f22226c);
                f22268x = tapjoyDisplayMetricsUtil.getScreenDensityDPI();
                f22270y = tapjoyDisplayMetricsUtil.getScreenDensityScale();
                f22272z = tapjoyDisplayMetricsUtil.getScreenLayoutSize();
            } catch (Exception e11) {
                StringBuilder sbA8 = w1.a("Error getting screen density/dimensions/layout: ");
                sbA8.append(e11.toString());
                TapjoyLog.e("TapjoyConnect", sbA8.toString());
            }
            TelephonyManager telephonyManager = (TelephonyManager) f22226c.getSystemService("phone");
            if (telephonyManager != null) {
                try {
                    f22221D = telephonyManager.getNetworkOperatorName();
                    f22222E = telephonyManager.getNetworkCountryIso();
                    String networkOperator = telephonyManager.getNetworkOperator();
                    if (networkOperator != null && (networkOperator.length() == 5 || networkOperator.length() == 6)) {
                        F = networkOperator.substring(0, 3);
                        G = networkOperator.substring(3);
                    }
                } catch (SecurityException unused5) {
                    TapjoyLog.i("TapjoyConnect", "Error accessing network operator info");
                }
            }
            SharedPreferences sharedPreferences = f22226c.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            String string2 = sharedPreferences.getString(TapjoyConstants.PREF_INSTALL_ID, "");
            if (string2 == null || string2.length() == 0) {
                try {
                    string2 = TapjoyUtil.SHA256(UUID.randomUUID().toString() + System.currentTimeMillis());
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_INSTALL_ID, string2);
                    editorEdit.apply();
                } catch (Exception e12) {
                    TapjoyLog.e(h6.class.getSimpleName(), "Error generating install id: " + e12);
                }
            }
            f22248n = string2;
            SharedPreferences sharedPreferences2 = f22226c.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
            String string3 = sharedPreferences2.getString(TapjoyConstants.PREF_TEST_ID, "");
            if (string3 == null || string3.length() == 0) {
                try {
                    string3 = UUID.randomUUID().toString();
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putString(TapjoyConstants.PREF_TEST_ID, string3);
                    editorEdit2.apply();
                } catch (Exception e13) {
                    TapjoyLog.e(h6.class.getSimpleName(), "Error generating test id: " + e13);
                }
            }
            f22250o = string3;
            StringBuilder sbA9 = w1.a("Tapjoy device test id: ");
            sbA9.append(f22250o);
            TapjoyLog.i("TapjoyConnect", sbA9.toString());
            if (getConnectFlagValue(TapjoyConnectFlag.STORE_NAME) != null && getConnectFlagValue(TapjoyConnectFlag.STORE_NAME).length() > 0) {
                J = getConnectFlagValue(TapjoyConnectFlag.STORE_NAME);
                if (!new ArrayList(Arrays.asList(TapjoyConnectFlag.STORE_ARRAY)).contains(J)) {
                    StringBuilder sbA10 = w1.a("Warning -- undefined STORE_NAME: ");
                    sbA10.append(J);
                    TapjoyLog.w("TapjoyConnect", sbA10.toString());
                }
            }
            try {
                P = a(J);
            } catch (Exception e14) {
                StringBuilder sbA11 = w1.a("Error trying to detect store intent on devicee: ");
                sbA11.append(e14.toString());
                TapjoyLog.e("TapjoyConnect", sbA11.toString());
            }
            k();
            if (getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK).length() > 0) {
                f22231e0 = getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK);
            }
            if (getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK) != null && getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK).length() > 0) {
                f22229d0 = getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
            }
            if (getConnectFlagValue(TapjoyConnectFlag.USER_ID) != null && getConnectFlagValue(TapjoyConnectFlag.USER_ID).length() > 0) {
                StringBuilder sbA12 = w1.a("Setting userID to: ");
                sbA12.append(getConnectFlagValue(TapjoyConnectFlag.USER_ID));
                TapjoyLog.i("TapjoyConnect", sbA12.toString());
                setUserID(getConnectFlagValue(TapjoyConnectFlag.USER_ID), null);
            }
            O = TapjoyUtil.getRedirectDomain(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
            if (f22235g0 != null) {
                TapjoyLog.i("TapjoyConnect", "Connect Flags:");
                TapjoyLog.i("TapjoyConnect", "--------------------");
                Hashtable<String, Object> hashtable = f22235g0;
                for (Map.Entry entry : DesugarCollections.bridge_synchronizedSet(hashtable.entrySet(), hashtable)) {
                    StringBuilder sbA13 = w1.a("key: ");
                    sbA13.append((String) entry.getKey());
                    sbA13.append(", value: ");
                    sbA13.append(Uri.encode(entry.getValue().toString()));
                    TapjoyLog.i("TapjoyConnect", sbA13.toString());
                }
                StringBuilder sbA14 = w1.a("hostURL: [");
                sbA14.append(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
                sbA14.append("]");
                TapjoyLog.i("TapjoyConnect", sbA14.toString());
                TapjoyLog.i("TapjoyConnect", "redirectDomain: [" + O + "]");
                TapjoyLog.i("TapjoyConnect", "--------------------");
            }
            return true;
        } catch (PackageManager.NameNotFoundException e15) {
            throw new TapjoyException(e15.getMessage());
        }
    }

    public final void b() {
        if (!TextUtils.isEmpty(L)) {
            z6.f23466r.a(f22226c, f22228d, "13.0.1", TapjoyConfig.TJC_ANALYTICS_SERVICE_URL, L, K);
        }
        TJConnectListener tJConnectListener = f22234g;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure();
        }
    }

    public final void a() {
        if (U0) {
            return;
        }
        try {
            Y.loadAdvertisingId(!j());
            if (Y.isGooglePlayServicesAvailable() && Y.isGooglePlayManifestConfigured()) {
                f22224a0 = Y.getDeviceGooglePlayServicesVersion();
                Z = Y.getPackagedGooglePlayServicesVersion();
            }
            if (Y.isAdIdAvailable()) {
                f22227c0 = Y.isAdTrackingEnabled();
                f22225b0 = Y.getAdvertisingId();
                z6.f23466r.a(f22225b0, !f22227c0);
            }
            U0 = true;
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("Error fetching advertising id: ");
            sbA.append(e10.toString());
            TapjoyLog.i("TapjoyConnect", sbA.toString());
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final boolean b(String str) throws Throwable {
        RuntimeException e10;
        z0 z0VarB;
        IOException e11;
        ?? r12 = 0;
        try {
            try {
                z0VarB = z0.b(str);
                try {
                } catch (IOException e12) {
                    e11 = e12;
                    TapjoyLog.v("TapjoyConnect", e11.getMessage());
                    i6.a(z0VarB);
                } catch (RuntimeException e13) {
                    e10 = e13;
                    TapjoyLog.v("TapjoyConnect", e10.getMessage());
                    i6.a(z0VarB);
                }
            } catch (Throwable th2) {
                th = th2;
                r12 = str;
                i6.a(r12);
                throw th;
            }
        } catch (IOException e14) {
            e11 = e14;
            z0VarB = null;
        } catch (RuntimeException e15) {
            e10 = e15;
            z0VarB = null;
        } catch (Throwable th3) {
            th = th3;
            i6.a(r12);
            throw th;
        }
        if (z0VarB.a()) {
            a1 a1Var = (a1) z0VarB;
            a1Var.B();
            TapjoyLog.d("TapjoyConnect", "Successfully sent completed Pay-Per-Action to Tapjoy server.");
            a1Var.close();
            i6.a(null);
            return true;
        }
        ((a1) z0VarB).close();
        i6.a(null);
        TapjoyLog.e("TapjoyConnect", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Completed Pay-Per-Action call failed."));
        return false;
    }

    public final void a(ActivityInfo activityInfo) throws TapjoyIntegrationException {
        if (f22242k.contains(activityInfo.name)) {
            int iIndexOf = f22242k.indexOf(activityInfo.name);
            try {
                Class.forName(f22242k.get(iIndexOf));
                Vector vector = new Vector();
                if ((activityInfo.configChanges & 128) != 128) {
                    vector.add(TJAdUnitConstants.String.ORIENTATION);
                }
                if ((activityInfo.configChanges & 32) != 32) {
                    vector.add("keyboardHidden");
                }
                if (vector.size() != 0) {
                    if (vector.size() == 1) {
                        throw new TapjoyIntegrationException(vector.toString() + " property is not specified in manifest configChanges for " + f22242k.get(iIndexOf));
                    }
                    throw new TapjoyIntegrationException(vector.toString() + " properties are not specified in manifest configChanges for " + f22242k.get(iIndexOf));
                }
                if ((activityInfo.configChanges & 1024) != 1024) {
                    TapjoyLog.w("TapjoyConnect", "WARNING -- screenSize property is not specified in manifest configChanges for " + f22242k.get(iIndexOf));
                }
                if (activityInfo.name.equals("com.tapjoy.TJAdUnitActivity") && (activityInfo.flags & 512) != 512) {
                    throw new TapjoyIntegrationException("'hardwareAccelerated' property not specified in manifest for " + f22242k.get(iIndexOf));
                }
                f22242k.remove(iIndexOf);
            } catch (ClassNotFoundException unused) {
                StringBuilder sbA = w1.a("[ClassNotFoundException] Could not find dependency class ");
                sbA.append(f22242k.get(iIndexOf));
                throw new TapjoyIntegrationException(sbA.toString());
            }
        }
    }

    public static void requestTapjoyConnect(Context context, String str) throws TapjoyIntegrationException {
        requestTapjoyConnect(context, str, null);
    }

    public static boolean a(String str, boolean z10) throws Throwable {
        z0 z0Var;
        String str2;
        p5.a aVar;
        Map map;
        try {
            try {
                z0 z0VarB = z0.b(str);
                try {
                    Map<String, Object> mapD = z0VarB.d();
                    String str3 = (String) mapD.get("override_service_url");
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        getInstance().a(TapjoyConnectFlag.SERVICE_URL, str3);
                    }
                    if (mapD.containsKey(BEACON) && (map = (Map) mapD.get(BEACON)) != null && map.containsKey("enabled") && (map.get("enabled") instanceof Boolean)) {
                        if (Boolean.TRUE.equals((Boolean) map.get("enabled"))) {
                            y5.a(getURLParams(), (Map<String, Object>) map);
                        }
                    }
                    String str5 = (String) mapD.get(TapjoyConstants.TJC_APP_GROUP_ID);
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = (String) mapD.get(TapjoyConstants.TJC_STORE);
                    if (str6 == null) {
                        str6 = "";
                    }
                    String str7 = (String) mapD.get(TapjoyConstants.TJC_ANALYTICS_API_KEY);
                    String str8 = str7 == null ? "" : str7;
                    Object obj = mapD.get("user_token_config");
                    String str9 = (String) mapD.get(TapjoyConstants.TJC_MANAGED_DEVICE_ID);
                    if (str9 != null) {
                        str4 = str9;
                    }
                    Object obj2 = mapD.get("cache_max_age");
                    int length = str8.length();
                    if (str8.matches("[A-Za-z0-9\\-_]*") && length >= 60 && (length & 3) == 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(str8, 8);
                            int length2 = bArrDecode.length;
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
                            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                            int length3 = bArrDecode.length - 4;
                            int i10 = byteBufferWrap.getInt(length3);
                            CRC32 crc32 = new CRC32();
                            String str10 = str6;
                            crc32.update(bArrDecode, 0, length3);
                            if (i10 == ((int) crc32.getValue())) {
                                String str11 = str3;
                                String str12 = str4;
                                String string = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
                                byte b10 = byteBufferWrap.get(16);
                                byte b11 = byteBufferWrap.get(17);
                                p5.a[] aVarArrValues = p5.a.values();
                                int length4 = aVarArrValues.length;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= length4) {
                                        str2 = str5;
                                        aVar = null;
                                        break;
                                    }
                                    aVar = aVarArrValues[i11];
                                    str2 = str5;
                                    if (aVar.f23069a == b11) {
                                        break;
                                    }
                                    i11++;
                                    str5 = str2;
                                }
                                String strSubstring = str8.substring(24, 44);
                                if (b10 != 1) {
                                    if (b10 != 2 || aVar != p5.a.SDK_ANDROID) {
                                        throw new IllegalArgumentException("The given API key was not supported.");
                                    }
                                    if (length2 >= 57) {
                                        byte[] bArr = new byte[12];
                                        System.arraycopy(bArrDecode, 33, bArr, 0, 12);
                                        TapjoyUtil.convertToHex(bArr);
                                    } else {
                                        throw new IllegalArgumentException("The given API key was invalid.");
                                    }
                                }
                                if (aVar == p5.a.RPC_ANALYTICS) {
                                    z6.f23466r.a(f22226c, str8, "13.0.1", TapjoyConfig.TJC_ANALYTICS_SERVICE_URL, p5.a(string), strSubstring);
                                    Q = str2;
                                    R = str10;
                                    S = str8;
                                    T = str12;
                                    if (obj instanceof Map) {
                                        U = (Map) obj;
                                    }
                                    if (!TextUtils.isEmpty(str11) && f22238i) {
                                        setUserID(A, null);
                                    }
                                    ((a1) z0VarB).close();
                                    if (!z10) {
                                        try {
                                            a(str, obj2);
                                            z5.f23462d.a(mapD.get(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS));
                                        } catch (IOException e10) {
                                            e = e10;
                                            z0Var = null;
                                            TapjoyLog.v("TapjoyConnect", e.getMessage());
                                            i6.a(z0Var);
                                            return false;
                                        } catch (RuntimeException e11) {
                                            e = e11;
                                            z0Var = null;
                                            TapjoyLog.v("TapjoyConnect", e.getMessage());
                                            i6.a(z0Var);
                                            return false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z0Var = null;
                                            i6.a(z0Var);
                                            throw th;
                                        }
                                    }
                                    i6.a(null);
                                    return true;
                                }
                                throw new IOException("Invalid analytics_api_key");
                            }
                            throw new IllegalArgumentException("The given API key was invalid.");
                        } catch (IllegalArgumentException e12) {
                            throw new IllegalArgumentException("The given API key was malformed.", e12);
                        }
                    }
                    throw new IllegalArgumentException("The given API key was malformed.");
                } catch (IOException e13) {
                    e = e13;
                    z0Var = z0VarB;
                } catch (RuntimeException e14) {
                    e = e14;
                    z0Var = z0VarB;
                } catch (Throwable th3) {
                    th = th3;
                    z0Var = z0VarB;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e15) {
            e = e15;
            z0Var = null;
        } catch (RuntimeException e16) {
            e = e16;
            z0Var = null;
        } catch (Throwable th5) {
            th = th5;
            z0Var = null;
        }
    }

    public static void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable) throws TapjoyIntegrationException {
        requestTapjoyConnect(context, str, hashtable, null);
    }

    public boolean a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (str.length() < 1) {
            intent.setData(Uri.parse("market://details"));
            if (X.queryIntentActivities(intent, 0).size() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void a(String str, String str2) {
        if ((str.equals(TapjoyConnectFlag.SERVICE_URL) || str.equals(TapjoyConnectFlag.PLACEMENT_URL)) && !str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        f22235g0.put(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.lang.String r5, java.lang.Object r6) {
        /*
            boolean r0 = r6 instanceof java.lang.String
            r1 = 0
            if (r0 == 0) goto L11
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.NumberFormatException -> L1c
            java.lang.String r6 = r6.trim()     // Catch: java.lang.NumberFormatException -> L1c
            long r3 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> L1c
            goto L1d
        L11:
            boolean r0 = r6 instanceof java.lang.Number
            if (r0 == 0) goto L1c
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.NumberFormatException -> L1c
            long r3 = r6.longValue()     // Catch: java.lang.NumberFormatException -> L1c
            goto L1d
        L1c:
            r3 = r1
        L1d:
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 > 0) goto L29
            com.tapjoy.TapjoyAppSettings r5 = com.tapjoy.TapjoyAppSettings.getInstance()
            r5.removeConnectResult()
            goto L3c
        L29:
            com.tapjoy.TapjoyAppSettings r6 = com.tapjoy.TapjoyAppSettings.getInstance()
            java.lang.String r0 = d()
            r1 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r1
            long r1 = com.tapjoy.internal.p.a()
            long r1 = r1 + r3
            r6.saveConnectResultAndParams(r5, r0, r1)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TapjoyConnectCore.a(java.lang.String, java.lang.Object):void");
    }

    public static /* synthetic */ boolean c(String str) {
        Document documentBuildDocument = TapjoyUtil.buildDocument(str);
        if (documentBuildDocument == null) {
            return true;
        }
        String nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"));
        return nodeTrimValue != null && nodeTrimValue.equals("true");
    }
}
