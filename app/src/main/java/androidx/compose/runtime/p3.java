package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8128b;

    public p3(@NotNull Object obj, int i10) {
        this.f8127a = obj;
        this.f8128b = i10;
    }

    public static /* synthetic */ p3 copy$default(p3 p3Var, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = p3Var.f8127a;
        }
        if ((i11 & 2) != 0) {
            i10 = p3Var.f8128b;
        }
        return p3Var.copy(obj, i10);
    }

    @NotNull
    public final Object component1() {
        return this.f8127a;
    }

    public final int component2() {
        return this.f8128b;
    }

    @NotNull
    public final p3 copy(@NotNull Object obj, int i10) {
        return new p3(obj, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return Intrinsics.areEqual(this.f8127a, p3Var.f8127a) && this.f8128b == p3Var.f8128b;
    }

    public final int getIndex() {
        return this.f8128b;
    }

    @NotNull
    public final Object getParentIdentity() {
        return this.f8127a;
    }

    public int hashCode() {
        return (this.f8127a.hashCode() * 31) + this.f8128b;
    }

    @NotNull
    public String toString() {
        return "SourceInformationSlotTableGroupIdentity(parentIdentity=" + this.f8127a + ", index=" + this.f8128b + ')';
    }
}
