package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f8005c;

    public b(@NotNull Object[] objArr, int i10, int i11) {
        super(i10, i11);
        this.f8005c = objArr;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f8005c;
        int index = getIndex();
        setIndex(index + 1);
        return objArr[index];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f8005c;
        setIndex(getIndex() - 1);
        return objArr[getIndex()];
    }
}
