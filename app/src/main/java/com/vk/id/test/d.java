package com.vk.id.test;

import com.vk.id.VKIDUser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final VKIDUser f23783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23786g;

    public d() {
        this(null, null, false, null, false, false, false, 127, null);
    }

    public static /* synthetic */ d copy$default(d dVar, String str, String str2, boolean z10, VKIDUser vKIDUser, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f23780a;
        }
        if ((i10 & 2) != 0) {
            str2 = dVar.f23781b;
        }
        if ((i10 & 4) != 0) {
            z10 = dVar.f23782c;
        }
        if ((i10 & 8) != 0) {
            vKIDUser = dVar.f23783d;
        }
        if ((i10 & 16) != 0) {
            z11 = dVar.f23784e;
        }
        if ((i10 & 32) != 0) {
            z12 = dVar.f23785f;
        }
        if ((i10 & 64) != 0) {
            z13 = dVar.f23786g;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        boolean z16 = z11;
        boolean z17 = z10;
        return dVar.copy(str, str2, z17, vKIDUser, z16, z14, z15);
    }

    public final String component1() {
        return this.f23780a;
    }

    public final String component2() {
        return this.f23781b;
    }

    public final boolean component3() {
        return this.f23782c;
    }

    public final VKIDUser component4() {
        return this.f23783d;
    }

    public final boolean component5() {
        return this.f23784e;
    }

    public final boolean component6() {
        return this.f23785f;
    }

    public final boolean component7() {
        return this.f23786g;
    }

    @NotNull
    public final d copy(String str, String str2, boolean z10, VKIDUser vKIDUser, boolean z11, boolean z12, boolean z13) {
        return new d(str, str2, z10, vKIDUser, z11, z12, z13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f23780a, dVar.f23780a) && Intrinsics.areEqual(this.f23781b, dVar.f23781b) && this.f23782c == dVar.f23782c && Intrinsics.areEqual(this.f23783d, dVar.f23783d) && this.f23784e == dVar.f23784e && this.f23785f == dVar.f23785f && this.f23786g == dVar.f23786g;
    }

    public final boolean getNotifyFailedRedirectActivity() {
        return this.f23785f;
    }

    public final boolean getNotifyNoBrowserAvailable() {
        return this.f23784e;
    }

    public final boolean getOverrideOAuthToNull() {
        return this.f23782c;
    }

    public final String getOverrideState() {
        return this.f23781b;
    }

    public final String getOverrideUuid() {
        return this.f23780a;
    }

    public final boolean getRequireUnsetUseAuthProviderIfPossible() {
        return this.f23786g;
    }

    public final VKIDUser getUser() {
        return this.f23783d;
    }

    public int hashCode() {
        String str = this.f23780a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f23781b;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + androidx.compose.animation.f.a(this.f23782c)) * 31;
        VKIDUser vKIDUser = this.f23783d;
        return ((((((iHashCode2 + (vKIDUser != null ? vKIDUser.hashCode() : 0)) * 31) + androidx.compose.animation.f.a(this.f23784e)) * 31) + androidx.compose.animation.f.a(this.f23785f)) * 31) + androidx.compose.animation.f.a(this.f23786g);
    }

    @NotNull
    public String toString() {
        return "MockAuthProviderConfig(overrideUuid=" + this.f23780a + ", overrideState=" + this.f23781b + ", overrideOAuthToNull=" + this.f23782c + ", user=" + this.f23783d + ", notifyNoBrowserAvailable=" + this.f23784e + ", notifyFailedRedirectActivity=" + this.f23785f + ", requireUnsetUseAuthProviderIfPossible=" + this.f23786g + ")";
    }

    public d(String str, String str2, boolean z10, VKIDUser vKIDUser, boolean z11, boolean z12, boolean z13) {
        this.f23780a = str;
        this.f23781b = str2;
        this.f23782c = z10;
        this.f23783d = vKIDUser;
        this.f23784e = z11;
        this.f23785f = z12;
        this.f23786g = z13;
    }

    public /* synthetic */ d(String str, String str2, boolean z10, VKIDUser vKIDUser, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : vKIDUser, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? false : z12, (i10 & 64) != 0 ? false : z13);
    }
}
