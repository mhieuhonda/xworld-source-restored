package v3;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, KMutableIterator {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f47017a;

    public h(@NotNull d dVar) {
        this.f47017a = new i(dVar.getFirstKey$runtime_release(), dVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47017a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        this.f47017a.next();
        return this.f47017a.getLastIteratedKey$runtime_release();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f47017a.remove();
    }
}
