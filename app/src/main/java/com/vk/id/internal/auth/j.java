package com.vk.id.internal.auth;

import a2.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23722f;

    public j(@NotNull String accessToken, long j10, long j11, @NotNull String email, @NotNull String phone, @NotNull String phoneAccessKey) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(phoneAccessKey, "phoneAccessKey");
        this.f23717a = accessToken;
        this.f23718b = j10;
        this.f23719c = j11;
        this.f23720d = email;
        this.f23721e = phone;
        this.f23722f = phoneAccessKey;
    }

    public static /* synthetic */ j copy$default(j jVar, String str, long j10, long j11, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jVar.f23717a;
        }
        if ((i10 & 2) != 0) {
            j10 = jVar.f23718b;
        }
        if ((i10 & 4) != 0) {
            j11 = jVar.f23719c;
        }
        if ((i10 & 8) != 0) {
            str2 = jVar.f23720d;
        }
        if ((i10 & 16) != 0) {
            str3 = jVar.f23721e;
        }
        if ((i10 & 32) != 0) {
            str4 = jVar.f23722f;
        }
        String str5 = str4;
        String str6 = str2;
        long j12 = j11;
        return jVar.copy(str, j10, j12, str6, str3, str5);
    }

    @NotNull
    public final String component1() {
        return this.f23717a;
    }

    public final long component2() {
        return this.f23718b;
    }

    public final long component3() {
        return this.f23719c;
    }

    @NotNull
    public final String component4() {
        return this.f23720d;
    }

    @NotNull
    public final String component5() {
        return this.f23721e;
    }

    @NotNull
    public final String component6() {
        return this.f23722f;
    }

    @NotNull
    public final j copy(@NotNull String accessToken, long j10, long j11, @NotNull String email, @NotNull String phone, @NotNull String phoneAccessKey) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(phoneAccessKey, "phoneAccessKey");
        return new j(accessToken, j10, j11, email, phone, phoneAccessKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f23717a, jVar.f23717a) && this.f23718b == jVar.f23718b && this.f23719c == jVar.f23719c && Intrinsics.areEqual(this.f23720d, jVar.f23720d) && Intrinsics.areEqual(this.f23721e, jVar.f23721e) && Intrinsics.areEqual(this.f23722f, jVar.f23722f);
    }

    @NotNull
    public final String getAccessToken() {
        return this.f23717a;
    }

    @NotNull
    public final String getEmail() {
        return this.f23720d;
    }

    public final long getExpiresIn() {
        return this.f23718b;
    }

    @NotNull
    public final String getPhone() {
        return this.f23721e;
    }

    @NotNull
    public final String getPhoneAccessKey() {
        return this.f23722f;
    }

    public final long getUserId() {
        return this.f23719c;
    }

    public int hashCode() {
        return (((((((((this.f23717a.hashCode() * 31) + k.a(this.f23718b)) * 31) + k.a(this.f23719c)) * 31) + this.f23720d.hashCode()) * 31) + this.f23721e.hashCode()) * 31) + this.f23722f.hashCode();
    }

    @NotNull
    public String toString() {
        return "VKIDTokenPayload(accessToken=" + this.f23717a + ", expiresIn=" + this.f23718b + ", userId=" + this.f23719c + ", email=" + this.f23720d + ", phone=" + this.f23721e + ", phoneAccessKey=" + this.f23722f + ")";
    }
}
