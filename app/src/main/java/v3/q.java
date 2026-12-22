package v3;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q extends kotlin.collections.b implements s3.b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f47033a;

    public q(@NotNull c cVar) {
        this.f47033a = cVar;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f47033a.containsValue(obj);
    }

    @Override // kotlin.collections.b
    public int getSize() {
        return this.f47033a.size();
    }

    @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return new r(this.f47033a);
    }
}
