package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f32440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f32441b;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f32442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32443b = -2;

        public a() {
        }

        private final void a() {
            Object objInvoke;
            if (this.f32443b == -2) {
                objInvoke = j.this.f32440a.invoke();
            } else {
                Function1 function1 = j.this.f32441b;
                Object obj = this.f32442a;
                Intrinsics.checkNotNull(obj);
                objInvoke = function1.invoke(obj);
            }
            this.f32442a = objInvoke;
            this.f32443b = objInvoke == null ? 0 : 1;
        }

        public final Object getNextItem() {
            return this.f32442a;
        }

        public final int getNextState() {
            return this.f32443b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f32443b < 0) {
                a();
            }
            return this.f32443b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f32443b < 0) {
                a();
            }
            if (this.f32443b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f32442a;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f32443b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(Object obj) {
            this.f32442a = obj;
        }

        public final void setNextState(int i10) {
            this.f32443b = i10;
        }
    }

    public j(@NotNull Function0<Object> getInitialValue, @NotNull Function1<Object, Object> getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.f32440a = getInitialValue;
        this.f32441b = getNextValue;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }
}
