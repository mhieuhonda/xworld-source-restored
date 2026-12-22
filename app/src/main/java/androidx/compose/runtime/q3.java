package androidx.compose.runtime;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q3 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8164a = new ArrayList();

    public final void clear() {
        this.f8164a.clear();
    }

    public final int getSize() {
        return this.f8164a.size();
    }

    public final boolean isEmpty() {
        return this.f8164a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    public final Object peek() {
        return this.f8164a.get(getSize() - 1);
    }

    public final Object pop() {
        return this.f8164a.remove(getSize() - 1);
    }

    public final boolean push(Object obj) {
        return this.f8164a.add(obj);
    }

    @NotNull
    public final Object[] toArray() {
        int size = this.f8164a.size();
        Object[] objArr = new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = this.f8164a.get(i10);
        }
        return objArr;
    }

    public final Object peek(int i10) {
        return this.f8164a.get(i10);
    }
}
