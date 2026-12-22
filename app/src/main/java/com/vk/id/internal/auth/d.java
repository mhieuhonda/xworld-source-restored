package com.vk.id.internal.auth;

import com.vk.id.OAuth;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f23694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f23695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f23696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final OAuth f23697k;

    public d(@NotNull String appId, @NotNull String clientSecret, @NotNull String codeChallenge, @NotNull String codeChallengeMethod, @NotNull String deviceId, @NotNull String redirectUri, @NotNull String state, String str, String str2, boolean z10, OAuth oAuth) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(codeChallenge, "codeChallenge");
        Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f23687a = appId;
        this.f23688b = clientSecret;
        this.f23689c = codeChallenge;
        this.f23690d = codeChallengeMethod;
        this.f23691e = deviceId;
        this.f23692f = redirectUri;
        this.f23693g = state;
        this.f23694h = str;
        this.f23695i = str2;
        this.f23696j = z10;
        this.f23697k = oAuth;
    }

    public static /* synthetic */ d copy$default(d dVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, OAuth oAuth, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f23687a;
        }
        if ((i10 & 2) != 0) {
            str2 = dVar.f23688b;
        }
        if ((i10 & 4) != 0) {
            str3 = dVar.f23689c;
        }
        if ((i10 & 8) != 0) {
            str4 = dVar.f23690d;
        }
        if ((i10 & 16) != 0) {
            str5 = dVar.f23691e;
        }
        if ((i10 & 32) != 0) {
            str6 = dVar.f23692f;
        }
        if ((i10 & 64) != 0) {
            str7 = dVar.f23693g;
        }
        if ((i10 & 128) != 0) {
            str8 = dVar.f23694h;
        }
        if ((i10 & 256) != 0) {
            str9 = dVar.f23695i;
        }
        if ((i10 & 512) != 0) {
            z10 = dVar.f23696j;
        }
        if ((i10 & 1024) != 0) {
            oAuth = dVar.f23697k;
        }
        boolean z11 = z10;
        OAuth oAuth2 = oAuth;
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return dVar.copy(str, str2, str15, str4, str14, str12, str13, str10, str11, z11, oAuth2);
    }

    @NotNull
    public final String component1() {
        return this.f23687a;
    }

    public final boolean component10() {
        return this.f23696j;
    }

    public final OAuth component11() {
        return this.f23697k;
    }

    @NotNull
    public final String component2() {
        return this.f23688b;
    }

    @NotNull
    public final String component3() {
        return this.f23689c;
    }

    @NotNull
    public final String component4() {
        return this.f23690d;
    }

    @NotNull
    public final String component5() {
        return this.f23691e;
    }

    @NotNull
    public final String component6() {
        return this.f23692f;
    }

    @NotNull
    public final String component7() {
        return this.f23693g;
    }

    public final String component8() {
        return this.f23694h;
    }

    public final String component9() {
        return this.f23695i;
    }

    @NotNull
    public final d copy(@NotNull String appId, @NotNull String clientSecret, @NotNull String codeChallenge, @NotNull String codeChallengeMethod, @NotNull String deviceId, @NotNull String redirectUri, @NotNull String state, String str, String str2, boolean z10, OAuth oAuth) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(codeChallenge, "codeChallenge");
        Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        Intrinsics.checkNotNullParameter(state, "state");
        return new d(appId, clientSecret, codeChallenge, codeChallengeMethod, deviceId, redirectUri, state, str, str2, z10, oAuth);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f23687a, dVar.f23687a) && Intrinsics.areEqual(this.f23688b, dVar.f23688b) && Intrinsics.areEqual(this.f23689c, dVar.f23689c) && Intrinsics.areEqual(this.f23690d, dVar.f23690d) && Intrinsics.areEqual(this.f23691e, dVar.f23691e) && Intrinsics.areEqual(this.f23692f, dVar.f23692f) && Intrinsics.areEqual(this.f23693g, dVar.f23693g) && Intrinsics.areEqual(this.f23694h, dVar.f23694h) && Intrinsics.areEqual(this.f23695i, dVar.f23695i) && this.f23696j == dVar.f23696j && this.f23697k == dVar.f23697k;
    }

    @NotNull
    public final String getAppId() {
        return this.f23687a;
    }

    @NotNull
    public final String getClientSecret() {
        return this.f23688b;
    }

    @NotNull
    public final String getCodeChallenge() {
        return this.f23689c;
    }

    @NotNull
    public final String getCodeChallengeMethod() {
        return this.f23690d;
    }

    @NotNull
    public final String getDeviceId() {
        return this.f23691e;
    }

    public final String getLocale() {
        return this.f23694h;
    }

    public final OAuth getOAuth() {
        return this.f23697k;
    }

    @NotNull
    public final String getRedirectUri() {
        return this.f23692f;
    }

    @NotNull
    public final String getState() {
        return this.f23693g;
    }

    public final String getTheme() {
        return this.f23695i;
    }

    public final boolean getWebAuthPhoneScreen() {
        return this.f23696j;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f23687a.hashCode() * 31) + this.f23688b.hashCode()) * 31) + this.f23689c.hashCode()) * 31) + this.f23690d.hashCode()) * 31) + this.f23691e.hashCode()) * 31) + this.f23692f.hashCode()) * 31) + this.f23693g.hashCode()) * 31;
        String str = this.f23694h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23695i;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + androidx.compose.animation.f.a(this.f23696j)) * 31;
        OAuth oAuth = this.f23697k;
        return iHashCode3 + (oAuth != null ? oAuth.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AuthOptions(appId=" + this.f23687a + ", clientSecret=" + this.f23688b + ", codeChallenge=" + this.f23689c + ", codeChallengeMethod=" + this.f23690d + ", deviceId=" + this.f23691e + ", redirectUri=" + this.f23692f + ", state=" + this.f23693g + ", locale=" + this.f23694h + ", theme=" + this.f23695i + ", webAuthPhoneScreen=" + this.f23696j + ", oAuth=" + this.f23697k + ")";
    }
}
