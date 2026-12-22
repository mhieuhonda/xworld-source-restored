package j$.util;

import java.util.SortedMap;

/* JADX INFO: renamed from: j$.util.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1366x extends C1363u implements SortedMap {
    private static final long serialVersionUID = -8806743815996713206L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SortedMap f29641e;

    public C1366x(SortedMap sortedMap) {
        super(sortedMap);
        this.f29641e = sortedMap;
    }

    @Override // java.util.SortedMap
    public final java.util.Comparator comparator() {
        return this.f29641e.comparator();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new C1366x(this.f29641e.subMap(obj, obj2));
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return new C1366x(this.f29641e.headMap(obj));
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new C1366x(this.f29641e.tailMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f29641e.firstKey();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f29641e.lastKey();
    }
}
