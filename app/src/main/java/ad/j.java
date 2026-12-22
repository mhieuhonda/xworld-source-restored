package ad;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f231b;

        public a(f fVar) {
            this.f231b = fVar;
            this.f230a = fVar.getElementsCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f230a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public f next() {
            f fVar = this.f231b;
            int elementsCount = fVar.getElementsCount();
            int i10 = this.f230a;
            this.f230a = i10 - 1;
            return fVar.getElementDescriptor(elementsCount - i10);
        }
    }

    public static final class b implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f233b;

        public b(f fVar) {
            this.f233b = fVar;
            this.f232a = fVar.getElementsCount();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f232a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public String next() {
            f fVar = this.f233b;
            int elementsCount = fVar.getElementsCount();
            int i10 = this.f232a;
            this.f232a = i10 - 1;
            return fVar.getElementName(elementsCount - i10);
        }
    }

    public static final class c implements Iterable, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f234a;

        public c(f fVar) {
            this.f234a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<f> iterator() {
            return new a(this.f234a);
        }
    }

    public static final class d implements Iterable, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f235a;

        public d(f fVar) {
            this.f235a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.f235a);
        }
    }

    @NotNull
    public static final Iterable<f> getElementDescriptors(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new c(fVar);
    }

    @NotNull
    public static final Iterable<String> getElementNames(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new d(fVar);
    }

    public static /* synthetic */ void getElementDescriptors$annotations(f fVar) {
    }

    public static /* synthetic */ void getElementNames$annotations(f fVar) {
    }
}
