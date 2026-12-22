package v3;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Iterator, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f47029a;

    public o(@NotNull c cVar) {
        this.f47029a = new p(cVar.getFirstKey$runtime_release(), cVar.getHashMap$runtime_release());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47029a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object nextKey$runtime_release = this.f47029a.getNextKey$runtime_release();
        this.f47029a.next();
        return nextKey$runtime_release;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
