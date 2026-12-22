package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f32478b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32480b;

        public a() {
            this.f32479a = o0.this.f32477a.iterator();
        }

        public final int getIndex() {
            return this.f32480b;
        }

        public final Iterator<Object> getIterator() {
            return this.f32479a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32479a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            Function2 function2 = o0.this.f32478b;
            int i10 = this.f32480b;
            this.f32480b = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.f0.throwIndexOverflow();
            }
            return function2.invoke(Integer.valueOf(i10), this.f32479a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i10) {
            this.f32480b = i10;
        }
    }

    public o0(@NotNull Sequence<Object> sequence, @NotNull Function2<? super Integer, Object, Object> transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f32477a = sequence;
        this.f32478b = transformer;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
