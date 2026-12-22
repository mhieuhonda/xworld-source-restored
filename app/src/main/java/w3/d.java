package w3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class d implements Iterator, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f47336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f47337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47338c;

    public d(Object obj, @NotNull Map<Object, a> map) {
        this.f47336a = obj;
        this.f47337b = map;
    }

    private final void a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public final int getIndex$runtime_release() {
        return this.f47338c;
    }

    @NotNull
    public final Map<Object, a> getMap$runtime_release() {
        return this.f47337b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47338c < this.f47337b.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        Object obj = this.f47336a;
        this.f47338c++;
        Object obj2 = this.f47337b.get(obj);
        if (obj2 != null) {
            this.f47336a = ((a) obj2).getNext();
            return obj;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime_release(int i10) {
        this.f47338c = i10;
    }
}
