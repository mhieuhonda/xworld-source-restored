package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m implements l, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o4.e f5264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BoxScopeInstance f5266c;

    public /* synthetic */ m(o4.e eVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j10);
    }

    /* JADX INFO: renamed from: copy-0kLqBqw$default, reason: not valid java name */
    public static /* synthetic */ m m654copy0kLqBqw$default(m mVar, o4.e eVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = mVar.f5264a;
        }
        if ((i10 & 2) != 0) {
            j10 = mVar.f5265b;
        }
        return mVar.m656copy0kLqBqw(eVar, j10);
    }

    @Override // androidx.compose.foundation.layout.l, androidx.compose.foundation.layout.k
    @NotNull
    public androidx.compose.ui.m align(@NotNull androidx.compose.ui.m mVar, @NotNull androidx.compose.ui.c cVar) {
        return this.f5266c.align(mVar, cVar);
    }

    /* JADX INFO: renamed from: component2-msEJaDk, reason: not valid java name */
    public final long m655component2msEJaDk() {
        return this.f5265b;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-0kLqBqw, reason: not valid java name */
    public final m m656copy0kLqBqw(@NotNull o4.e eVar, long j10) {
        return new m(eVar, j10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f5264a, mVar.f5264a) && o4.b.m5576equalsimpl0(this.f5265b, mVar.f5265b);
    }

    @Override // androidx.compose.foundation.layout.l
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo649getConstraintsmsEJaDk() {
        return this.f5265b;
    }

    @Override // androidx.compose.foundation.layout.l
    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM */
    public float mo650getMaxHeightD9Ej5fM() {
        return o4.b.m5577getHasBoundedHeightimpl(mo649getConstraintsmsEJaDk()) ? this.f5264a.mo26toDpu2uoSUM(o4.b.m5581getMaxHeightimpl(mo649getConstraintsmsEJaDk())) : o4.i.Companion.m5621getInfinityD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.l
    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM */
    public float mo651getMaxWidthD9Ej5fM() {
        return o4.b.m5578getHasBoundedWidthimpl(mo649getConstraintsmsEJaDk()) ? this.f5264a.mo26toDpu2uoSUM(o4.b.m5582getMaxWidthimpl(mo649getConstraintsmsEJaDk())) : o4.i.Companion.m5621getInfinityD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.l
    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM */
    public float mo652getMinHeightD9Ej5fM() {
        return this.f5264a.mo26toDpu2uoSUM(o4.b.m5583getMinHeightimpl(mo649getConstraintsmsEJaDk()));
    }

    @Override // androidx.compose.foundation.layout.l
    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM */
    public float mo653getMinWidthD9Ej5fM() {
        return this.f5264a.mo26toDpu2uoSUM(o4.b.m5584getMinWidthimpl(mo649getConstraintsmsEJaDk()));
    }

    public int hashCode() {
        return (this.f5264a.hashCode() * 31) + o4.b.m5585hashCodeimpl(this.f5265b);
    }

    @Override // androidx.compose.foundation.layout.l, androidx.compose.foundation.layout.k
    @NotNull
    public androidx.compose.ui.m matchParentSize(@NotNull androidx.compose.ui.m mVar) {
        return this.f5266c.matchParentSize(mVar);
    }

    @NotNull
    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f5264a + ", constraints=" + ((Object) o4.b.m5587toStringimpl(this.f5265b)) + ')';
    }

    public m(o4.e eVar, long j10) {
        this.f5264a = eVar;
        this.f5265b = j10;
        this.f5266c = BoxScopeInstance.INSTANCE;
    }
}
