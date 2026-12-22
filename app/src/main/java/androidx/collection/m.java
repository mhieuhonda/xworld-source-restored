package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f4204a = new a0(0);

    @NotNull
    public static final <V> l emptyIntObjectMap() {
        a0 a0Var = f4204a;
        Intrinsics.checkNotNull(a0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
        return a0Var;
    }

    @NotNull
    public static final <V> l intObjectMapOf() {
        a0 a0Var = f4204a;
        Intrinsics.checkNotNull(a0Var, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return a0Var;
    }

    @NotNull
    public static final <V> a0 mutableIntObjectMapOf() {
        return new a0(0, 1, null);
    }

    @NotNull
    public static final <V> l intObjectMapOf(int i10, V v10) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        return a0Var;
    }

    @NotNull
    public static final <V> a0 mutableIntObjectMapOf(int i10, V v10) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        return a0Var;
    }

    @NotNull
    public static final <V> l intObjectMapOf(int i10, V v10, int i11, V v11) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        return a0Var;
    }

    @NotNull
    public static final <V> a0 mutableIntObjectMapOf(int i10, V v10, int i11, V v11) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        return a0Var;
    }

    @NotNull
    public static final <V> l intObjectMapOf(int i10, V v10, int i11, V v11, int i12, V v12) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        a0Var.set(i12, v12);
        return a0Var;
    }

    @NotNull
    public static final <V> a0 mutableIntObjectMapOf(int i10, V v10, int i11, V v11, int i12, V v12) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        a0Var.set(i12, v12);
        return a0Var;
    }

    @NotNull
    public static final <V> l intObjectMapOf(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        a0Var.set(i12, v12);
        a0Var.set(i13, v13);
        return a0Var;
    }

    @NotNull
    public static final <V> a0 mutableIntObjectMapOf(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        a0Var.set(i12, v12);
        a0Var.set(i13, v13);
        return a0Var;
    }

    @NotNull
    public static final <V> l intObjectMapOf(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13, int i14, V v14) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        a0Var.set(i12, v12);
        a0Var.set(i13, v13);
        a0Var.set(i14, v14);
        return a0Var;
    }

    @NotNull
    public static final <V> a0 mutableIntObjectMapOf(int i10, V v10, int i11, V v11, int i12, V v12, int i13, V v13, int i14, V v14) {
        a0 a0Var = new a0(0, 1, null);
        a0Var.set(i10, v10);
        a0Var.set(i11, v11);
        a0Var.set(i12, v12);
        a0Var.set(i13, v13);
        a0Var.set(i14, v14);
        return a0Var;
    }
}
