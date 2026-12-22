package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B/\u0012\u0006\u0010\u0007\u001a\u00020\n\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR\u0012\u0010\b\u001a\u00020\nX\u0087\u0002¢\u0006\u0006\n\u0004\b\b\u0010\u000bR \u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0087\u0002¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0010X\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lcom/appsflyer/internal/AFd1gSDK;", "", "", "values", "()Z", "Ljava/net/HttpURLConnection;", "", "p0", "AFInAppEventType", "(Ljava/net/HttpURLConnection;J)Z", "", "[B", "", "", "AFInAppEventParameterName", "Ljava/util/Map;", "", "valueOf", "I", "p1", "p2", "<init>", "([BLjava/util/Map;I)V", "AFa1vSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFd1gSDK {
    public Map<String, String> AFInAppEventParameterName;

    @NotNull
    public byte[] AFInAppEventType;

    /* JADX INFO: renamed from: valueOf, reason: from kotlin metadata */
    public int values;

    @NotNull
    public static String AFKeystoreWrapper = "https://%smonitorsdk.%s/remote-debug/exception-manager";

    public AFd1gSDK(@NotNull byte[] bArr, Map<String, String> map, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "");
        this.AFInAppEventType = bArr;
        this.AFInAppEventParameterName = map;
        this.values = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean AFInAppEventType(java.net.HttpURLConnection r18, long r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1gSDK.AFInAppEventType(java.net.HttpURLConnection, long):boolean");
    }

    public final boolean values() {
        HttpURLConnection httpURLConnection;
        Throwable th2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str = String.format(AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFKeystoreWrapper().getHostName());
            Intrinsics.checkNotNullExpressionValue(str, "");
            Intrinsics.checkNotNullParameter(str, "");
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            if (uRLConnectionOpenConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                boolean zAFInAppEventType = AFInAppEventType(httpURLConnection, jCurrentTimeMillis);
                httpURLConnection.disconnect();
                return zAFInAppEventType;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb2 = new StringBuilder("error: ");
                    sb2.append(th2);
                    sb2.append("\n\ttook ");
                    sb2.append(jCurrentTimeMillis2);
                    sb2.append("ms\n\t");
                    sb2.append(th2.getMessage());
                    String string = sb2.toString();
                    StringBuilder sb3 = new StringBuilder("HTTP: [");
                    sb3.append(httpURLConnection != null ? httpURLConnection.hashCode() : 0);
                    sb3.append("] ");
                    sb3.append(string);
                    String string2 = sb3.toString();
                    Intrinsics.checkNotNullParameter(string2, "");
                    AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(string2)));
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                } catch (Throwable th4) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            httpURLConnection = null;
            th2 = th5;
        }
    }
}
