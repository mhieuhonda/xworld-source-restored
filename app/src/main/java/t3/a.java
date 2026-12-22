package t3;

import b0.a0;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends kotlin.collections.j {
    public static final int $stable = 0;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry<Object, Object>) obj);
        }
        return false;
    }

    public abstract boolean containsEntry(@NotNull Map.Entry<Object, Object> entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return remove((Map.Entry<Object, Object>) obj);
        }
        return false;
    }

    public abstract boolean removeEntry(@NotNull Map.Entry<Object, Object> entry);

    public final boolean contains(@NotNull Map.Entry<Object, Object> entry) {
        if (a0.a(a0.a(entry) ? entry : null)) {
            return containsEntry(entry);
        }
        return false;
    }

    public final boolean remove(@NotNull Map.Entry<Object, Object> entry) {
        if (a0.a(a0.a(entry) ? entry : null)) {
            return removeEntry(entry);
        }
        return false;
    }
}
