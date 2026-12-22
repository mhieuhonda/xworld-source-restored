package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l3 implements Iterable, Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w2 f8095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f8099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8100f;

    public l3(@NotNull w2 w2Var, int i10, @NotNull t0 t0Var) {
        this.f8095a = w2Var;
        int iG = y2.g(w2Var.getGroups(), i10);
        this.f8096b = iG;
        this.f8097c = t0Var.getDataStartOffset();
        int dataEndOffset = t0Var.getDataEndOffset();
        if (dataEndOffset <= 0) {
            int i11 = i10 + 1;
            dataEndOffset = (i11 < w2Var.getGroupsSize() ? y2.g(w2Var.getGroups(), i11) : w2Var.getSlotsSize()) - iG;
        }
        this.f8098d = dataEndOffset;
        g gVar = new g();
        ArrayList<Object> groups = t0Var.getGroups();
        if (groups != null) {
            int size = groups.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = groups.get(i12);
                if (obj instanceof t0) {
                    t0 t0Var2 = (t0) obj;
                    gVar.setRange(t0Var2.getDataStartOffset(), t0Var2.getDataEndOffset());
                }
            }
        }
        this.f8099e = gVar;
        this.f8100f = gVar.nextClear(this.f8097c);
    }

    @NotNull
    public final w2 getTable() {
        return this.f8095a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8100f < this.f8098d;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Object> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f8098d;
        int i11 = this.f8100f;
        Object obj = (i11 < 0 || i11 >= i10) ? null : this.f8095a.getSlots()[this.f8096b + this.f8100f];
        this.f8100f = this.f8099e.nextClear(this.f8100f + 1);
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
