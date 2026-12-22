package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f14934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.b f14935b;

    public class a implements d.b {
        public a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void onCurrentListChanged(@NonNull List<Object> list, @NonNull List<Object> list2) {
            n.this.onCurrentListChanged(list, list2);
        }
    }

    public n(@NonNull h.f fVar) {
        a aVar = new a();
        this.f14935b = aVar;
        d dVar = new d(new b(this), new c.a(fVar).build());
        this.f14934a = dVar;
        dVar.addListListener(aVar);
    }

    @NonNull
    public List<Object> getCurrentList() {
        return this.f14934a.getCurrentList();
    }

    public Object getItem(int i10) {
        return this.f14934a.getCurrentList().get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f14934a.getCurrentList().size();
    }

    public void onCurrentListChanged(@NonNull List<Object> list, @NonNull List<Object> list2) {
    }

    public void submitList(List<Object> list) {
        this.f14934a.submitList(list);
    }

    public void submitList(List<Object> list, Runnable runnable) {
        this.f14934a.submitList(list, runnable);
    }

    public n(@NonNull c cVar) {
        a aVar = new a();
        this.f14935b = aVar;
        d dVar = new d(new b(this), cVar);
        this.f14934a = dVar;
        dVar.addListListener(aVar);
    }
}
