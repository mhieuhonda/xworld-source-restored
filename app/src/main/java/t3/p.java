package t3;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p extends kotlin.collections.k implements s3.f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f45892a;

    public p(@NotNull d dVar) {
        this.f45892a = dVar;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f45892a.containsKey(obj);
    }

    @Override // kotlin.collections.b
    public int getSize() {
        return this.f45892a.size();
    }

    @Override // kotlin.collections.k, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return new q(this.f45892a.getNode$runtime_release());
    }
}
