package v3;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.collections.k implements s3.f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f47028a;

    public n(@NotNull c cVar) {
        this.f47028a = cVar;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f47028a.containsKey(obj);
    }

    @Override // kotlin.collections.b
    public int getSize() {
        return this.f47028a.size();
    }

    @Override // kotlin.collections.k, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return new o(this.f47028a);
    }
}
