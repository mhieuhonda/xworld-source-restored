package v3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class p implements Iterator, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f47030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f47031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47032c;

    public p(Object obj, @NotNull Map<Object, a> map) {
        this.f47030a = obj;
        this.f47031b = map;
    }

    public final int getIndex$runtime_release() {
        return this.f47032c;
    }

    public final Object getNextKey$runtime_release() {
        return this.f47030a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47032c < this.f47031b.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime_release(int i10) {
        this.f47032c = i10;
    }

    public final void setNextKey$runtime_release(Object obj) {
        this.f47030a = obj;
    }

    @Override // java.util.Iterator
    @NotNull
    public a next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f47031b.get(this.f47030a);
        if (obj != null) {
            a aVar = (a) obj;
            this.f47032c++;
            this.f47030a = aVar.getNext();
            return aVar;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.f47030a + ") has changed after it was added to the persistent map.");
    }
}
