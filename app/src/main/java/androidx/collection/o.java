package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f4206a = new b0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4207b = new int[0];

    @NotNull
    public static final n emptyIntSet() {
        return f4206a;
    }

    @NotNull
    public static final int[] getEmptyIntArray() {
        return f4207b;
    }

    public static final int hash(int i10) {
        int i11 = i10 * j0.MurmurHashC1;
        return i11 ^ (i11 << 16);
    }

    @NotNull
    public static final n intSetOf() {
        return f4206a;
    }

    @NotNull
    public static final b0 mutableIntSetOf() {
        return new b0(0, 1, null);
    }

    @NotNull
    public static final n intSetOf(int i10) {
        return mutableIntSetOf(i10);
    }

    @NotNull
    public static final b0 mutableIntSetOf(int i10) {
        b0 b0Var = new b0(1);
        b0Var.plusAssign(i10);
        return b0Var;
    }

    @NotNull
    public static final n intSetOf(int i10, int i11) {
        return mutableIntSetOf(i10, i11);
    }

    @NotNull
    public static final n intSetOf(int i10, int i11, int i12) {
        return mutableIntSetOf(i10, i11, i12);
    }

    @NotNull
    public static final b0 mutableIntSetOf(int i10, int i11) {
        b0 b0Var = new b0(2);
        b0Var.plusAssign(i10);
        b0Var.plusAssign(i11);
        return b0Var;
    }

    @NotNull
    public static final n intSetOf(@NotNull int... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        b0 b0Var = new b0(elements.length);
        b0Var.plusAssign(elements);
        return b0Var;
    }

    @NotNull
    public static final b0 mutableIntSetOf(int i10, int i11, int i12) {
        b0 b0Var = new b0(3);
        b0Var.plusAssign(i10);
        b0Var.plusAssign(i11);
        b0Var.plusAssign(i12);
        return b0Var;
    }

    @NotNull
    public static final b0 mutableIntSetOf(@NotNull int... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        b0 b0Var = new b0(elements.length);
        b0Var.plusAssign(elements);
        return b0Var;
    }
}
