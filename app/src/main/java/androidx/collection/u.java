package androidx.collection;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Map.Entry, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4216b;

    public u(Object obj, Object obj2) {
        this.f4215a = obj;
        this.f4216b = obj2;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f4215a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f4216b;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
