package t3;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Iterator, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f45901a = t.Companion.getEMPTY$runtime_release().getBuffer$runtime_release();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45903c;

    public final Object currentKey() {
        x3.a.m6811assert(hasNextKey());
        return this.f45901a[this.f45903c];
    }

    @NotNull
    public final t currentNode() {
        x3.a.m6811assert(hasNextNode());
        Object obj = this.f45901a[this.f45903c];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (t) obj;
    }

    @NotNull
    public final Object[] getBuffer() {
        return this.f45901a;
    }

    public final int getIndex() {
        return this.f45903c;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return hasNextKey();
    }

    public final boolean hasNextKey() {
        return this.f45903c < this.f45902b;
    }

    public final boolean hasNextNode() {
        x3.a.m6811assert(this.f45903c >= this.f45902b);
        return this.f45903c < this.f45901a.length;
    }

    public final void moveToNextKey() {
        x3.a.m6811assert(hasNextKey());
        this.f45903c += 2;
    }

    public final void moveToNextNode() {
        x3.a.m6811assert(hasNextNode());
        this.f45903c++;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void reset(@NotNull Object[] objArr, int i10, int i11) {
        this.f45901a = objArr;
        this.f45902b = i10;
        this.f45903c = i11;
    }

    public final void setIndex(int i10) {
        this.f45903c = i10;
    }

    public final void reset(@NotNull Object[] objArr, int i10) {
        reset(objArr, i10, 0);
    }
}
