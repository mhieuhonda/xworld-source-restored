package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f12700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12701b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f12702c;

    public l1(@NotNull Iterator<Object> it, @NotNull Function1<Object, ? extends Iterator<Object>> function1) {
        this.f12700a = function1;
        this.f12702c = it;
    }

    public final void a(Object obj) {
        Iterator it = (Iterator) this.f12700a.invoke(obj);
        if (it != null && it.hasNext()) {
            this.f12701b.add(this.f12702c);
            this.f12702c = it;
        } else {
            while (!this.f12702c.hasNext() && !this.f12701b.isEmpty()) {
                this.f12702c = (Iterator) kotlin.collections.p0.last(this.f12701b);
                kotlin.collections.k0.removeLast(this.f12701b);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12702c.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.f12702c.next();
        a(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
