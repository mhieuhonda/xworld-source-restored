package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f4208a = new c0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f4209b = new long[0];

    @NotNull
    public static final p emptyLongSet() {
        return f4208a;
    }

    @NotNull
    public static final long[] getEmptyLongArray() {
        return f4209b;
    }

    public static final int hash(long j10) {
        int iA = a2.k.a(j10) * j0.MurmurHashC1;
        return iA ^ (iA << 16);
    }

    @NotNull
    public static final p longSetOf() {
        return f4208a;
    }

    @NotNull
    public static final c0 mutableLongSetOf() {
        return new c0(0, 1, null);
    }

    @NotNull
    public static final p longSetOf(long j10) {
        return mutableLongSetOf(j10);
    }

    @NotNull
    public static final c0 mutableLongSetOf(long j10) {
        c0 c0Var = new c0(1);
        c0Var.plusAssign(j10);
        return c0Var;
    }

    @NotNull
    public static final p longSetOf(long j10, long j11) {
        return mutableLongSetOf(j10, j11);
    }

    @NotNull
    public static final p longSetOf(long j10, long j11, long j12) {
        return mutableLongSetOf(j10, j11, j12);
    }

    @NotNull
    public static final c0 mutableLongSetOf(long j10, long j11) {
        c0 c0Var = new c0(2);
        c0Var.plusAssign(j10);
        c0Var.plusAssign(j11);
        return c0Var;
    }

    @NotNull
    public static final p longSetOf(@NotNull long... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        c0 c0Var = new c0(elements.length);
        c0Var.plusAssign(elements);
        return c0Var;
    }

    @NotNull
    public static final c0 mutableLongSetOf(long j10, long j11, long j12) {
        c0 c0Var = new c0(3);
        c0Var.plusAssign(j10);
        c0Var.plusAssign(j11);
        c0Var.plusAssign(j12);
        return c0Var;
    }

    @NotNull
    public static final c0 mutableLongSetOf(@NotNull long... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        c0 c0Var = new c0(elements.length);
        c0Var.plusAssign(elements);
        return c0Var;
    }
}
