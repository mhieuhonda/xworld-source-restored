package com.tiktok.open.sdk.share;

import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends ba.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f23497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f23499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23500f;

    public /* synthetic */ a(String str, int i10, Integer num, String str2, Bundle bundle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, num, str2, (i11 & 16) != 0 ? null : bundle);
    }

    public static /* synthetic */ a copy$default(a aVar, String str, int i10, Integer num, String str2, Bundle bundle, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aVar.f23495a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.getErrorCode();
        }
        if ((i11 & 4) != 0) {
            num = aVar.f23497c;
        }
        if ((i11 & 8) != 0) {
            str2 = aVar.getErrorMsg();
        }
        if ((i11 & 16) != 0) {
            bundle = aVar.getExtras();
        }
        Bundle bundle2 = bundle;
        Integer num2 = num;
        return aVar.copy(str, i10, num2, str2, bundle2);
    }

    public final String component1() {
        return this.f23495a;
    }

    public final int component2() {
        return getErrorCode();
    }

    public final Integer component3() {
        return this.f23497c;
    }

    public final String component4() {
        return getErrorMsg();
    }

    public final Bundle component5() {
        return getExtras();
    }

    @NotNull
    public final a copy(String str, int i10, Integer num, String str2, Bundle bundle) {
        return new a(str, i10, num, str2, bundle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f23495a, aVar.f23495a) && getErrorCode() == aVar.getErrorCode() && Intrinsics.areEqual(this.f23497c, aVar.f23497c) && Intrinsics.areEqual(getErrorMsg(), aVar.getErrorMsg()) && Intrinsics.areEqual(getExtras(), aVar.getExtras());
    }

    @Override // ba.a
    public int getErrorCode() {
        return this.f23496b;
    }

    @Override // ba.a
    public String getErrorMsg() {
        return this.f23498d;
    }

    @Override // ba.a
    public Bundle getExtras() {
        return this.f23499e;
    }

    public final String getState() {
        return this.f23495a;
    }

    public final Integer getSubErrorCode() {
        return this.f23497c;
    }

    @Override // ba.a
    public int getType() {
        return this.f23500f;
    }

    public int hashCode() {
        String str = this.f23495a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + getErrorCode()) * 31;
        Integer num = this.f23497c;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (getErrorMsg() == null ? 0 : getErrorMsg().hashCode())) * 31) + (getExtras() != null ? getExtras().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShareResponse(state=" + ((Object) this.f23495a) + ", errorCode=" + getErrorCode() + ", subErrorCode=" + this.f23497c + ", errorMsg=" + ((Object) getErrorMsg()) + ", extras=" + getExtras() + ')';
    }

    public a(String str, int i10, Integer num, String str2, Bundle bundle) {
        this.f23495a = str;
        this.f23496b = i10;
        this.f23497c = num;
        this.f23498d = str2;
        this.f23499e = bundle;
        this.f23500f = 4;
    }
}
