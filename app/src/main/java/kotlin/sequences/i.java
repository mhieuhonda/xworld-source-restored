package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sequence f32432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f32433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f32434c;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f32435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator f32436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32437c;

        public a() {
            this.f32435a = i.this.f32432a.iterator();
        }

        public final boolean a() {
            Iterator it = this.f32436b;
            if (it != null && it.hasNext()) {
                this.f32437c = 1;
                return true;
            }
            while (this.f32435a.hasNext()) {
                Iterator it2 = (Iterator) i.this.f32434c.invoke(i.this.f32433b.invoke(this.f32435a.next()));
                if (it2.hasNext()) {
                    this.f32436b = it2;
                    this.f32437c = 1;
                    return true;
                }
            }
            this.f32437c = 2;
            this.f32436b = null;
            return false;
        }

        public final Iterator<Object> getItemIterator() {
            return this.f32436b;
        }

        public final Iterator<Object> getIterator() {
            return this.f32435a;
        }

        public final int getState() {
            return this.f32437c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f32437c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return a();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f32437c;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !a()) {
                throw new NoSuchElementException();
            }
            this.f32437c = 0;
            Iterator it = this.f32436b;
            Intrinsics.checkNotNull(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setItemIterator(Iterator<Object> it) {
            this.f32436b = it;
        }

        public final void setState(int i10) {
            this.f32437c = i10;
        }
    }

    public i(@NotNull Sequence<Object> sequence, @NotNull Function1<Object, Object> transformer, @NotNull Function1<Object, ? extends Iterator<Object>> iterator) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f32432a = sequence;
        this.f32433b = transformer;
        this.f32434c = iterator;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
