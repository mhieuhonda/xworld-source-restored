package t3;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator, KMutableIterator {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f45888a;

    public i(@NotNull f fVar) {
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new y(this);
        }
        this.f45888a = new g(fVar, uVarArr);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f45888a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f45888a.remove();
    }

    public final void setValue(Object obj, Object obj2) {
        this.f45888a.setValue(obj, obj2);
    }

    @Override // java.util.Iterator
    @NotNull
    public Map.Entry<Object, Object> next() {
        return (Map.Entry) this.f45888a.next();
    }
}
