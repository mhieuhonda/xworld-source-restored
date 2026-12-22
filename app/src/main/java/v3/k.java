package v3;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterator, KMutableIterator {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f47025a;

    public k(@NotNull d dVar) {
        this.f47025a = new i(dVar.getFirstKey$runtime_release(), dVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47025a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f47025a.next().getValue();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f47025a.remove();
    }
}
