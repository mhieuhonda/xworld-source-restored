package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sequence f32451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f32452c;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator f32454b;

        public a() {
            this.f32453a = l.this.f32450a.iterator();
            this.f32454b = l.this.f32451b.iterator();
        }

        public final Iterator<Object> getIterator1() {
            return this.f32453a;
        }

        public final Iterator<Object> getIterator2() {
            return this.f32454b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32453a.hasNext() && this.f32454b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return l.this.f32452c.invoke(this.f32453a.next(), this.f32454b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public l(@NotNull Sequence<Object> sequence1, @NotNull Sequence<Object> sequence2, @NotNull Function2<Object, Object, Object> transform) {
        Intrinsics.checkNotNullParameter(sequence1, "sequence1");
        Intrinsics.checkNotNullParameter(sequence2, "sequence2");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.f32450a = sequence1;
        this.f32451b = sequence2;
        this.f32452c = transform;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
