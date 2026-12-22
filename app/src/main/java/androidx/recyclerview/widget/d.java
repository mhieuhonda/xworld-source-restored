package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Executor f14795h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f14796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.recyclerview.widget.c f14797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Executor f14798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f14799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f14800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f14801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14802g;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f14803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f14804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f14805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Runnable f14806d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        public class C0218a extends h.b {
            public C0218a() {
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areContentsTheSame(int i10, int i11) {
                Object obj = a.this.f14803a.get(i10);
                Object obj2 = a.this.f14804b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f14797b.getDiffCallback().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean areItemsTheSame(int i10, int i11) {
                Object obj = a.this.f14803a.get(i10);
                Object obj2 = a.this.f14804b.get(i11);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f14797b.getDiffCallback().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public Object getChangePayload(int i10, int i11) {
                Object obj = a.this.f14803a.get(i10);
                Object obj2 = a.this.f14804b.get(i11);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f14797b.getDiffCallback().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getNewListSize() {
                return a.this.f14804b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int getOldListSize() {
                return a.this.f14803a.size();
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h.e f14809a;

            public b(h.e eVar) {
                this.f14809a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f14802g == aVar.f14805c) {
                    dVar.a(aVar.f14804b, this.f14809a, aVar.f14806d);
                }
            }
        }

        public a(List list, List list2, int i10, Runnable runnable) {
            this.f14803a = list;
            this.f14804b = list2;
            this.f14805c = i10;
            this.f14806d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f14798c.execute(new b(h.calculateDiff(new C0218a())));
        }
    }

    public interface b {
        void onCurrentListChanged(@NonNull List<Object> list, @NonNull List<Object> list2);
    }

    public static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f14811a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f14811a.post(runnable);
        }
    }

    public d(@NonNull RecyclerView.Adapter adapter, @NonNull h.f fVar) {
        this(new androidx.recyclerview.widget.b(adapter), new c.a(fVar).build());
    }

    public void a(List list, h.e eVar, Runnable runnable) {
        List list2 = this.f14801f;
        this.f14800e = list;
        this.f14801f = DesugarCollections.unmodifiableList(list);
        eVar.dispatchUpdatesTo(this.f14796a);
        b(list2, runnable);
    }

    public void addListListener(@NonNull b bVar) {
        this.f14799d.add(bVar);
    }

    public final void b(List list, Runnable runnable) {
        Iterator it = this.f14799d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onCurrentListChanged(list, this.f14801f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @NonNull
    public List<Object> getCurrentList() {
        return this.f14801f;
    }

    public void removeListListener(@NonNull b bVar) {
        this.f14799d.remove(bVar);
    }

    public void submitList(List<Object> list) {
        submitList(list, null);
    }

    public void submitList(List<Object> list, Runnable runnable) {
        int i10 = this.f14802g + 1;
        this.f14802g = i10;
        List<Object> list2 = this.f14800e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f14801f;
        if (list == null) {
            int size = list2.size();
            this.f14800e = null;
            this.f14801f = Collections.EMPTY_LIST;
            this.f14796a.onRemoved(0, size);
            b(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f14797b.getBackgroundThreadExecutor().execute(new a(list2, list, i10, runnable));
            return;
        }
        this.f14800e = list;
        this.f14801f = DesugarCollections.unmodifiableList(list);
        this.f14796a.onInserted(0, list.size());
        b(list3, runnable);
    }

    public d(@NonNull o oVar, @NonNull androidx.recyclerview.widget.c cVar) {
        this.f14799d = new CopyOnWriteArrayList();
        this.f14801f = Collections.EMPTY_LIST;
        this.f14796a = oVar;
        this.f14797b = cVar;
        if (cVar.getMainThreadExecutor() != null) {
            this.f14798c = cVar.getMainThreadExecutor();
        } else {
            this.f14798c = f14795h;
        }
    }
}
