package v3;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Iterator, KMutableIterator {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f47015a;

    public f(@NotNull d dVar) {
        this.f47015a = new i(dVar.getFirstKey$runtime_release(), dVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47015a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f47015a.remove();
    }

    @Override // java.util.Iterator
    @NotNull
    public Map.Entry<Object, Object> next() {
        return new b(this.f47015a.getBuilder$runtime_release().getHashMapBuilder$runtime_release(), this.f47015a.getLastIteratedKey$runtime_release(), this.f47015a.next());
    }
}
