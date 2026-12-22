package v3;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e extends t3.a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f47014a;

    public e(@NotNull d dVar) {
        this.f47014a = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f47014a.clear();
    }

    @Override // t3.a
    public boolean containsEntry(@NotNull Map.Entry<Object, Object> entry) {
        Object obj = this.f47014a.get(entry.getKey());
        return obj != null ? Intrinsics.areEqual(obj, entry.getValue()) : entry.getValue() == null && this.f47014a.containsKey(entry.getKey());
    }

    @Override // kotlin.collections.j
    public int getSize() {
        return this.f47014a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<Map.Entry<Object, Object>> iterator() {
        return new f(this.f47014a);
    }

    @Override // t3.a
    public boolean removeEntry(@NotNull Map.Entry<Object, Object> entry) {
        return this.f47014a.remove(entry.getKey(), entry.getValue());
    }

    @Override // kotlin.collections.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(@NotNull Map.Entry<Object, Object> entry) {
        throw new UnsupportedOperationException();
    }
}
