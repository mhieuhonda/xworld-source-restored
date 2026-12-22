package androidx.credentials.provider.utils;

import android.os.Build;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f13042b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final p1 createFromJSONObject(@NotNull JSONObject appInfoJsonObject, boolean z10) throws JSONException {
            Intrinsics.checkNotNullParameter(appInfoJsonObject, "appInfoJsonObject");
            JSONArray jSONArray = appInfoJsonObject.getJSONArray("signatures");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (!z10 || !Intrinsics.areEqual("userdebug", jSONArray.getJSONObject(i10).optString(r7.e.DEFAULT_BUILD_METHOD)) || Intrinsics.areEqual("userdebug", Build.TYPE)) {
                    String string = jSONArray.getJSONObject(i10).getString("cert_fingerprint_sha256");
                    Intrinsics.checkNotNullExpressionValue(string, "signaturesJson.getJSONOb…etString(FINGERPRINT_KEY)");
                    linkedHashSet.add(string);
                }
            }
            String string2 = appInfoJsonObject.getString("package_name");
            Intrinsics.checkNotNullExpressionValue(string2, "appInfoJsonObject.getString(PACKAGE_NAME_KEY)");
            return new p1(string2, linkedHashSet);
        }

        @NotNull
        public final List<p1> extractPrivilegedApps$credentials_release(@NotNull JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jsonObject.getJSONArray("apps");
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                if (Intrinsics.areEqual(jSONObject.getString("type"), "android")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(TJAdUnitConstants.String.VIDEO_INFO);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "appJsonObject.getJSONObject(APP_INFO_KEY)");
                    arrayList.add(createFromJSONObject(jSONObject2, true));
                }
            }
            return arrayList;
        }

        public a() {
        }
    }

    public p1(@NotNull String packageName, @NotNull Set<String> fingerprints) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fingerprints, "fingerprints");
        this.f13041a = packageName;
        this.f13042b = fingerprints;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ p1 copy$default(p1 p1Var, String str, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = p1Var.f13041a;
        }
        if ((i10 & 2) != 0) {
            set = p1Var.f13042b;
        }
        return p1Var.copy(str, set);
    }

    @NotNull
    public static final p1 createFromJSONObject(@NotNull JSONObject jSONObject, boolean z10) {
        return Companion.createFromJSONObject(jSONObject, z10);
    }

    @NotNull
    public final String component1() {
        return this.f13041a;
    }

    @NotNull
    public final Set<String> component2() {
        return this.f13042b;
    }

    @NotNull
    public final p1 copy(@NotNull String packageName, @NotNull Set<String> fingerprints) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fingerprints, "fingerprints");
        return new p1(packageName, fingerprints);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return Intrinsics.areEqual(this.f13041a, p1Var.f13041a) && Intrinsics.areEqual(this.f13042b, p1Var.f13042b);
    }

    @NotNull
    public final Set<String> getFingerprints() {
        return this.f13042b;
    }

    @NotNull
    public final String getPackageName() {
        return this.f13041a;
    }

    public int hashCode() {
        return (this.f13041a.hashCode() * 31) + this.f13042b.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrivilegedApp(packageName=" + this.f13041a + ", fingerprints=" + this.f13042b + ')';
    }
}
