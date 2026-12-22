package io.adjoe.core.net;

import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.tapjoy.TapjoyConstants;
import io.adjoe.logger.LogTag;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes6.dex */
public final class pe implements m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Double f26447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f26449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f26452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f26453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f26454m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Long f26455n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Long f26456o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Long f26457p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Long f26458q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Long f26459r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Long f26460s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Long f26461t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f26462u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f26463v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f26464w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Integer f26465x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f26466y;

    public pe(le dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        me meVar = (me) dataProvider;
        String str = Build.MODEL;
        this.f26442a = str;
        LogTag logTag = io.adjoe.sdk.internal.o.f27854a;
        this.f26443b = Build.BRAND;
        this.f26444c = str;
        this.f26445d = Build.ID;
        this.f26446e = meVar.a();
        this.f26447f = Double.valueOf(meVar.f26337b);
        this.f26448g = io.adjoe.sdk.internal.o.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(meVar.f26338c.x);
        sb2.append('x');
        sb2.append(meVar.f26338c.y);
        this.f26449h = sb2.toString();
        Point point = meVar.f26338c;
        this.f26450i = point.y;
        this.f26451j = point.x;
        this.f26452k = Boolean.TRUE;
        this.f26453l = Boolean.valueOf(meVar.f26339d);
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        this.f26454m = Boolean.valueOf(kotlin.text.e0.contains$default((CharSequence) FINGERPRINT, (CharSequence) "generic", false, 2, (Object) null));
        this.f26455n = Long.valueOf(Runtime.getRuntime().totalMemory());
        this.f26456o = Long.valueOf(Runtime.getRuntime().freeMemory());
        this.f26457p = Long.valueOf(Runtime.getRuntime().maxMemory());
        this.f26458q = ne.c();
        this.f26459r = ne.d();
        this.f26460s = ne.b();
        this.f26461t = ne.a();
        this.f26462u = io.adjoe.sdk.internal.o.a(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        this.f26463v = TimeZone.getDefault().getID();
        String string = Locale.getDefault().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f26464w = string;
        this.f26465x = Integer.valueOf(Runtime.getRuntime().availableProcessors());
        this.f26466y = meVar.f26340e;
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", this.f26442a);
        String str = this.f26443b;
        if (str != null) {
            jSONObjectPut.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_FAMILIY, str);
        }
        String str2 = this.f26444c;
        if (str2 != null) {
            jSONObjectPut.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, str2);
        }
        String str3 = this.f26445d;
        if (str3 != null) {
            jSONObjectPut.put("model_id", str3);
        }
        String str4 = this.f26446e;
        if (str4 != null) {
            jSONObjectPut.put("arch", str4);
        }
        Double d10 = this.f26447f;
        if (d10 != null) {
            jSONObjectPut.put("battery_level", d10.doubleValue());
        }
        String str5 = this.f26448g;
        if (str5 != null) {
            jSONObjectPut.put("manufacturer", str5);
        }
        String str6 = this.f26449h;
        if (str6 != null) {
            jSONObjectPut.put("screen_resolution", str6);
        }
        jSONObjectPut.put("screen_height_pixels", this.f26450i);
        jSONObjectPut.put("screen_width_pixels", this.f26451j);
        Boolean bool = this.f26452k;
        if (bool != null) {
            jSONObjectPut.put(w1.c.ONLINE_EXTRAS_KEY, bool.booleanValue());
        }
        Boolean bool2 = this.f26453l;
        if (bool2 != null) {
            jSONObjectPut.put("charging", bool2.booleanValue());
        }
        Boolean bool3 = this.f26454m;
        if (bool3 != null) {
            jSONObjectPut.put("simulator", bool3.booleanValue());
        }
        Long l10 = this.f26455n;
        if (l10 != null) {
            jSONObjectPut.put("memory_size", l10.longValue());
        }
        Long l11 = this.f26456o;
        if (l11 != null) {
            jSONObjectPut.put("free_memory", l11.longValue());
        }
        Long l12 = this.f26457p;
        if (l12 != null) {
            jSONObjectPut.put("usable_memory", l12.longValue());
        }
        Long l13 = this.f26458q;
        if (l13 != null) {
            jSONObjectPut.put("storage_size", l13.longValue());
        }
        Long l14 = this.f26459r;
        if (l14 != null) {
            jSONObjectPut.put("free_storage", l14.longValue());
        }
        Long l15 = this.f26460s;
        if (l15 != null) {
            jSONObjectPut.put("external_storage_size", l15.longValue());
        }
        Long l16 = this.f26461t;
        if (l16 != null) {
            jSONObjectPut.put("external_free_storage", l16.longValue());
        }
        String str7 = this.f26462u;
        if (str7 != null) {
            jSONObjectPut.put("boot_time", str7);
        }
        String str8 = this.f26463v;
        if (str8 != null) {
            jSONObjectPut.put(TapjoyConstants.TJC_DEVICE_TIMEZONE, str8);
        }
        String str9 = this.f26464w;
        if (str9 != null) {
            jSONObjectPut.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, str9);
        }
        Integer num = this.f26465x;
        if (num != null) {
            jSONObjectPut.put("processor_count", num.intValue());
        }
        String str10 = this.f26466y;
        if (str10 != null) {
            jSONObjectPut.put(TapjoyConstants.TJC_DEVICE_TYPE_NAME, str10);
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }
}
