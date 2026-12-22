package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f8320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f8321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map.Entry f8323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map.Entry f8324e;

    public y(@NotNull t tVar, @NotNull Iterator<? extends Map.Entry<Object, Object>> it) {
        this.f8320a = tVar;
        this.f8321b = it;
        this.f8322c = tVar.getModification$runtime_release();
        advance();
    }

    public final void advance() {
        this.f8323d = this.f8324e;
        this.f8324e = this.f8321b.hasNext() ? (Map.Entry) this.f8321b.next() : null;
    }

    public final Map.Entry<Object, Object> getCurrent() {
        return this.f8323d;
    }

    @NotNull
    public final Iterator<Map.Entry<Object, Object>> getIterator() {
        return this.f8321b;
    }

    @NotNull
    public final t getMap() {
        return this.f8320a;
    }

    public final int getModification() {
        return this.f8322c;
    }

    public final Map.Entry<Object, Object> getNext() {
        return this.f8324e;
    }

    public final boolean hasNext() {
        return this.f8324e != null;
    }

    public final <T> T modify(@NotNull Function0<? extends T> function0) {
        if (getMap().getModification$runtime_release() != this.f8322c) {
            throw new ConcurrentModificationException();
        }
        T tInvoke = function0.invoke();
        this.f8322c = getMap().getModification$runtime_release();
        return tInvoke;
    }

    public final void remove() {
        if (getMap().getModification$runtime_release() != this.f8322c) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f8323d;
        if (entry == null) {
            throw new IllegalStateException();
        }
        this.f8320a.remove(entry.getKey());
        this.f8323d = null;
        Unit unit = Unit.INSTANCE;
        this.f8322c = getMap().getModification$runtime_release();
    }

    public final void setCurrent(Map.Entry<Object, Object> entry) {
        this.f8323d = entry;
    }

    public final void setModification(int i10) {
        this.f8322c = i10;
    }

    public final void setNext(Map.Entry<Object, Object> entry) {
        this.f8324e = entry;
    }
}
