package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f8011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f8012d;

    public e(@NotNull Object[] objArr, @NotNull Object[] objArr2, int i10, int i11, int i12) {
        super(i10, i11);
        this.f8011c = objArr2;
        int iRootSize = j.rootSize(i11);
        this.f8012d = new i(objArr, kotlin.ranges.f.coerceAtMost(i10, iRootSize), iRootSize, i12);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public Object next() {
        checkHasNext$runtime_release();
        if (this.f8012d.hasNext()) {
            setIndex(getIndex() + 1);
            return this.f8012d.next();
        }
        Object[] objArr = this.f8011c;
        int index = getIndex();
        setIndex(index + 1);
        return objArr[index - this.f8012d.getSize()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        checkHasPrevious$runtime_release();
        if (getIndex() <= this.f8012d.getSize()) {
            setIndex(getIndex() - 1);
            return this.f8012d.previous();
        }
        Object[] objArr = this.f8011c;
        setIndex(getIndex() - 1);
        return objArr[getIndex() - this.f8012d.getSize()];
    }
}
