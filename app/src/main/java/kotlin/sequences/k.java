package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32446a;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32448b;

        public a(k kVar) {
            this.f32447a = kVar.f32446a.iterator();
        }

        public final int getIndex() {
            return this.f32448b;
        }

        public final Iterator<Object> getIterator() {
            return this.f32447a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32447a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i10) {
            this.f32448b = i10;
        }

        @Override // java.util.Iterator
        public IndexedValue<Object> next() {
            int i10 = this.f32448b;
            this.f32448b = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.f0.throwIndexOverflow();
            }
            return new IndexedValue<>(i10, this.f32447a.next());
        }
    }

    public k(@NotNull Sequence<Object> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f32446a = sequence;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<IndexedValue<Object>> iterator() {
        return new a(this);
    }
}
