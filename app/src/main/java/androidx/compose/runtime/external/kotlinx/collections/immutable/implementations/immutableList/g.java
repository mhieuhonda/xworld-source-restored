package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8017c;

    public g(Object obj, int i10) {
        super(i10, 1);
        this.f8017c = obj;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public Object next() {
        checkHasNext$runtime_release();
        setIndex(getIndex() + 1);
        return this.f8017c;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        checkHasPrevious$runtime_release();
        setIndex(getIndex() - 1);
        return this.f8017c;
    }
}
