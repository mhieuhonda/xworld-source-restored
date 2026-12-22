package t3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Iterator, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u[] f45874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f45876c = true;

    public e(@NotNull t tVar, @NotNull u[] uVarArr) {
        this.f45874a = uVarArr;
        uVarArr[0].reset(tVar.getBuffer$runtime_release(), tVar.entryCount$runtime_release() * 2);
        this.f45875b = 0;
        b();
    }

    public final void a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public final void b() {
        if (this.f45874a[this.f45875b].hasNextKey()) {
            return;
        }
        for (int i10 = this.f45875b; -1 < i10; i10--) {
            int iC = c(i10);
            if (iC == -1 && this.f45874a[i10].hasNextNode()) {
                this.f45874a[i10].moveToNextNode();
                iC = c(i10);
            }
            if (iC != -1) {
                this.f45875b = iC;
                return;
            }
            if (i10 > 0) {
                this.f45874a[i10 - 1].moveToNextNode();
            }
            this.f45874a[i10].reset(t.Companion.getEMPTY$runtime_release().getBuffer$runtime_release(), 0);
        }
        this.f45876c = false;
    }

    public final int c(int i10) {
        if (this.f45874a[i10].hasNextKey()) {
            return i10;
        }
        if (!this.f45874a[i10].hasNextNode()) {
            return -1;
        }
        t tVarCurrentNode = this.f45874a[i10].currentNode();
        if (i10 == 6) {
            this.f45874a[i10 + 1].reset(tVarCurrentNode.getBuffer$runtime_release(), tVarCurrentNode.getBuffer$runtime_release().length);
        } else {
            this.f45874a[i10 + 1].reset(tVarCurrentNode.getBuffer$runtime_release(), tVarCurrentNode.entryCount$runtime_release() * 2);
        }
        return c(i10 + 1);
    }

    public final Object currentKey() {
        a();
        return this.f45874a[this.f45875b].currentKey();
    }

    @NotNull
    public final u[] getPath() {
        return this.f45874a;
    }

    public final int getPathLastIndex() {
        return this.f45875b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f45876c;
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        Object next = this.f45874a[this.f45875b].next();
        b();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setPathLastIndex(int i10) {
        this.f45875b = i10;
    }
}
