package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.Adapter f14786a;

    public b(@NonNull RecyclerView.Adapter adapter) {
        this.f14786a = adapter;
    }

    @Override // androidx.recyclerview.widget.o
    public void onChanged(int i10, int i11, Object obj) {
        this.f14786a.notifyItemRangeChanged(i10, i11, obj);
    }

    @Override // androidx.recyclerview.widget.o
    public void onInserted(int i10, int i11) {
        this.f14786a.notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.o
    public void onMoved(int i10, int i11) {
        this.f14786a.notifyItemMoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.o
    public void onRemoved(int i10, int i11) {
        this.f14786a.notifyItemRangeRemoved(i10, i11);
    }
}
