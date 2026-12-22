package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Sequence, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32412b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32414b;

        public a(d dVar) {
            this.f32413a = dVar.f32411a.iterator();
            this.f32414b = dVar.f32412b;
        }

        private final void a() {
            while (this.f32414b > 0 && this.f32413a.hasNext()) {
                this.f32413a.next();
                this.f32414b--;
            }
        }

        public final Iterator<Object> getIterator() {
            return this.f32413a;
        }

        public final int getLeft() {
            return this.f32414b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f32413a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f32413a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setLeft(int i10) {
            this.f32414b = i10;
        }
    }

    public d(@NotNull Sequence<Object> sequence, int i10) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f32411a = sequence;
        this.f32412b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + he.e.EXTENSION_SEPARATOR).toString());
    }

    @Override // kotlin.sequences.e
    @NotNull
    public Sequence<Object> drop(int i10) {
        int i11 = this.f32412b + i10;
        return i11 < 0 ? new d(this, i10) : new d(this.f32411a, i11);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a(this);
    }

    @Override // kotlin.sequences.e
    @NotNull
    public Sequence<Object> take(int i10) {
        int i11 = this.f32412b;
        int i12 = i11 + i10;
        return i12 < 0 ? new m0(this, i10) : new l0(this.f32411a, i11, i12);
    }
}
