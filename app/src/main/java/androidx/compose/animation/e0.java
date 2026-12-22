package androidx.compose.animation;

import androidx.compose.ui.node.s0;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f4558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f4559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ChangeSize f4560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f4561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f4563f;

    public e0() {
        this(null, null, null, null, false, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e0 copy$default(e0 e0Var, p pVar, a0 a0Var, ChangeSize changeSize, w wVar, boolean z10, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pVar = e0Var.f4558a;
        }
        if ((i10 & 2) != 0) {
            a0Var = e0Var.f4559b;
        }
        if ((i10 & 4) != 0) {
            changeSize = e0Var.f4560c;
        }
        if ((i10 & 8) != 0) {
            wVar = e0Var.f4561d;
        }
        if ((i10 & 16) != 0) {
            z10 = e0Var.f4562e;
        }
        if ((i10 & 32) != 0) {
            map = e0Var.f4563f;
        }
        boolean z11 = z10;
        Map map2 = map;
        return e0Var.copy(pVar, a0Var, changeSize, wVar, z11, map2);
    }

    public final p component1() {
        return this.f4558a;
    }

    public final a0 component2() {
        return this.f4559b;
    }

    public final ChangeSize component3() {
        return this.f4560c;
    }

    public final w component4() {
        return this.f4561d;
    }

    public final boolean component5() {
        return this.f4562e;
    }

    @NotNull
    public final Map<Object, s0> component6() {
        return this.f4563f;
    }

    @NotNull
    public final e0 copy(p pVar, a0 a0Var, ChangeSize changeSize, w wVar, boolean z10, @NotNull Map<Object, ? extends s0> map) {
        return new e0(pVar, a0Var, changeSize, wVar, z10, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.areEqual(this.f4558a, e0Var.f4558a) && Intrinsics.areEqual(this.f4559b, e0Var.f4559b) && Intrinsics.areEqual(this.f4560c, e0Var.f4560c) && Intrinsics.areEqual(this.f4561d, e0Var.f4561d) && this.f4562e == e0Var.f4562e && Intrinsics.areEqual(this.f4563f, e0Var.f4563f);
    }

    public final ChangeSize getChangeSize() {
        return this.f4560c;
    }

    @NotNull
    public final Map<Object, s0> getEffectsMap() {
        return this.f4563f;
    }

    public final p getFade() {
        return this.f4558a;
    }

    public final boolean getHold() {
        return this.f4562e;
    }

    public final w getScale() {
        return this.f4561d;
    }

    public final a0 getSlide() {
        return this.f4559b;
    }

    public int hashCode() {
        p pVar = this.f4558a;
        int iHashCode = (pVar == null ? 0 : pVar.hashCode()) * 31;
        a0 a0Var = this.f4559b;
        int iHashCode2 = (iHashCode + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        ChangeSize changeSize = this.f4560c;
        int iHashCode3 = (iHashCode2 + (changeSize == null ? 0 : changeSize.hashCode())) * 31;
        w wVar = this.f4561d;
        return ((((iHashCode3 + (wVar != null ? wVar.hashCode() : 0)) * 31) + f.a(this.f4562e)) * 31) + this.f4563f.hashCode();
    }

    @NotNull
    public String toString() {
        return "TransitionData(fade=" + this.f4558a + ", slide=" + this.f4559b + ", changeSize=" + this.f4560c + ", scale=" + this.f4561d + ", hold=" + this.f4562e + ", effectsMap=" + this.f4563f + ')';
    }

    public e0(p pVar, a0 a0Var, ChangeSize changeSize, w wVar, boolean z10, @NotNull Map<Object, ? extends s0> map) {
        this.f4558a = pVar;
        this.f4559b = a0Var;
        this.f4560c = changeSize;
        this.f4561d = wVar;
        this.f4562e = z10;
        this.f4563f = map;
    }

    public /* synthetic */ e0(p pVar, a0 a0Var, ChangeSize changeSize, w wVar, boolean z10, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : pVar, (i10 & 2) != 0 ? null : a0Var, (i10 & 4) != 0 ? null : changeSize, (i10 & 8) != 0 ? null : wVar, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? c1.emptyMap() : map);
    }
}
