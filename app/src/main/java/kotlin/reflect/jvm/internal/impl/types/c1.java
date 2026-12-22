package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c1 extends uc.k {
    @NotNull
    Variance getProjectionKind();

    @NotNull
    d0 getType();

    boolean isStarProjection();

    @NotNull
    c1 refine(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar);
}
