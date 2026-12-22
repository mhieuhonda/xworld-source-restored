package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f12694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f12695b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f12696c = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f12697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.lifecycle.w f12698b;

        public a(Lifecycle lifecycle, androidx.lifecycle.w wVar) {
            this.f12697a = lifecycle;
            this.f12698b = wVar;
            lifecycle.addObserver(wVar);
        }

        public void a() {
            this.f12697a.removeObserver(this.f12698b);
            this.f12698b = null;
        }
    }

    public j0(@NonNull Runnable runnable) {
        this.f12694a = runnable;
    }

    public static /* synthetic */ void a(j0 j0Var, Lifecycle.State state, m0 m0Var, androidx.lifecycle.a0 a0Var, Lifecycle.Event event) {
        j0Var.getClass();
        if (event == Lifecycle.Event.upTo(state)) {
            j0Var.addMenuProvider(m0Var);
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            j0Var.removeMenuProvider(m0Var);
        } else if (event == Lifecycle.Event.downFrom(state)) {
            j0Var.f12695b.remove(m0Var);
            j0Var.f12694a.run();
        }
    }

    public static /* synthetic */ void b(j0 j0Var, m0 m0Var, androidx.lifecycle.a0 a0Var, Lifecycle.Event event) {
        j0Var.getClass();
        if (event == Lifecycle.Event.ON_DESTROY) {
            j0Var.removeMenuProvider(m0Var);
        }
    }

    public void addMenuProvider(@NonNull m0 m0Var) {
        this.f12695b.add(m0Var);
        this.f12694a.run();
    }

    public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        Iterator it = this.f12695b.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).onCreateMenu(menu, menuInflater);
        }
    }

    public void onMenuClosed(@NonNull Menu menu) {
        Iterator it = this.f12695b.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).onMenuClosed(menu);
        }
    }

    public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
        Iterator it = this.f12695b.iterator();
        while (it.hasNext()) {
            if (((m0) it.next()).onMenuItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void onPrepareMenu(@NonNull Menu menu) {
        Iterator it = this.f12695b.iterator();
        while (it.hasNext()) {
            ((m0) it.next()).onPrepareMenu(menu);
        }
    }

    public void removeMenuProvider(@NonNull m0 m0Var) {
        this.f12695b.remove(m0Var);
        a aVar = (a) this.f12696c.remove(m0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f12694a.run();
    }

    public void addMenuProvider(@NonNull final m0 m0Var, @NonNull androidx.lifecycle.a0 a0Var) {
        addMenuProvider(m0Var);
        Lifecycle lifecycle = a0Var.getLifecycle();
        a aVar = (a) this.f12696c.remove(m0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f12696c.put(m0Var, new a(lifecycle, new androidx.lifecycle.w() { // from class: androidx.core.view.i0
            @Override // androidx.lifecycle.w
            public final void onStateChanged(androidx.lifecycle.a0 a0Var2, Lifecycle.Event event) {
                j0.b(this.f12691a, m0Var, a0Var2, event);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(@NonNull final m0 m0Var, @NonNull androidx.lifecycle.a0 a0Var, @NonNull final Lifecycle.State state) {
        Lifecycle lifecycle = a0Var.getLifecycle();
        a aVar = (a) this.f12696c.remove(m0Var);
        if (aVar != null) {
            aVar.a();
        }
        this.f12696c.put(m0Var, new a(lifecycle, new androidx.lifecycle.w() { // from class: androidx.core.view.h0
            @Override // androidx.lifecycle.w
            public final void onStateChanged(androidx.lifecycle.a0 a0Var2, Lifecycle.Event event) {
                j0.a(this.f12688a, state, m0Var, a0Var2, event);
            }
        }));
    }
}
