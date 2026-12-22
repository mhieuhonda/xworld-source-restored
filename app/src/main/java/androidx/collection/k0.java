package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MutableScatterSet f4203a = new MutableScatterSet(0);

    @NotNull
    public static final <E> ScatterSet emptyScatterSet() {
        MutableScatterSet mutableScatterSet = f4203a;
        Intrinsics.checkNotNull(mutableScatterSet, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        return mutableScatterSet;
    }

    @NotNull
    public static final <E> MutableScatterSet mutableScatterSetOf() {
        return new MutableScatterSet(0, 1, null);
    }

    @NotNull
    public static final <E> ScatterSet scatterSetOf() {
        MutableScatterSet mutableScatterSet = f4203a;
        Intrinsics.checkNotNull(mutableScatterSet, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.scatterSetOf>");
        return mutableScatterSet;
    }

    @NotNull
    public static final <E> MutableScatterSet mutableScatterSetOf(E e10) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(1);
        mutableScatterSet.plusAssign(e10);
        return mutableScatterSet;
    }

    @NotNull
    public static final <E> ScatterSet scatterSetOf(E e10) {
        return mutableScatterSetOf(e10);
    }

    @NotNull
    public static final <E> ScatterSet scatterSetOf(E e10, E e11) {
        return mutableScatterSetOf(e10, e11);
    }

    @NotNull
    public static final <E> MutableScatterSet mutableScatterSetOf(E e10, E e11) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(2);
        mutableScatterSet.plusAssign(e10);
        mutableScatterSet.plusAssign(e11);
        return mutableScatterSet;
    }

    @NotNull
    public static final <E> ScatterSet scatterSetOf(E e10, E e11, E e12) {
        return mutableScatterSetOf(e10, e11, e12);
    }

    @NotNull
    public static final <E> ScatterSet scatterSetOf(@NotNull E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        MutableScatterSet mutableScatterSet = new MutableScatterSet(elements.length);
        mutableScatterSet.plusAssign((Object[]) elements);
        return mutableScatterSet;
    }

    @NotNull
    public static final <E> MutableScatterSet mutableScatterSetOf(E e10, E e11, E e12) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(3);
        mutableScatterSet.plusAssign(e10);
        mutableScatterSet.plusAssign(e11);
        mutableScatterSet.plusAssign(e12);
        return mutableScatterSet;
    }

    @NotNull
    public static final <E> MutableScatterSet mutableScatterSetOf(@NotNull E... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        MutableScatterSet mutableScatterSet = new MutableScatterSet(elements.length);
        mutableScatterSet.plusAssign((Object[]) elements);
        return mutableScatterSet;
    }
}
