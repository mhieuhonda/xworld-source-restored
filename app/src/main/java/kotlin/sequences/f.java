package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f32417b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32419b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f32420c;

        public a() {
            this.f32418a = f.this.f32416a.iterator();
        }

        private final void a() {
            while (this.f32418a.hasNext()) {
                Object next = this.f32418a.next();
                if (!((Boolean) f.this.f32417b.invoke(next)).booleanValue()) {
                    this.f32420c = next;
                    this.f32419b = 1;
                    return;
                }
            }
            this.f32419b = 0;
        }

        public final int getDropState() {
            return this.f32419b;
        }

        public final Iterator<Object> getIterator() {
            return this.f32418a;
        }

        public final Object getNextItem() {
            return this.f32420c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f32419b == -1) {
                a();
            }
            return this.f32419b == 1 || this.f32418a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f32419b == -1) {
                a();
            }
            if (this.f32419b != 1) {
                return this.f32418a.next();
            }
            Object obj = this.f32420c;
            this.f32420c = null;
            this.f32419b = 0;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setDropState(int i10) {
            this.f32419b = i10;
        }

        public final void setNextItem(Object obj) {
            this.f32420c = obj;
        }
    }

    public f(@NotNull Sequence<Object> sequence, @NotNull Function1<Object, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f32416a = sequence;
        this.f32417b = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
