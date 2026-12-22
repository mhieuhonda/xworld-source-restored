package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m3.a f7421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m3.a f7422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3.a f7423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m3.a f7424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m3.a f7425e;

    public e3() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ e3 copy$default(e3 e3Var, m3.a aVar, m3.a aVar2, m3.a aVar3, m3.a aVar4, m3.a aVar5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = e3Var.f7421a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = e3Var.f7422b;
        }
        if ((i10 & 4) != 0) {
            aVar3 = e3Var.f7423c;
        }
        if ((i10 & 8) != 0) {
            aVar4 = e3Var.f7424d;
        }
        if ((i10 & 16) != 0) {
            aVar5 = e3Var.f7425e;
        }
        m3.a aVar6 = aVar5;
        m3.a aVar7 = aVar3;
        return e3Var.copy(aVar, aVar2, aVar7, aVar4, aVar6);
    }

    @NotNull
    public final e3 copy(@NotNull m3.a aVar, @NotNull m3.a aVar2, @NotNull m3.a aVar3, @NotNull m3.a aVar4, @NotNull m3.a aVar5) {
        return new e3(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return Intrinsics.areEqual(this.f7421a, e3Var.f7421a) && Intrinsics.areEqual(this.f7422b, e3Var.f7422b) && Intrinsics.areEqual(this.f7423c, e3Var.f7423c) && Intrinsics.areEqual(this.f7424d, e3Var.f7424d) && Intrinsics.areEqual(this.f7425e, e3Var.f7425e);
    }

    @NotNull
    public final m3.a getExtraLarge() {
        return this.f7425e;
    }

    @NotNull
    public final m3.a getExtraSmall() {
        return this.f7421a;
    }

    @NotNull
    public final m3.a getLarge() {
        return this.f7424d;
    }

    @NotNull
    public final m3.a getMedium() {
        return this.f7423c;
    }

    @NotNull
    public final m3.a getSmall() {
        return this.f7422b;
    }

    public int hashCode() {
        return (((((((this.f7421a.hashCode() * 31) + this.f7422b.hashCode()) * 31) + this.f7423c.hashCode()) * 31) + this.f7424d.hashCode()) * 31) + this.f7425e.hashCode();
    }

    @NotNull
    public String toString() {
        return "Shapes(extraSmall=" + this.f7421a + ", small=" + this.f7422b + ", medium=" + this.f7423c + ", large=" + this.f7424d + ", extraLarge=" + this.f7425e + ')';
    }

    public e3(@NotNull m3.a aVar, @NotNull m3.a aVar2, @NotNull m3.a aVar3, @NotNull m3.a aVar4, @NotNull m3.a aVar5) {
        this.f7421a = aVar;
        this.f7422b = aVar2;
        this.f7423c = aVar3;
        this.f7424d = aVar4;
        this.f7425e = aVar5;
    }

    public /* synthetic */ e3(m3.a aVar, m3.a aVar2, m3.a aVar3, m3.a aVar4, m3.a aVar5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? d3.INSTANCE.getExtraSmall() : aVar, (i10 & 2) != 0 ? d3.INSTANCE.getSmall() : aVar2, (i10 & 4) != 0 ? d3.INSTANCE.getMedium() : aVar3, (i10 & 8) != 0 ? d3.INSTANCE.getLarge() : aVar4, (i10 & 16) != 0 ? d3.INSTANCE.getExtraLarge() : aVar5);
    }
}
