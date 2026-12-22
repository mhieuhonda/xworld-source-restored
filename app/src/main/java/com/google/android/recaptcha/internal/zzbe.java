package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.c1;
import kotlin.collections.m1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbe {
    public zzbe() {
        new ConcurrentHashMap();
        zzb();
    }

    @NotNull
    public static final Set zza(@NotNull Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzqi.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzqi.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzqi.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzqi.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzqi.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return m1.emptySet();
        }
    }

    private static final Map zzb() {
        Map mapMutableMapOf = c1.mutableMapOf(m.to(0, zzqi.NET_CAPABILITY_MMS), m.to(1, zzqi.NET_CAPABILITY_SUPL), m.to(2, zzqi.NET_CAPABILITY_DUN), m.to(3, zzqi.NET_CAPABILITY_FOTA), m.to(4, zzqi.NET_CAPABILITY_IMS), m.to(5, zzqi.NET_CAPABILITY_CBS), m.to(6, zzqi.NET_CAPABILITY_WIFI_P2P), m.to(7, zzqi.NET_CAPABILITY_IA), m.to(8, zzqi.NET_CAPABILITY_RCS), m.to(9, zzqi.NET_CAPABILITY_XCAP), m.to(10, zzqi.NET_CAPABILITY_EIMS), m.to(11, zzqi.NET_CAPABILITY_NOT_METERED), m.to(12, zzqi.NET_CAPABILITY_INTERNET), m.to(13, zzqi.NET_CAPABILITY_NOT_RESTRICTED), m.to(14, zzqi.NET_CAPABILITY_TRUSTED), m.to(15, zzqi.NET_CAPABILITY_NOT_VPN));
        int i10 = Build.VERSION.SDK_INT;
        mapMutableMapOf.put(17, zzqi.NET_CAPABILITY_CAPTIVE_PORTAL);
        mapMutableMapOf.put(16, zzqi.NET_CAPABILITY_VALIDATED);
        if (i10 >= 28) {
            mapMutableMapOf.put(18, zzqi.NET_CAPABILITY_NOT_ROAMING);
            mapMutableMapOf.put(19, zzqi.NET_CAPABILITY_FOREGROUND);
            mapMutableMapOf.put(20, zzqi.NET_CAPABILITY_NOT_CONGESTED);
            mapMutableMapOf.put(21, zzqi.NET_CAPABILITY_NOT_SUSPENDED);
        }
        if (i10 >= 29) {
            mapMutableMapOf.put(23, zzqi.NET_CAPABILITY_MCX);
        }
        if (i10 >= 30) {
            mapMutableMapOf.put(25, zzqi.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i10 >= 31) {
            mapMutableMapOf.put(32, zzqi.NET_CAPABILITY_HEAD_UNIT);
            mapMutableMapOf.put(29, zzqi.NET_CAPABILITY_ENTERPRISE);
        }
        if (i10 >= 33) {
            mapMutableMapOf.put(35, zzqi.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            mapMutableMapOf.put(34, zzqi.NET_CAPABILITY_PRIORITIZE_LATENCY);
            mapMutableMapOf.put(33, zzqi.NET_CAPABILITY_MMTEL);
        }
        return mapMutableMapOf;
    }
}
