package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f32471b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32473b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f32474c;

        public a() {
            this.f32472a = n0.this.f32470a.iterator();
        }

        private final void a() {
            if (this.f32472a.hasNext()) {
                Object next = this.f32472a.next();
                if (((Boolean) n0.this.f32471b.invoke(next)).booleanValue()) {
                    this.f32473b = 1;
                    this.f32474c = next;
                    return;
                }
            }
            this.f32473b = 0;
        }

        public final Iterator<Object> getIterator() {
            return this.f32472a;
        }

        public final Object getNextItem() {
            return this.f32474c;
        }

        public final int getNextState() {
            return this.f32473b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f32473b == -1) {
                a();
            }
            return this.f32473b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f32473b == -1) {
                a();
            }
            if (this.f32473b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f32474c;
            this.f32474c = null;
            this.f32473b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(Object obj) {
            this.f32474c = obj;
        }

        public final void setNextState(int i10) {
            this.f32473b = i10;
        }
    }

    public n0(@NotNull Sequence<Object> sequence, @NotNull Function1<Object, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f32470a = sequence;
        this.f32471b = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
