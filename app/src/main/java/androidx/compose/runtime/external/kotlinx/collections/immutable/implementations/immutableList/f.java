package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements ListIterator, KMutableListIterator {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PersistentVectorBuilder f8013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f8015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8016f;

    public f(@NotNull PersistentVectorBuilder persistentVectorBuilder, int i10) {
        super(i10, persistentVectorBuilder.size());
        this.f8013c = persistentVectorBuilder;
        this.f8014d = persistentVectorBuilder.getModCount$runtime_release();
        this.f8016f = -1;
        d();
    }

    private final void c() {
        setSize(this.f8013c.size());
        this.f8014d = this.f8013c.getModCount$runtime_release();
        this.f8016f = -1;
        d();
    }

    public final void a() {
        if (this.f8014d != this.f8013c.getModCount$runtime_release()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public void add(Object obj) {
        a();
        this.f8013c.add(getIndex(), obj);
        setIndex(getIndex() + 1);
        c();
    }

    public final void b() {
        if (this.f8016f == -1) {
            throw new IllegalStateException();
        }
    }

    public final void d() {
        Object[] root$runtime_release = this.f8013c.getRoot$runtime_release();
        if (root$runtime_release == null) {
            this.f8015e = null;
            return;
        }
        int iRootSize = j.rootSize(this.f8013c.size());
        int iCoerceAtMost = kotlin.ranges.f.coerceAtMost(getIndex(), iRootSize);
        int rootShift$runtime_release = (this.f8013c.getRootShift$runtime_release() / 5) + 1;
        i iVar = this.f8015e;
        if (iVar == null) {
            this.f8015e = new i(root$runtime_release, iCoerceAtMost, iRootSize, rootShift$runtime_release);
        } else {
            Intrinsics.checkNotNull(iVar);
            iVar.reset$runtime_release(root$runtime_release, iCoerceAtMost, iRootSize, rootShift$runtime_release);
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public Object next() {
        a();
        checkHasNext$runtime_release();
        this.f8016f = getIndex();
        i iVar = this.f8015e;
        if (iVar == null) {
            Object[] tail$runtime_release = this.f8013c.getTail$runtime_release();
            int index = getIndex();
            setIndex(index + 1);
            return tail$runtime_release[index];
        }
        if (iVar.hasNext()) {
            setIndex(getIndex() + 1);
            return iVar.next();
        }
        Object[] tail$runtime_release2 = this.f8013c.getTail$runtime_release();
        int index2 = getIndex();
        setIndex(index2 + 1);
        return tail$runtime_release2[index2 - iVar.getSize()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        a();
        checkHasPrevious$runtime_release();
        this.f8016f = getIndex() - 1;
        i iVar = this.f8015e;
        if (iVar == null) {
            Object[] tail$runtime_release = this.f8013c.getTail$runtime_release();
            setIndex(getIndex() - 1);
            return tail$runtime_release[getIndex()];
        }
        if (getIndex() <= iVar.getSize()) {
            setIndex(getIndex() - 1);
            return iVar.previous();
        }
        Object[] tail$runtime_release2 = this.f8013c.getTail$runtime_release();
        setIndex(getIndex() - 1);
        return tail$runtime_release2[getIndex() - iVar.getSize()];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        a();
        b();
        this.f8013c.remove(this.f8016f);
        if (this.f8016f < getIndex()) {
            setIndex(this.f8016f);
        }
        c();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a, java.util.ListIterator
    public void set(Object obj) {
        a();
        b();
        this.f8013c.set(this.f8016f, obj);
        this.f8014d = this.f8013c.getModCount$runtime_release();
        d();
    }
}
