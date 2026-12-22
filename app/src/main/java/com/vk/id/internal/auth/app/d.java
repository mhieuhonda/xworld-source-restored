package com.vk.id.internal.auth.app;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23684c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d parse(@NotNull JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            String string = json.getString("pkg");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new d(string, json.getString("sha256"), e.a(json, "weight", 0));
        }

        public a() {
        }
    }

    public d(@NotNull String appPackage, String str, int i10) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        this.f23682a = appPackage;
        this.f23683b = str;
        this.f23684c = i10;
    }

    public static /* synthetic */ d copy$default(d dVar, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = dVar.f23682a;
        }
        if ((i11 & 2) != 0) {
            str2 = dVar.f23683b;
        }
        if ((i11 & 4) != 0) {
            i10 = dVar.f23684c;
        }
        return dVar.copy(str, str2, i10);
    }

    @NotNull
    public final String component1() {
        return this.f23682a;
    }

    public final String component2() {
        return this.f23683b;
    }

    public final int component3() {
        return this.f23684c;
    }

    @NotNull
    public final d copy(@NotNull String appPackage, String str, int i10) {
        Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        return new d(appPackage, str, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f23682a, dVar.f23682a) && Intrinsics.areEqual(this.f23683b, dVar.f23683b) && this.f23684c == dVar.f23684c;
    }

    @NotNull
    public final String getAppPackage() {
        return this.f23682a;
    }

    public final String getAppSha() {
        return this.f23683b;
    }

    public final int getWeight() {
        return this.f23684c;
    }

    public int hashCode() {
        int iHashCode = this.f23682a.hashCode() * 31;
        String str = this.f23683b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f23684c;
    }

    @NotNull
    public String toString() {
        return "VkAuthSilentAuthProvider(appPackage=" + this.f23682a + ", appSha=" + this.f23683b + ", weight=" + this.f23684c + ")";
    }

    public /* synthetic */ d(String str, String str2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? 0 : i10);
    }
}
