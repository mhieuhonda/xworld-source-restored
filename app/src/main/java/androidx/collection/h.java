package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f4194a = new x(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f4195b = new float[0];

    @NotNull
    public static final g emptyFloatSet() {
        return f4194a;
    }

    @NotNull
    public static final g floatSetOf() {
        return f4194a;
    }

    @NotNull
    public static final float[] getEmptyFloatArray() {
        return f4195b;
    }

    public static final int hash(float f10) {
        int iFloatToIntBits = Float.floatToIntBits(f10) * j0.MurmurHashC1;
        return iFloatToIntBits ^ (iFloatToIntBits << 16);
    }

    @NotNull
    public static final x mutableFloatSetOf() {
        return new x(0, 1, null);
    }

    @NotNull
    public static final g floatSetOf(float f10) {
        return mutableFloatSetOf(f10);
    }

    @NotNull
    public static final x mutableFloatSetOf(float f10) {
        x xVar = new x(1);
        xVar.plusAssign(f10);
        return xVar;
    }

    @NotNull
    public static final g floatSetOf(float f10, float f11) {
        return mutableFloatSetOf(f10, f11);
    }

    @NotNull
    public static final g floatSetOf(float f10, float f11, float f12) {
        return mutableFloatSetOf(f10, f11, f12);
    }

    @NotNull
    public static final x mutableFloatSetOf(float f10, float f11) {
        x xVar = new x(2);
        xVar.plusAssign(f10);
        xVar.plusAssign(f11);
        return xVar;
    }

    @NotNull
    public static final g floatSetOf(@NotNull float... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        x xVar = new x(elements.length);
        xVar.plusAssign(elements);
        return xVar;
    }

    @NotNull
    public static final x mutableFloatSetOf(float f10, float f11, float f12) {
        x xVar = new x(3);
        xVar.plusAssign(f10);
        xVar.plusAssign(f11);
        xVar.plusAssign(f12);
        return xVar;
    }

    @NotNull
    public static final x mutableFloatSetOf(@NotNull float... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        x xVar = new x(elements.length);
        xVar.plusAssign(elements);
        return xVar;
    }
}
