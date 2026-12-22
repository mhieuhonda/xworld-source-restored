package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f32483b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32484a;

        public a() {
            this.f32484a = p0.this.f32482a.iterator();
        }

        public final Iterator<Object> getIterator() {
            return this.f32484a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32484a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return p0.this.f32483b.invoke(this.f32484a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public p0(@NotNull Sequence<Object> sequence, @NotNull Function1<Object, Object> transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f32482a = sequence;
        this.f32483b = transformer;
    }

    @NotNull
    public final <E> Sequence<E> flatten$kotlin_stdlib(@NotNull Function1<Object, ? extends Iterator<? extends E>> iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return new i(this.f32482a, this.f32483b, iterator);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
