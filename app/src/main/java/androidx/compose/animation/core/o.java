package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    @NotNull
    public static final j AnimationVector(float f10) {
        return new j(f10);
    }

    @NotNull
    public static final <T extends n> T copy(@NotNull T t10) {
        T t11 = (T) newInstance(t10);
        int size$animation_core_release = t11.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            t11.set$animation_core_release(i10, t10.get$animation_core_release(i10));
        }
        return t11;
    }

    public static final <T extends n> void copyFrom(@NotNull T t10, @NotNull T t11) {
        int size$animation_core_release = t10.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            t10.set$animation_core_release(i10, t11.get$animation_core_release(i10));
        }
    }

    @NotNull
    public static final <T extends n> T newInstance(@NotNull T t10) {
        T t11 = (T) t10.newVector$animation_core_release();
        Intrinsics.checkNotNull(t11, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t11;
    }

    @NotNull
    public static final k AnimationVector(float f10, float f11) {
        return new k(f10, f11);
    }

    @NotNull
    public static final l AnimationVector(float f10, float f11, float f12) {
        return new l(f10, f11, f12);
    }

    @NotNull
    public static final m AnimationVector(float f10, float f11, float f12, float f13) {
        return new m(f10, f11, f12, f13);
    }
}
