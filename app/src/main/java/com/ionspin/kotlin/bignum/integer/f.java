package com.ionspin.kotlin.bignum.integer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f19487d;

    public f(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f19484a = obj;
        this.f19485b = obj2;
        this.f19486c = obj3;
        this.f19487d = obj4;
    }

    public static /* synthetic */ f copy$default(f fVar, Object obj, Object obj2, Object obj3, Object obj4, int i10, Object obj5) {
        if ((i10 & 1) != 0) {
            obj = fVar.f19484a;
        }
        if ((i10 & 2) != 0) {
            obj2 = fVar.f19485b;
        }
        if ((i10 & 4) != 0) {
            obj3 = fVar.f19486c;
        }
        if ((i10 & 8) != 0) {
            obj4 = fVar.f19487d;
        }
        return fVar.copy(obj, obj2, obj3, obj4);
    }

    public final Object component1() {
        return this.f19484a;
    }

    public final Object component2() {
        return this.f19485b;
    }

    public final Object component3() {
        return this.f19486c;
    }

    public final Object component4() {
        return this.f19487d;
    }

    @NotNull
    public final f copy(Object obj, Object obj2, Object obj3, Object obj4) {
        return new f(obj, obj2, obj3, obj4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f19484a, fVar.f19484a) && Intrinsics.areEqual(this.f19485b, fVar.f19485b) && Intrinsics.areEqual(this.f19486c, fVar.f19486c) && Intrinsics.areEqual(this.f19487d, fVar.f19487d);
    }

    public final Object getA() {
        return this.f19484a;
    }

    public final Object getB() {
        return this.f19485b;
    }

    public final Object getC() {
        return this.f19486c;
    }

    public final Object getD() {
        return this.f19487d;
    }

    public int hashCode() {
        Object obj = this.f19484a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f19485b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f19486c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f19487d;
        return iHashCode3 + (obj4 != null ? obj4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Quadruple(a=" + this.f19484a + ", b=" + this.f19485b + ", c=" + this.f19486c + ", d=" + this.f19487d + ')';
    }
}
