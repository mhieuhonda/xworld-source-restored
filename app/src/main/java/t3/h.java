package t3;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f45887a;

    public h(@NotNull f fVar) {
        this.f45887a = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f45887a.clear();
    }

    @Override // t3.a
    public boolean containsEntry(@NotNull Map.Entry<Object, Object> entry) {
        Object obj = this.f45887a.get(entry.getKey());
        return obj != null ? Intrinsics.areEqual(obj, entry.getValue()) : entry.getValue() == null && this.f45887a.containsKey(entry.getKey());
    }

    @Override // kotlin.collections.j
    public int getSize() {
        return this.f45887a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<Map.Entry<Object, Object>> iterator() {
        return new i(this.f45887a);
    }

    @Override // t3.a
    public boolean removeEntry(@NotNull Map.Entry<Object, Object> entry) {
        return this.f45887a.remove(entry.getKey(), entry.getValue());
    }

    @Override // kotlin.collections.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(@NotNull Map.Entry<Object, Object> entry) {
        throw new UnsupportedOperationException();
    }
}
