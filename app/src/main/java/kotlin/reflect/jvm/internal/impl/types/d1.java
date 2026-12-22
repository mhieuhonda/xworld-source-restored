package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d1 implements c1 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return isStarProjection() == c1Var.isStarProjection() && getProjectionKind() == c1Var.getProjectionKind() && getType().equals(c1Var.getType());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.c1
    @NotNull
    public abstract /* synthetic */ Variance getProjectionKind();

    @Override // kotlin.reflect.jvm.internal.impl.types.c1
    @NotNull
    public abstract /* synthetic */ d0 getType();

    public int hashCode() {
        int iHashCode = getProjectionKind().hashCode();
        if (i1.noExpectedType(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (isStarProjection() ? 17 : getType().hashCode());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.c1
    public abstract /* synthetic */ boolean isStarProjection();

    @Override // kotlin.reflect.jvm.internal.impl.types.c1
    @NotNull
    public abstract /* synthetic */ c1 refine(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar);

    public String toString() {
        if (isStarProjection()) {
            return Marker.ANY_MARKER;
        }
        if (getProjectionKind() == Variance.INVARIANT) {
            return getType().toString();
        }
        return getProjectionKind() + " " + getType();
    }
}
