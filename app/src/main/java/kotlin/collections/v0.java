package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f30350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30351b;

    public v0(@NotNull Iterator<Object> iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f30350a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30350a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public final IndexedValue<Object> next() {
        int i10 = this.f30351b;
        this.f30351b = i10 + 1;
        if (i10 < 0) {
            f0.throwIndexOverflow();
        }
        return new IndexedValue<>(i10, this.f30350a.next());
    }
}
