package t3;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.collections.b implements s3.b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f45893a;

    public r(@NotNull d dVar) {
        this.f45893a = dVar;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f45893a.containsValue(obj);
    }

    @Override // kotlin.collections.b
    public int getSize() {
        return this.f45893a.size();
    }

    @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return new s(this.f45893a.getNode$runtime_release());
    }
}
