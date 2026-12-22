package androidx.collection;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class MutableScatterSet$MutableSetWrapper$iterator$1 implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4158a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f4159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MutableScatterSet f4160c;

    public MutableScatterSet$MutableSetWrapper$iterator$1(MutableScatterSet mutableScatterSet) {
        this.f4160c = mutableScatterSet;
        this.f4159b = kotlin.sequences.o.iterator(new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(mutableScatterSet, this, null));
    }

    public final int getCurrent() {
        return this.f4158a;
    }

    @NotNull
    public final Iterator<Object> getIterator() {
        return this.f4159b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4159b.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f4159b.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i10 = this.f4158a;
        if (i10 != -1) {
            this.f4160c.removeElementAt(i10);
            this.f4158a = -1;
        }
    }

    public final void setCurrent(int i10) {
        this.f4158a = i10;
    }
}
