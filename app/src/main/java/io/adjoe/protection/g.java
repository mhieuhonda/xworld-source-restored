package io.adjoe.protection;

import android.content.Intent;
import android.os.BatteryManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import j$.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f27509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f27510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f27511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f27512g;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BatteryManager f27513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f27514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f27515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f27516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f27518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private double f27519g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f27520h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private double f27521i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f27522j;

        public static b a(b bVar) {
            bVar.f27517e = Math.max(bVar.f27513a.getIntProperty(4), 0);
            return bVar;
        }

        public static b b(b bVar) {
            int i10 = bVar.f27515c;
            if (i10 == 2) {
                bVar.f27518f = "charging";
                return bVar;
            }
            if (i10 == 3) {
                bVar.f27518f = "discharging";
                return bVar;
            }
            if (i10 == 4) {
                bVar.f27518f = "not_charging";
                return bVar;
            }
            if (i10 != 5) {
                bVar.f27518f = "unknown";
                return bVar;
            }
            bVar.f27518f = "full";
            return bVar;
        }

        public static b c(b bVar) {
            Intent intent = bVar.f27514b;
            if (intent == null) {
                bVar.f27516d = -1;
                return bVar;
            }
            bVar.f27516d = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            return bVar;
        }

        public static b d(b bVar) {
            Intent intent = bVar.f27514b;
            if (intent == null) {
                bVar.f27519g = -1.0d;
                return bVar;
            }
            bVar.f27519g = ((double) (bVar.f27516d * 100)) / ((double) intent.getIntExtra("scale", -1));
            return bVar;
        }

        public static b e(b bVar) {
            Intent intent = bVar.f27514b;
            if (intent == null) {
                bVar.f27521i = -1.0d;
                return bVar;
            }
            bVar.f27521i = ((double) intent.getIntExtra("temperature", -1)) / 10.0d;
            return bVar;
        }

        public static b f(b bVar) {
            Intent intent = bVar.f27514b;
            if (intent == null) {
                bVar.f27520h = "unknown";
                return bVar;
            }
            switch (intent.getIntExtra(IntegrityManager.INTEGRITY_TYPE_HEALTH, -1)) {
                case 2:
                    bVar.f27520h = "good";
                    break;
                case 3:
                    bVar.f27520h = "overheat";
                    break;
                case 4:
                    bVar.f27520h = "dead";
                    break;
                case 5:
                    bVar.f27520h = "over_voltage";
                    break;
                case 6:
                    bVar.f27520h = "unspecified_failure";
                    break;
                case 7:
                    bVar.f27520h = "cold";
                    break;
                default:
                    bVar.f27520h = "unknown";
                    break;
            }
            return bVar;
        }

        public static b g(b bVar) {
            int i10 = bVar.f27515c;
            if (i10 != 2 && i10 != 5) {
                bVar.f27522j = "not_charging";
                return bVar;
            }
            Intent intent = bVar.f27514b;
            if (intent == null) {
                bVar.f27522j = "unknown";
                return bVar;
            }
            int intExtra = intent.getIntExtra("plugged", -1);
            if (intExtra == 1) {
                bVar.f27522j = "AC";
                return bVar;
            }
            if (intExtra == 2) {
                bVar.f27522j = "USB";
                return bVar;
            }
            if (intExtra == 4) {
                bVar.f27522j = "wireless";
                return bVar;
            }
            if (intExtra != 8) {
                bVar.f27522j = "unknown";
                return bVar;
            }
            bVar.f27522j = "dock";
            return bVar;
        }

        public static g h(b bVar) {
            return new g(bVar.f27516d, bVar.f27517e, bVar.f27518f, bVar.f27519g, bVar.f27520h, bVar.f27521i, bVar.f27522j);
        }

        private b(@NonNull BatteryManager batteryManager, Intent intent) {
            Objects.requireNonNull(batteryManager);
            this.f27513a = batteryManager;
            this.f27514b = intent;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f27515c = batteryManager.getIntProperty(6);
            } else if (intent != null) {
                this.f27515c = intent.getIntExtra("status", -1);
            } else {
                this.f27515c = -1;
            }
        }
    }

    public g(int i10, int i11, String str, double d10, String str2, double d11, String str3) {
        this.f27506a = i10;
        this.f27507b = i11;
        this.f27508c = str;
        this.f27509d = d10;
        this.f27510e = str2;
        this.f27511f = d11;
        this.f27512g = str3;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i10 = this.f27506a;
        if (i10 > -1) {
            jSONObject.put(FirebaseAnalytics.Param.LEVEL, i10);
        }
        int i11 = this.f27507b;
        if (i11 > 0) {
            jSONObject.put("capacity", i11);
        }
        if (!"unknown".equals(this.f27508c)) {
            jSONObject.put("chargeState", this.f27508c);
        }
        double d10 = this.f27509d;
        if (d10 > -1.0d) {
            jSONObject.put("percentage", d10);
        }
        if (!"unknown".equals(this.f27510e)) {
            jSONObject.put(IntegrityManager.INTEGRITY_TYPE_HEALTH, this.f27510e);
        }
        double d11 = this.f27511f;
        if (d11 > -1.0d) {
            jSONObject.put("temperature", d11);
        }
        if (!"unknown".equals(this.f27512g)) {
            jSONObject.put("plugType", this.f27512g);
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }
}
