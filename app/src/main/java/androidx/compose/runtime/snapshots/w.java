package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.markers.KMutableListIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w implements ListIterator, KMutableListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SnapshotStateList f8313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8315c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8316d;

    public w(@NotNull SnapshotStateList snapshotStateList, int i10) {
        this.f8313a = snapshotStateList;
        this.f8314b = i10 - 1;
        this.f8316d = snapshotStateList.getStructure$runtime_release();
    }

    private final void a() {
        if (this.f8313a.getStructure$runtime_release() != this.f8316d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        a();
        this.f8313a.add(this.f8314b + 1, obj);
        this.f8315c = -1;
        this.f8314b++;
        this.f8316d = this.f8313a.getStructure$runtime_release();
    }

    @NotNull
    public final SnapshotStateList getList() {
        return this.f8313a;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f8314b < this.f8313a.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f8314b >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        a();
        int i10 = this.f8314b + 1;
        this.f8315c = i10;
        s.c(i10, this.f8313a.size());
        Object obj = this.f8313a.get(i10);
        this.f8314b = i10;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f8314b + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        a();
        s.c(this.f8314b, this.f8313a.size());
        int i10 = this.f8314b;
        this.f8315c = i10;
        this.f8314b--;
        return this.f8313a.get(i10);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f8314b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        a();
        this.f8313a.remove(this.f8314b);
        this.f8314b--;
        this.f8315c = -1;
        this.f8316d = this.f8313a.getStructure$runtime_release();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        a();
        int i10 = this.f8315c;
        if (i10 < 0) {
            s.a();
            throw new KotlinNothingValueException();
        }
        this.f8313a.set(i10, obj);
        this.f8316d = this.f8313a.getStructure$runtime_release();
    }
}
