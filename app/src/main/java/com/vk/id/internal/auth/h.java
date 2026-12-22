package com.vk.id.internal.auth;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23716c;

    public h(@NotNull String clientID, @NotNull String clientSecret, @NotNull String redirectUri) {
        Intrinsics.checkNotNullParameter(clientID, "clientID");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        this.f23714a = clientID;
        this.f23715b = clientSecret;
        this.f23716c = redirectUri;
    }

    public static /* synthetic */ h copy$default(h hVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f23714a;
        }
        if ((i10 & 2) != 0) {
            str2 = hVar.f23715b;
        }
        if ((i10 & 4) != 0) {
            str3 = hVar.f23716c;
        }
        return hVar.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f23714a;
    }

    @NotNull
    public final String component2() {
        return this.f23715b;
    }

    @NotNull
    public final String component3() {
        return this.f23716c;
    }

    @NotNull
    public final h copy(@NotNull String clientID, @NotNull String clientSecret, @NotNull String redirectUri) {
        Intrinsics.checkNotNullParameter(clientID, "clientID");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new h(clientID, clientSecret, redirectUri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f23714a, hVar.f23714a) && Intrinsics.areEqual(this.f23715b, hVar.f23715b) && Intrinsics.areEqual(this.f23716c, hVar.f23716c);
    }

    @NotNull
    public final String getClientID() {
        return this.f23714a;
    }

    @NotNull
    public final String getClientSecret() {
        return this.f23715b;
    }

    @NotNull
    public final String getRedirectUri() {
        return this.f23716c;
    }

    public int hashCode() {
        return (((this.f23714a.hashCode() * 31) + this.f23715b.hashCode()) * 31) + this.f23716c.hashCode();
    }

    @NotNull
    public String toString() {
        return "ServiceCredentials(clientID=" + this.f23714a + ", clientSecret=" + this.f23715b + ", redirectUri=" + this.f23716c + ")";
    }
}
