package androidx.compose.runtime.snapshots;

import java.util.Set;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.markers.KMutableSet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements Set, KMutableSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f8301a;

    public p(@NotNull t tVar) {
        this.f8301a = tVar;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f8301a.clear();
    }

    @NotNull
    public final t getMap() {
        return this.f8301a;
    }

    public int getSize() {
        return this.f8301a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f8301a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }
}
