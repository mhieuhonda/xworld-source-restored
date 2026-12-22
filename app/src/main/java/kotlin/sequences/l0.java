package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 implements Sequence, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32458c;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32460b;

        public a() {
            this.f32459a = l0.this.f32456a.iterator();
        }

        private final void a() {
            while (this.f32460b < l0.this.f32457b && this.f32459a.hasNext()) {
                this.f32459a.next();
                this.f32460b++;
            }
        }

        public final Iterator<Object> getIterator() {
            return this.f32459a;
        }

        public final int getPosition() {
            return this.f32460b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f32460b < l0.this.f32458c && this.f32459a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (this.f32460b >= l0.this.f32458c) {
                throw new NoSuchElementException();
            }
            this.f32460b++;
            return this.f32459a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setPosition(int i10) {
            this.f32460b = i10;
        }
    }

    public l0(@NotNull Sequence<Object> sequence, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f32456a = sequence;
        this.f32457b = i10;
        this.f32458c = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i11).toString());
        }
        if (i11 >= i10) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i11 + " < " + i10).toString());
    }

    public final int a() {
        return this.f32458c - this.f32457b;
    }

    @Override // kotlin.sequences.e
    @NotNull
    public Sequence<Object> drop(int i10) {
        return i10 >= a() ? SequencesKt__SequencesKt.emptySequence() : new l0(this.f32456a, this.f32457b + i10, this.f32458c);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }

    @Override // kotlin.sequences.e
    @NotNull
    public Sequence<Object> take(int i10) {
        if (i10 >= a()) {
            return this;
        }
        Sequence sequence = this.f32456a;
        int i11 = this.f32457b;
        return new l0(sequence, i11, i10 + i11);
    }
}
