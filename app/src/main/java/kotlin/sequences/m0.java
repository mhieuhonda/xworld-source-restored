package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements Sequence, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32467b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator f32469b;

        public a(m0 m0Var) {
            this.f32468a = m0Var.f32467b;
            this.f32469b = m0Var.f32466a.iterator();
        }

        public final Iterator<Object> getIterator() {
            return this.f32469b;
        }

        public final int getLeft() {
            return this.f32468a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32468a > 0 && this.f32469b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f32468a;
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            this.f32468a = i10 - 1;
            return this.f32469b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setLeft(int i10) {
            this.f32468a = i10;
        }
    }

    public m0(@NotNull Sequence<Object> sequence, int i10) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f32466a = sequence;
        this.f32467b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + he.e.EXTENSION_SEPARATOR).toString());
    }

    @Override // kotlin.sequences.e
    @NotNull
    public Sequence<Object> drop(int i10) {
        int i11 = this.f32467b;
        return i10 >= i11 ? SequencesKt__SequencesKt.emptySequence() : new l0(this.f32466a, i10, i11);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a(this);
    }

    @Override // kotlin.sequences.e
    @NotNull
    public Sequence<Object> take(int i10) {
        return i10 >= this.f32467b ? this : new m0(this.f32466a, i10);
    }
}
