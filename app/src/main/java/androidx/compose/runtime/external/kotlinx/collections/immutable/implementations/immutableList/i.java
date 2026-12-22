package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f8021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8022e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public i(@NotNull Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f8020c = i12;
        Object[] objArr2 = new Object[i12];
        this.f8021d = objArr2;
        ?? r52 = i10 == i11 ? 1 : 0;
        this.f8022e = r52;
        objArr2[0] = objArr;
        b(i10 - r52, 1);
    }

    public final Object a() {
        int index = getIndex() & 31;
        Object obj = this.f8021d[this.f8020c - 1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[index];
    }

    public final void b(int i10, int i11) {
        int i12 = (this.f8020c - i11) * 5;
        while (i11 < this.f8020c) {
            Object[] objArr = this.f8021d;
            Object obj = objArr[i11 - 1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[j.indexSegment(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    public final void c(int i10) {
        int i11 = 0;
        while (j.indexSegment(getIndex(), i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            b(getIndex(), ((this.f8020c - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        setIndex(getIndex() + 1);
        if (getIndex() == getSize()) {
            this.f8022e = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        setIndex(getIndex() - 1);
        if (this.f8022e) {
            this.f8022e = false;
            return a();
        }
        c(31);
        return a();
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void reset$runtime_release(@NotNull Object[] objArr, int i10, int i11, int i12) {
        setIndex(i10);
        setSize(i11);
        this.f8020c = i12;
        if (this.f8021d.length < i12) {
            this.f8021d = new Object[i12];
        }
        this.f8021d[0] = objArr;
        ?? r02 = i10 == i11 ? 1 : 0;
        this.f8022e = r02;
        b(i10 - r02, 1);
    }
}
