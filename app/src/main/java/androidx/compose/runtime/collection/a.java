package androidx.compose.runtime.collection;

import android.util.SparseArray;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f7979a;

    public a(SparseArray sparseArray) {
        this.f7979a = sparseArray;
    }

    public final void clear() {
        this.f7979a.clear();
    }

    public final boolean contains(int i10) {
        return this.f7979a.indexOfKey(i10) >= 0;
    }

    public final Object get(int i10) {
        return this.f7979a.get(i10);
    }

    public final int getSize() {
        return this.f7979a.size();
    }

    public final void remove(int i10) {
        this.f7979a.remove(i10);
    }

    public final void set(int i10, Object obj) {
        this.f7979a.put(i10, obj);
    }

    public final Object get(int i10, Object obj) {
        return this.f7979a.get(i10, obj);
    }

    public a(int i10) {
        this(new SparseArray(i10));
    }

    public /* synthetic */ a(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
