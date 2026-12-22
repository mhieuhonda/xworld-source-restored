package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32340b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32341a = true;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32341a;
        }

        @Override // java.util.Iterator
        @NotNull
        public Object next() {
            if (!this.f32341a) {
                throw new NoSuchElementException();
            }
            this.f32341a = false;
            return n.this.getValue();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull Object value, int i10) {
        super(null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f32339a = value;
        this.f32340b = i10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c
    public Object get(int i10) {
        if (i10 == this.f32340b) {
            return this.f32339a;
        }
        return null;
    }

    public final int getIndex() {
        return this.f32340b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c
    public int getSize() {
        return 1;
    }

    @NotNull
    public final Object getValue() {
        return this.f32339a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c, java.lang.Iterable
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.c
    public void set(int i10, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }
}
