package com.ionspin.kotlin.bignum.integer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f19491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f19492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f19493f;

    public g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f19488a = obj;
        this.f19489b = obj2;
        this.f19490c = obj3;
        this.f19491d = obj4;
        this.f19492e = obj5;
        this.f19493f = obj6;
    }

    public static /* synthetic */ g copy$default(g gVar, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i10, Object obj7) {
        if ((i10 & 1) != 0) {
            obj = gVar.f19488a;
        }
        if ((i10 & 2) != 0) {
            obj2 = gVar.f19489b;
        }
        if ((i10 & 4) != 0) {
            obj3 = gVar.f19490c;
        }
        if ((i10 & 8) != 0) {
            obj4 = gVar.f19491d;
        }
        if ((i10 & 16) != 0) {
            obj5 = gVar.f19492e;
        }
        if ((i10 & 32) != 0) {
            obj6 = gVar.f19493f;
        }
        Object obj8 = obj5;
        Object obj9 = obj6;
        return gVar.copy(obj, obj2, obj3, obj4, obj8, obj9);
    }

    public final Object component1() {
        return this.f19488a;
    }

    public final Object component2() {
        return this.f19489b;
    }

    public final Object component3() {
        return this.f19490c;
    }

    public final Object component4() {
        return this.f19491d;
    }

    public final Object component5() {
        return this.f19492e;
    }

    public final Object component6() {
        return this.f19493f;
    }

    @NotNull
    public final g copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return new g(obj, obj2, obj3, obj4, obj5, obj6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f19488a, gVar.f19488a) && Intrinsics.areEqual(this.f19489b, gVar.f19489b) && Intrinsics.areEqual(this.f19490c, gVar.f19490c) && Intrinsics.areEqual(this.f19491d, gVar.f19491d) && Intrinsics.areEqual(this.f19492e, gVar.f19492e) && Intrinsics.areEqual(this.f19493f, gVar.f19493f);
    }

    public final Object getA() {
        return this.f19488a;
    }

    public final Object getB() {
        return this.f19489b;
    }

    public final Object getC() {
        return this.f19490c;
    }

    public final Object getD() {
        return this.f19491d;
    }

    public final Object getE() {
        return this.f19492e;
    }

    public final Object getF() {
        return this.f19493f;
    }

    public int hashCode() {
        Object obj = this.f19488a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f19489b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f19490c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f19491d;
        int iHashCode4 = (iHashCode3 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.f19492e;
        int iHashCode5 = (iHashCode4 + (obj5 == null ? 0 : obj5.hashCode())) * 31;
        Object obj6 = this.f19493f;
        return iHashCode5 + (obj6 != null ? obj6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Sextuple(a=" + this.f19488a + ", b=" + this.f19489b + ", c=" + this.f19490c + ", d=" + this.f19491d + ", e=" + this.f19492e + ", f=" + this.f19493f + ')';
    }
}
