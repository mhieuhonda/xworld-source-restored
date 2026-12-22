package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f7934b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7935c;

    public a(Object obj) {
        this.f7933a = obj;
        this.f7935c = obj;
    }

    @Override // androidx.compose.runtime.f
    public final void clear() {
        this.f7934b.clear();
        setCurrent(this.f7933a);
        onClear();
    }

    @Override // androidx.compose.runtime.f
    public void down(Object obj) {
        this.f7934b.add(getCurrent());
        setCurrent(obj);
    }

    @Override // androidx.compose.runtime.f
    public Object getCurrent() {
        return this.f7935c;
    }

    public final Object getRoot() {
        return this.f7933a;
    }

    @Override // androidx.compose.runtime.f
    public abstract /* synthetic */ void insertBottomUp(int i10, Object obj);

    @Override // androidx.compose.runtime.f
    public abstract /* synthetic */ void insertTopDown(int i10, Object obj);

    @Override // androidx.compose.runtime.f
    public abstract /* synthetic */ void move(int i10, int i11, int i12);

    public final void move(@NotNull List<Object> list, int i10, int i11, int i12) {
        int i13 = i10 > i11 ? i11 : i11 - i12;
        if (i12 != 1) {
            List<Object> listSubList = list.subList(i10, i12 + i10);
            List mutableList = kotlin.collections.p0.toMutableList((Collection) listSubList);
            listSubList.clear();
            list.addAll(i13, mutableList);
            return;
        }
        if (i10 == i11 + 1 || i10 == i11 - 1) {
            list.set(i10, list.set(i11, list.get(i10)));
        } else {
            list.add(i13, list.remove(i10));
        }
    }

    @Override // androidx.compose.runtime.f
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        e.a(this);
    }

    public abstract void onClear();

    @Override // androidx.compose.runtime.f
    public /* bridge */ /* synthetic */ void onEndChanges() {
        e.b(this);
    }

    @Override // androidx.compose.runtime.f
    public abstract /* synthetic */ void remove(int i10, int i11);

    public final void remove(@NotNull List<Object> list, int i10, int i11) {
        if (i11 == 1) {
            list.remove(i10);
        } else {
            list.subList(i10, i11 + i10).clear();
        }
    }

    public void setCurrent(Object obj) {
        this.f7935c = obj;
    }

    @Override // androidx.compose.runtime.f
    public void up() {
        if (this.f7934b.isEmpty()) {
            y1.throwIllegalStateException("empty stack");
        }
        setCurrent(this.f7934b.remove(r0.size() - 1));
    }
}
