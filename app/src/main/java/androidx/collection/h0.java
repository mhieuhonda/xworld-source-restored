package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f4196a = new e0(0);

    @NotNull
    public static final <K> g0 emptyObjectIntMap() {
        e0 e0Var = f4196a;
        Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        return e0Var;
    }

    @NotNull
    public static final <K> e0 mutableObjectIntMapOf() {
        return new e0(0, 1, null);
    }

    @NotNull
    public static final <K> g0 objectIntMap() {
        e0 e0Var = f4196a;
        Intrinsics.checkNotNull(e0Var, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.objectIntMap>");
        return e0Var;
    }

    @NotNull
    public static final <K> g0 objectIntMapOf(K k10, int i10) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        return e0Var;
    }

    @NotNull
    public static final <K> e0 mutableObjectIntMapOf(K k10, int i10) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        return e0Var;
    }

    @NotNull
    public static final <K> g0 objectIntMapOf(K k10, int i10, K k11, int i11) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        return e0Var;
    }

    @NotNull
    public static final <K> e0 mutableObjectIntMapOf(K k10, int i10, K k11, int i11) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        return e0Var;
    }

    @NotNull
    public static final <K> g0 objectIntMapOf(K k10, int i10, K k11, int i11, K k12, int i12) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        e0Var.set(k12, i12);
        return e0Var;
    }

    @NotNull
    public static final <K> e0 mutableObjectIntMapOf(K k10, int i10, K k11, int i11, K k12, int i12) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        e0Var.set(k12, i12);
        return e0Var;
    }

    @NotNull
    public static final <K> g0 objectIntMapOf(K k10, int i10, K k11, int i11, K k12, int i12, K k13, int i13) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        e0Var.set(k12, i12);
        e0Var.set(k13, i13);
        return e0Var;
    }

    @NotNull
    public static final <K> e0 mutableObjectIntMapOf(K k10, int i10, K k11, int i11, K k12, int i12, K k13, int i13) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        e0Var.set(k12, i12);
        e0Var.set(k13, i13);
        return e0Var;
    }

    @NotNull
    public static final <K> g0 objectIntMapOf(K k10, int i10, K k11, int i11, K k12, int i12, K k13, int i13, K k14, int i14) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        e0Var.set(k12, i12);
        e0Var.set(k13, i13);
        e0Var.set(k14, i14);
        return e0Var;
    }

    @NotNull
    public static final <K> e0 mutableObjectIntMapOf(K k10, int i10, K k11, int i11, K k12, int i12, K k13, int i13, K k14, int i14) {
        e0 e0Var = new e0(0, 1, null);
        e0Var.set(k10, i10);
        e0Var.set(k11, i11);
        e0Var.set(k12, i12);
        e0Var.set(k13, i13);
        e0Var.set(k14, i14);
        return e0Var;
    }
}
