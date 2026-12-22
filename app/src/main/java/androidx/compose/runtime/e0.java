package androidx.compose.runtime;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Iterable, Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w2 f7991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7994d;

    public e0(@NotNull w2 w2Var, int i10) {
        this.f7991a = w2Var;
        int iG = y2.g(w2Var.getGroups(), i10);
        this.f7992b = iG;
        int i11 = i10 + 1;
        this.f7993c = i11 < w2Var.getGroupsSize() ? y2.g(w2Var.getGroups(), i11) : w2Var.getSlotsSize();
        this.f7994d = iG;
    }

    public final int getEnd() {
        return this.f7993c;
    }

    public final int getIndex() {
        return this.f7994d;
    }

    public final int getStart() {
        return this.f7992b;
    }

    @NotNull
    public final w2 getTable() {
        return this.f7991a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f7994d < this.f7993c;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Object> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f7994d;
        Object obj = (i10 < 0 || i10 >= this.f7991a.getSlots().length) ? null : this.f7991a.getSlots()[this.f7994d];
        this.f7994d++;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int i10) {
        this.f7994d = i10;
    }
}
