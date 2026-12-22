package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f8042a = e.Companion.getEMPTY$runtime_release().getBuffer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8043b;

    public static /* synthetic */ void reset$default(f fVar, Object[] objArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        fVar.reset(objArr, i10);
    }

    public final Object currentElement() {
        x3.a.m6811assert(hasNextElement());
        return this.f8042a[this.f8043b];
    }

    @NotNull
    public final e currentNode() {
        x3.a.m6811assert(hasNextNode());
        Object obj = this.f8042a[this.f8043b];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator>");
        return (e) obj;
    }

    public final boolean hasNextCell() {
        return this.f8043b < this.f8042a.length;
    }

    public final boolean hasNextElement() {
        return hasNextCell() && !(this.f8042a[this.f8043b] instanceof e);
    }

    public final boolean hasNextNode() {
        return hasNextCell() && (this.f8042a[this.f8043b] instanceof e);
    }

    public final void moveToNextCell() {
        x3.a.m6811assert(hasNextCell());
        this.f8043b++;
    }

    public final Object nextElement() {
        x3.a.m6811assert(hasNextElement());
        Object[] objArr = this.f8042a;
        int i10 = this.f8043b;
        this.f8043b = i10 + 1;
        return objArr[i10];
    }

    public final void reset(@NotNull Object[] objArr, int i10) {
        this.f8042a = objArr;
        this.f8043b = i10;
    }
}
