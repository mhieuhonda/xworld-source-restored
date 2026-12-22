package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f4186a = new v(0);

    @NotNull
    public static final e emptyFloatList() {
        return f4186a;
    }

    @NotNull
    public static final e floatListOf() {
        return f4186a;
    }

    @NotNull
    public static final v mutableFloatListOf() {
        return new v(0, 1, null);
    }

    @NotNull
    public static final e floatListOf(float f10) {
        return mutableFloatListOf(f10);
    }

    @NotNull
    public static final v mutableFloatListOf(float f10) {
        v vVar = new v(1);
        vVar.add(f10);
        return vVar;
    }

    @NotNull
    public static final e floatListOf(float f10, float f11) {
        return mutableFloatListOf(f10, f11);
    }

    @NotNull
    public static final e floatListOf(float f10, float f11, float f12) {
        return mutableFloatListOf(f10, f11, f12);
    }

    @NotNull
    public static final v mutableFloatListOf(float f10, float f11) {
        v vVar = new v(2);
        vVar.add(f10);
        vVar.add(f11);
        return vVar;
    }

    @NotNull
    public static final e floatListOf(@NotNull float... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        v vVar = new v(elements.length);
        vVar.plusAssign(elements);
        return vVar;
    }

    @NotNull
    public static final v mutableFloatListOf(float f10, float f11, float f12) {
        v vVar = new v(3);
        vVar.add(f10);
        vVar.add(f11);
        vVar.add(f12);
        return vVar;
    }

    @NotNull
    public static final v mutableFloatListOf(@NotNull float... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        v vVar = new v(elements.length);
        vVar.plusAssign(elements);
        return vVar;
    }
}
