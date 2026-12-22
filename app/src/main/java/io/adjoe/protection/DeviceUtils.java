package io.adjoe.protection;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.telephony.emergency.EmergencyNumber;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TapjoyConstants;
import io.adjoe.protection.g;
import java.io.File;
import java.lang.reflect.Field;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class DeviceUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Throwable f27410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f27411b = 0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f27412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f27413b;

        public a(Context context, b bVar) {
            this.f27412a = context;
            this.f27413b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f27412a);
                if (advertisingIdInfo.getId() != null) {
                    this.f27413b.a(advertisingIdInfo.getId());
                } else {
                    this.f27413b.a("errorReading");
                }
            } catch (Exception unused) {
                this.f27413b.a("errorReading");
            }
        }
    }

    public interface b {
        void a(String str);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27414a = "errorReading";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f27415b = "errorReading";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f27416c = "errorReading";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27417d = "errorReading";

        public final String a() {
            return this.f27414a;
        }

        public final String b() {
            return this.f27415b;
        }

        public final String c() {
            return this.f27416c;
        }

        public final String d() {
            return this.f27417d;
        }

        public final void a(String str) {
            this.f27414a = str;
        }

        public final void b(String str) {
            this.f27415b = str;
        }

        public final void c(String str) {
            this.f27416c = str;
        }

        public final void d(String str) {
            this.f27417d = str;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27422a = "errorReading";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f27423b;

        public final void a(String str) {
            this.f27422a = str;
        }

        public final String b() {
            return this.f27422a;
        }

        public final JSONObject a() {
            return this.f27423b;
        }

        public final void a(JSONObject jSONObject) {
            this.f27423b = jSONObject;
        }
    }

    static {
        try {
            System.loadLibrary("protect");
        } catch (Throwable th2) {
            f27410a = th2;
        }
    }

    public static JSONObject a(@NonNull Context context, String str, String str2, String str3, boolean z10) throws JSONException {
        boolean z11 = context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
        String string = Settings.Secure.getString(context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
        JSONObject jSONObject = new JSONObject();
        if (z11) {
            jSONObject.put("advertisingId", str3);
            jSONObject.put("androidId", string);
        }
        jSONObject.put("advertisingIdHashed", a(str3));
        jSONObject.put("androidIdHashed", a(string));
        jSONObject.put("client", context.getPackageName());
        jSONObject.put("externalUserId", str);
        jSONObject.put("clientUserId", str2);
        c cVar = new c();
        if (!z10) {
            try {
                String strDrmInfo = drmInfo();
                if (!strDrmInfo.equals("")) {
                    String[] strArrSplit = strDrmInfo.split(";", -1);
                    if (strArrSplit.length == 4) {
                        cVar.a(strArrSplit[0]);
                        cVar.b(strArrSplit[1]);
                        cVar.c(strArrSplit[2]);
                        cVar.d(strArrSplit[3]);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("securityLevel", cVar.c());
        if ("errorReading".equals(cVar.a())) {
            jSONObject2.put("deviceIdHashed", "errorReading");
        } else {
            jSONObject2.put("deviceIdHashed", a(cVar.a()));
        }
        if (z11) {
            jSONObject2.put("deviceId", cVar.a());
            jSONObject2.put("provisioningId", cVar.b());
            jSONObject2.put("systemId", cVar.d());
        }
        jSONObject.put("widevine", jSONObject2);
        return jSONObject;
    }

    public static Throwable b() {
        Throwable th2 = f27410a;
        f27410a = null;
        return th2;
    }

    private static native String drmInfo();

    public static native String[] isEmulator(Context context);

    private static native String registerToken(Context context, String str, RegisterTokenExtra registerTokenExtra, String str2, boolean z10);

    private static native String socName();

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f27424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f27425b;

        public f() {
            this.f27424a = "errorReading";
            this.f27425b = "errorReading";
        }

        public final String a() {
            return this.f27424a;
        }

        public final String b() {
            return this.f27425b;
        }

        public f(String str, String str2) {
            this.f27424a = str;
            this.f27425b = str2;
        }
    }

    private static String b(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
        } catch (Throwable unused) {
            return "";
        }
    }

    @SuppressLint({"NewApi"})
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f27418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f27419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f27420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f27421d;

        public d(EmergencyNumber emergencyNumber) {
            this.f27418a = emergencyNumber.getNumber();
            this.f27419b = emergencyNumber.getCountryIso();
            this.f27420c = emergencyNumber.getMnc();
            this.f27421d = a(emergencyNumber);
        }

        private String a(EmergencyNumber emergencyNumber) {
            return emergencyNumber.isFromSources(1) ? "network signaling" : emergencyNumber.isFromSources(2) ? "sim" : emergencyNumber.isFromSources(16) ? "platform-maintained database" : emergencyNumber.isFromSources(8) ? "default" : emergencyNumber.isFromSources(4) ? "modem config" : "unknown";
        }

        public final JSONObject a() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("number", this.f27418a);
            jSONObject.put("source", this.f27421d);
            String str = this.f27419b;
            if (str != null && !str.isEmpty()) {
                jSONObject.put("countryIso", this.f27419b);
            }
            String str2 = this.f27420c;
            if (str2 != null && !str2.isEmpty()) {
                jSONObject.put("mnc", this.f27420c);
            }
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    public static JSONObject a(@NonNull Context context, io.adjoe.protection.core.u uVar) throws JSONException {
        boolean z10;
        String strSocName;
        String defaultUserAgent;
        String ssid;
        String str;
        ?? arrayList;
        String strReplaceAll = "errorReading";
        JSONObject jSONObject = new JSONObject();
        Point point = new Point(0, 0);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getRealSize(point);
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        e eVar = new e();
        try {
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            String installerPackageName = packageManager.getInstallerPackageName(packageName);
            if (installerPackageName == null) {
                eVar.a(kotlinx.serialization.json.internal.b.NULL);
            } else {
                eVar.a(installerPackageName);
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(packageName);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("initiatingPackageName", installSourceInfo.getInitiatingPackageName());
                jSONObject2.put("installingPackageName", installSourceInfo.getInstallingPackageName());
                jSONObject2.put("originatingPackageName", installSourceInfo.getOriginatingPackageName());
                if (i10 >= 33) {
                    jSONObject2.put("packageSource", installSourceInfo.getPackageSource());
                }
                eVar.a(jSONObject2);
            }
        } catch (Throwable unused) {
        }
        int i11 = Build.VERSION.SDK_INT;
        jSONObject.put("abis", TextUtils.join(",", Build.SUPPORTED_ABIS));
        jSONObject.put("androidVersion", Build.VERSION.RELEASE);
        jSONObject.put("appVersion", 120);
        jSONObject.put("architecture", System.getProperty("os.arch"));
        jSONObject.put("buildNumber", Build.DISPLAY);
        jSONObject.put("dataDir", context.getApplicationInfo().dataDir);
        jSONObject.put("deviceName", Build.DEVICE);
        jSONObject.put("displayHeight", point.y);
        jSONObject.put("displayWidth", point.x);
        jSONObject.put("installerPackageName", eVar.b());
        jSONObject.put("installSourceInfo", eVar.a());
        jSONObject.put("locale", Locale.getDefault().toString());
        jSONObject.put("modelName", Build.MODEL);
        jSONObject.put("manufacturer", Build.MANUFACTURER);
        jSONObject.put("osApiLevel", i11);
        jSONObject.put("osVersion", System.getProperty("os.version"));
        jSONObject.put("productName", Build.PRODUCT);
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        int i12 = 0;
        while (true) {
            if (i12 >= 9) {
                z10 = false;
                break;
            }
            if (new File(strArr[i12]).exists()) {
                z10 = true;
                break;
            }
            i12++;
        }
        jSONObject.put("rooted", z10);
        jSONObject.put("timeZone", new SimpleDateFormat("ZZZZZ", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
        jSONObject.put("deviceType", context.getResources().getBoolean(R.bool.isTablet) ? "tablet" : "phone");
        try {
            strSocName = socName();
        } catch (Throwable unused2) {
            strSocName = "errorReading";
        }
        if (TextUtils.isEmpty(strSocName) || "errorReading".equals(strSocName) || AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN.equalsIgnoreCase(strSocName)) {
            String strA = a();
            if (!TextUtils.isEmpty(strA)) {
                strSocName = strA;
            }
        }
        jSONObject.put("socName", strSocName);
        jSONObject.put("socNameFallback", a());
        jSONObject.put("userAgentSystem", System.getProperty("http.agent"));
        if (telephonyManager != null) {
            String str2 = "UNDEFINED";
            switch (telephonyManager.getSimState()) {
                case 0:
                    str = "UNKNOWN";
                    break;
                case 1:
                    str = "STATE_ABSENT";
                    break;
                case 2:
                    str = "PIN_REQUIRED";
                    break;
                case 3:
                    str = "PUK_REQUIRED";
                    break;
                case 4:
                    str = "NETWORK_LOCKED";
                    break;
                case 5:
                    str = "READY";
                    break;
                case 6:
                    str = "NOT_READY";
                    break;
                case 7:
                    str = "PERM_DISABLED";
                    break;
                case 8:
                    str = "CARD_IO_ERROR";
                    break;
                case 9:
                    str = "CARD_RESTRICTED";
                    break;
                default:
                    str = "UNDEFINED";
                    break;
            }
            jSONObject.put("simState", str);
            jSONObject.put("networkOperatorName", telephonyManager.getNetworkOperatorName());
            jSONObject.put("simOperatorName", telephonyManager.getSimOperatorName());
            jSONObject.put("networkCountryIso", telephonyManager.getNetworkCountryIso());
            jSONObject.put("simCountryIso", telephonyManager.getSimCountryIso());
            jSONObject.put("networkOperator", telephonyManager.getNetworkOperator());
            jSONObject.put("simOperator", telephonyManager.getSimOperator());
            int phoneType = telephonyManager.getPhoneType();
            if (phoneType == 0) {
                str2 = nd.e.LEVEL_NAME_NONE;
            } else if (phoneType == 1) {
                str2 = "GSM";
            } else if (phoneType == 2) {
                str2 = "CDMA";
            } else if (phoneType == 3) {
                str2 = "SIP";
            }
            jSONObject.put("phoneType", str2);
            jSONObject.put("emergencyNumbers", JSONObject.NULL);
            if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
                Map emergencyNumberList = telephonyManager.getEmergencyNumberList();
                JSONArray jSONArray = new JSONArray();
                Iterator it = emergencyNumberList.entrySet().iterator();
                while (it.hasNext()) {
                    List list = (List) ((Map.Entry) it.next()).getValue();
                    if (list != null && !list.isEmpty()) {
                        arrayList = new ArrayList(list.size());
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new d(a0.a(it2.next())));
                        }
                    } else {
                        arrayList = Collections.EMPTY_LIST;
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        jSONArray.put(((d) it3.next()).a());
                    }
                }
                jSONObject.put("emergencyNumbers", jSONArray);
            }
        }
        try {
            defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        } catch (AndroidRuntimeException unused3) {
            defaultUserAgent = "errorReading";
        }
        jSONObject.put("userAgentWebView", defaultUserAgent);
        if (uVar != null) {
            jSONObject.put("libraryVersion", uVar.c());
            jSONObject.put("externalVersion", uVar.b());
            jSONObject.put("clientAppVersion", uVar.a());
        }
        String[] strArrIsEmulator = new String[1];
        try {
            strArrIsEmulator = isEmulator(context);
        } catch (Throwable unused4) {
            strArrIsEmulator[0] = "EXCEPTION_JAVA";
        }
        jSONObject.put("emulatorFlags", b0.a(", ", strArrIsEmulator));
        jSONObject.put("buildNumber", Build.VERSION.INCREMENTAL);
        int i13 = Build.VERSION.SDK_INT;
        String str3 = "";
        if (i13 < 27) {
            strReplaceAll = "apiVersionTooLow";
        } else if ((i13 < 29 || ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != -1) && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1) {
            WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(TapjoyConstants.TJC_CONNECTION_TYPE_WIFI)).getConnectionInfo();
            if (connectionInfo != null && (ssid = connectionInfo.getSSID()) != null && !ssid.isEmpty() && !"<unknown ssid>".equals(ssid)) {
                strReplaceAll = ssid.replaceAll("\"", "");
            }
        } else {
            strReplaceAll = "permissionDenied";
        }
        if (!strReplaceAll.isEmpty()) {
            jSONObject.put("wifiName", strReplaceAll);
        }
        List<Sensor> sensorList = ((SensorManager) context.getSystemService("sensor")).getSensorList(-1);
        ArrayList arrayList2 = new ArrayList(sensorList.size());
        Iterator<Sensor> it4 = sensorList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(it4.next().getName());
        }
        jSONObject.put("sensors", new JSONArray((Collection) arrayList2));
        jSONObject.put("isScreenActive", ((PowerManager) context.getSystemService("power")).isInteractive());
        int i14 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        if (i14 >= 0) {
            jSONObject.put("screenBrightness", i14);
        }
        int i15 = Settings.System.getInt(context.getContentResolver(), "screen_brightness_mode", -1);
        if (i15 == 0) {
            str3 = "manual";
        } else if (i15 == 1) {
            str3 = AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_AUTOMATIC;
        }
        if (!str3.isEmpty()) {
            jSONObject.put("screenBrightnessMode", str3);
        }
        jSONObject.put("isUSBDebuggingEnabled", Settings.System.getInt(context.getContentResolver(), "adb_enabled", -1) > 0);
        jSONObject.put("batteryInfo", g.b.h(g.b.g(g.b.f(g.b.e(g.b.d(g.b.c(g.b.b(g.b.a(new g.b((BatteryManager) context.getSystemService("batterymanager"), context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))))))))))).a());
        return jSONObject;
    }

    public static void a(Context context, b bVar) {
        AsyncTask.execute(new a(context, bVar));
    }

    public static String a(String str) {
        try {
            byte[] bArrA = h.a(str);
            if (bArrA == null) {
                return "";
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                for (byte b10 : bArrA) {
                    String hexString = Integer.toHexString(b10 & 255);
                    if (hexString.length() == 1) {
                        sb2.append('0');
                    }
                    sb2.append(hexString);
                }
                return sb2.toString();
            } catch (Exception unused) {
                return "error_hashing";
            }
        } catch (NoSuchAlgorithmException unused2) {
            return "";
        }
    }

    public static f a(Context context, String str, RegisterTokenExtra registerTokenExtra, boolean z10) {
        Field field = RegisterTokenExtra.class.getDeclaredFields()[0];
        Field[] declaredFields = RegisterTokenExtra.class.getDeclaredFields();
        int length = declaredFields.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Field field2 = declaredFields[i10];
            if (!field2.isSynthetic()) {
                field = field2;
                break;
            }
            i10++;
        }
        String[] strArrSplit = registerToken(context, str, registerTokenExtra, field.getName(), z10).split(";", -1);
        if (strArrSplit.length != 2) {
            return new f();
        }
        return new f(strArrSplit[0], strArrSplit[1]);
    }

    private static String a() {
        String strB;
        String strB2;
        if (Build.VERSION.SDK_INT >= 31) {
            strB = Build.SOC_MODEL;
            strB2 = Build.SOC_MANUFACTURER;
        } else {
            strB = "";
            strB2 = "";
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.soc.model");
        }
        if (TextUtils.isEmpty(strB2)) {
            strB2 = b("ro.soc.manufacturer");
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.board.platform");
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.chipname");
        }
        if (TextUtils.isEmpty(strB)) {
            strB = b("ro.hardware");
        }
        if (TextUtils.isEmpty(strB)) {
            return strB2;
        }
        if (TextUtils.isEmpty(strB2)) {
            return strB;
        }
        Locale locale = Locale.US;
        if (strB.toLowerCase(locale).contains(strB2.toLowerCase(locale))) {
            return strB;
        }
        return strB2 + " " + strB;
    }

    public static JSONArray a(@NonNull Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Collection<? extends io.adjoe.protection.core.x> collectionA = io.adjoe.protection.core.i.a(io.adjoe.protection.core.s.a(context).iterator());
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends io.adjoe.protection.core.x> it = collectionA.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        return jSONArray;
    }
}
