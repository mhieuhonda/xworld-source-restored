package v3;

import b0.a0;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.collections.k implements s3.f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f47026a;

    public l(@NotNull c cVar) {
        this.f47026a = cVar;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry<Object, Object>) obj);
        }
        return false;
    }

    @Override // kotlin.collections.b
    public int getSize() {
        return this.f47026a.size();
    }

    @Override // kotlin.collections.k, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Map.Entry<Object, Object>> iterator() {
        return new m(this.f47026a);
    }

    public boolean contains(@NotNull Map.Entry<Object, Object> entry) {
        if (!a0.a(entry)) {
            return false;
        }
        Object obj = this.f47026a.get(entry.getKey());
        return obj != null ? Intrinsics.areEqual(obj, entry.getValue()) : entry.getValue() == null && this.f47026a.containsKey(entry.getKey());
    }
}
