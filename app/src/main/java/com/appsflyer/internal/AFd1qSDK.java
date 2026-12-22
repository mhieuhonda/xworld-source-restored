package com.appsflyer.internal;

import android.util.Base64;
import com.facebook.appevents.UserDataStore;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.e0;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\u0012\u0006\u0010\u0002\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH×\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0012\u0010\n\u001a\u00020\u0006X\u0086\u0002¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\fX\u0007¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\fX\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\fX\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011"}, d2 = {"Lcom/appsflyer/internal/AFd1qSDK;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lorg/json/JSONObject;", "AFInAppEventParameterName", "()Lorg/json/JSONObject;", "", "toString", "()Ljava/lang/String;", "AFInAppEventType", "I", "Ljava/lang/String;", "values", "AFKeystoreWrapper", "valueOf", "p1", "p2", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "AFa1ySDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class AFd1qSDK {

    /* JADX INFO: renamed from: AFa1ySDK, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    @NotNull
    final String values;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    int AFInAppEventParameterName;

    @NotNull
    public final String valueOf;

    /* JADX INFO: renamed from: values, reason: from kotlin metadata */
    @NotNull
    public final String AFKeystoreWrapper;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1qSDK$AFa1ySDK, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/appsflyer/internal/AFd1qSDK$AFa1ySDK;", "", "", "p0", "", "", "p1", "", "values", "(Ljava/lang/Integer;[Ljava/lang/String;)Z", "Lcom/appsflyer/internal/AFd1qSDK;", "AFKeystoreWrapper", "(Ljava/lang/String;)Lcom/appsflyer/internal/AFd1qSDK;", "AFInAppEventType", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private static String AFInAppEventType(String str, String str2) {
            String strSubstring = str.substring(str2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            String string = e0.trim(strSubstring).toString();
            Intrinsics.checkNotNullParameter(string, "");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            Intrinsics.checkNotNullParameter(bytes, "");
            byte[] bArrDecode = Base64.decode(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
            return new String(bArrDecode, charset);
        }

        public static AFd1qSDK AFKeystoreWrapper(@NotNull String p02) {
            Intrinsics.checkNotNullParameter(p02, "");
            List<String> listSplit$default = e0.split$default((CharSequence) p02, new String[]{he.f.LINE_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 4) {
                return null;
            }
            String strAFInAppEventType = null;
            String strAFInAppEventType2 = null;
            String strAFInAppEventType3 = null;
            Integer numValueOf = null;
            for (String str : listSplit$default) {
                if (z.startsWith$default(str, "label=", false, 2, null)) {
                    strAFInAppEventType = AFInAppEventType(str, "label=");
                } else if (z.startsWith$default(str, "hashName=", false, 2, null)) {
                    strAFInAppEventType2 = AFInAppEventType(str, "hashName=");
                } else if (!z.startsWith$default(str, "stackTrace=", false, 2, null)) {
                    if (!z.startsWith$default(str, "c=", false, 2, null)) {
                        break;
                    }
                    String strSubstring = str.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    numValueOf = Integer.valueOf(Integer.parseInt(e0.trim(strSubstring).toString()));
                } else {
                    strAFInAppEventType3 = AFInAppEventType(str, "stackTrace=");
                }
            }
            if (values(numValueOf, strAFInAppEventType, strAFInAppEventType2, strAFInAppEventType3)) {
                return null;
            }
            Intrinsics.checkNotNull(strAFInAppEventType);
            Intrinsics.checkNotNull(strAFInAppEventType2);
            Intrinsics.checkNotNull(strAFInAppEventType3);
            Intrinsics.checkNotNull(numValueOf);
            return new AFd1qSDK(strAFInAppEventType, strAFInAppEventType2, strAFInAppEventType3, numValueOf.intValue());
        }

        private static boolean values(Integer p02, String... p12) {
            boolean z10 = p02 == null;
            int length = p12.length;
            for (int i10 = 0; i10 < 3; i10++) {
                String str = p12[i10];
                z10 = z10 || str == null || str.length() == 0;
            }
            return z10;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AFd1qSDK(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.AFKeystoreWrapper = str;
        this.values = str2;
        this.valueOf = str3;
        this.AFInAppEventParameterName = i10;
    }

    @NotNull
    public final JSONObject AFInAppEventParameterName() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("label", this.AFKeystoreWrapper);
        jSONObject.put("hash_name", this.values);
        jSONObject.put(UserDataStore.STATE, this.valueOf);
        jSONObject.put("c", String.valueOf(this.AFInAppEventParameterName));
        return jSONObject;
    }

    public final boolean equals(Object p02) {
        if (this == p02) {
            return true;
        }
        if (!(p02 instanceof AFd1qSDK)) {
            return false;
        }
        AFd1qSDK aFd1qSDK = (AFd1qSDK) p02;
        return Intrinsics.areEqual(this.AFKeystoreWrapper, aFd1qSDK.AFKeystoreWrapper) && Intrinsics.areEqual(this.values, aFd1qSDK.values) && Intrinsics.areEqual(this.valueOf, aFd1qSDK.valueOf) && this.AFInAppEventParameterName == aFd1qSDK.AFInAppEventParameterName;
    }

    public final int hashCode() {
        return (((((this.AFKeystoreWrapper.hashCode() * 31) + this.values.hashCode()) * 31) + this.valueOf.hashCode()) * 31) + this.AFInAppEventParameterName;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AFd1qSDK(AFKeystoreWrapper=");
        sb2.append(this.AFKeystoreWrapper);
        sb2.append(", values=");
        sb2.append(this.values);
        sb2.append(", valueOf=");
        sb2.append(this.valueOf);
        sb2.append(", AFInAppEventParameterName=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ AFd1qSDK(String str, String str2, String str3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? 1 : i10);
    }
}
