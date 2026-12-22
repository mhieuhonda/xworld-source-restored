package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.f0;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class c implements Iterator, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8033c;

    public c(@NotNull e eVar) {
        List listMutableListOf = f0.mutableListOf(new f());
        this.f8031a = listMutableListOf;
        this.f8033c = true;
        f.reset$default((f) listMutableListOf.get(0), eVar.getBuffer(), 0, 2, null);
        this.f8032b = 0;
        a();
    }

    private final int b(int i10) {
        if (((f) this.f8031a.get(i10)).hasNextElement()) {
            return i10;
        }
        if (!((f) this.f8031a.get(i10)).hasNextNode()) {
            return -1;
        }
        e eVarCurrentNode = ((f) this.f8031a.get(i10)).currentNode();
        int i11 = i10 + 1;
        if (i11 == this.f8031a.size()) {
            this.f8031a.add(new f());
        }
        f.reset$default((f) this.f8031a.get(i11), eVarCurrentNode.getBuffer(), 0, 2, null);
        return b(i11);
    }

    public final void a() {
        if (((f) this.f8031a.get(this.f8032b)).hasNextElement()) {
            return;
        }
        for (int i10 = this.f8032b; -1 < i10; i10--) {
            int iB = b(i10);
            if (iB == -1 && ((f) this.f8031a.get(i10)).hasNextCell()) {
                ((f) this.f8031a.get(i10)).moveToNextCell();
                iB = b(i10);
            }
            if (iB != -1) {
                this.f8032b = iB;
                return;
            }
            if (i10 > 0) {
                ((f) this.f8031a.get(i10 - 1)).moveToNextCell();
            }
            ((f) this.f8031a.get(i10)).reset(e.Companion.getEMPTY$runtime_release().getBuffer(), 0);
        }
        this.f8033c = false;
    }

    public final Object currentElement() {
        x3.a.m6811assert(hasNext());
        return ((f) this.f8031a.get(this.f8032b)).currentElement();
    }

    @NotNull
    public final List<f> getPath() {
        return this.f8031a;
    }

    public final int getPathLastIndex() {
        return this.f8032b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8033c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f8033c) {
            throw new NoSuchElementException();
        }
        Object objNextElement = ((f) this.f8031a.get(this.f8032b)).nextElement();
        a();
        return objNextElement;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setPathLastIndex(int i10) {
        this.f8032b = i10;
    }
}
