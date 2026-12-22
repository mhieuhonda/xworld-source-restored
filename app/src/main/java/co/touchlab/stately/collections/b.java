package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a implements List, KMutableList {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f16922b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull List<Object> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "list");
        this.f16922b = list;
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        this.f16922b.add(i10, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i10, @NotNull Collection<Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f16922b.addAll(i10, elements);
    }

    @Override // java.util.List
    public Object get(int i10) {
        return this.f16922b.get(i10);
    }

    @NotNull
    public final List<Object> getList$stately_concurrent_collections() {
        return this.f16922b;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f16922b.indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f16922b.lastIndexOf(obj);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        return this.f16922b.listIterator();
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return removeAt(i10);
    }

    public Object removeAt(int i10) {
        return this.f16922b.remove(i10);
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        return this.f16922b.set(i10, obj);
    }

    public final void setList$stately_concurrent_collections(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f16922b = list;
    }

    @Override // java.util.List
    @NotNull
    public List<Object> subList(int i10, int i11) {
        return this.f16922b.subList(i10, i11);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Object> listIterator(int i10) {
        return this.f16922b.listIterator(i10);
    }
}
