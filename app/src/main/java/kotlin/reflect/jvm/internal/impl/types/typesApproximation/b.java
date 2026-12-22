package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f32306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f32307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f32308c;

    public b(@NotNull x0 typeParameter, @NotNull d0 inProjection, @NotNull d0 outProjection) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(inProjection, "inProjection");
        Intrinsics.checkNotNullParameter(outProjection, "outProjection");
        this.f32306a = typeParameter;
        this.f32307b = inProjection;
        this.f32308c = outProjection;
    }

    @NotNull
    public final d0 getInProjection() {
        return this.f32307b;
    }

    @NotNull
    public final d0 getOutProjection() {
        return this.f32308c;
    }

    @NotNull
    public final x0 getTypeParameter() {
        return this.f32306a;
    }

    public final boolean isConsistent() {
        return e.DEFAULT.isSubtypeOf(this.f32307b, this.f32308c);
    }
}
