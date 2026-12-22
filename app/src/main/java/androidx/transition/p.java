package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.view.q1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static n f15374c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ThreadLocal f15375d = new ThreadLocal();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ArrayList f15376e = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.collection.a f15377a = new androidx.collection.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.collection.a f15378b = new androidx.collection.a();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f15379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ViewGroup f15380b;

        /* JADX INFO: renamed from: androidx.transition.p$a$a, reason: collision with other inner class name */
        public class C0229a extends o {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.collection.a f15381a;

            public C0229a(androidx.collection.a aVar) {
                this.f15381a = aVar;
            }

            @Override // androidx.transition.o, androidx.transition.n.g
            public void onTransitionEnd(@NonNull n nVar) {
                ((ArrayList) this.f15381a.get(a.this.f15380b)).remove(nVar);
                nVar.removeListener(this);
            }
        }

        public a(n nVar, ViewGroup viewGroup) {
            this.f15379a = nVar;
            this.f15380b = viewGroup;
        }

        public final void a() {
            this.f15380b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f15380b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!p.f15376e.remove(this.f15380b)) {
                return true;
            }
            androidx.collection.a aVarB = p.b();
            ArrayList arrayList = (ArrayList) aVarB.get(this.f15380b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVarB.put(this.f15380b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f15379a);
            this.f15379a.addListener(new C0229a(aVarB));
            this.f15379a.captureValues(this.f15380b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).resume(this.f15380b);
                }
            }
            this.f15379a.playTransition(this.f15380b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            p.f15376e.remove(this.f15380b);
            ArrayList arrayList = (ArrayList) p.b().get(this.f15380b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).resume(this.f15380b);
                }
            }
            this.f15379a.clearValues(true);
        }
    }

    public static void a(l lVar, n nVar) {
        ViewGroup sceneRoot = lVar.getSceneRoot();
        if (f15376e.contains(sceneRoot)) {
            return;
        }
        l currentScene = l.getCurrentScene(sceneRoot);
        if (nVar == null) {
            if (currentScene != null) {
                currentScene.exit();
            }
            lVar.enter();
            return;
        }
        f15376e.add(sceneRoot);
        n nVarMo3811clone = nVar.mo3811clone();
        if (currentScene != null && currentScene.a()) {
            nVarMo3811clone.setCanRemoveViews(true);
        }
        e(sceneRoot, nVarMo3811clone);
        lVar.enter();
        d(sceneRoot, nVarMo3811clone);
    }

    public static androidx.collection.a b() {
        androidx.collection.a aVar;
        WeakReference weakReference = (WeakReference) f15375d.get();
        if (weakReference != null && (aVar = (androidx.collection.a) weakReference.get()) != null) {
            return aVar;
        }
        androidx.collection.a aVar2 = new androidx.collection.a();
        f15375d.set(new WeakReference(aVar2));
        return aVar2;
    }

    public static void beginDelayedTransition(@NonNull ViewGroup viewGroup) {
        beginDelayedTransition(viewGroup, null);
    }

    public static void d(ViewGroup viewGroup, n nVar) {
        if (nVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(nVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    public static void e(ViewGroup viewGroup, n nVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((n) it.next()).pause(viewGroup);
            }
        }
        if (nVar != null) {
            nVar.captureValues(viewGroup, true);
        }
        l currentScene = l.getCurrentScene(viewGroup);
        if (currentScene != null) {
            currentScene.exit();
        }
    }

    public static void endTransitions(ViewGroup viewGroup) {
        f15376e.remove(viewGroup);
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((n) arrayList2.get(size)).forceToEnd(viewGroup);
        }
    }

    public static void go(@NonNull l lVar) {
        a(lVar, f15374c);
    }

    public final n c(l lVar) {
        l currentScene;
        androidx.collection.a aVar;
        n nVar;
        ViewGroup sceneRoot = lVar.getSceneRoot();
        if (sceneRoot != null && (currentScene = l.getCurrentScene(sceneRoot)) != null && (aVar = (androidx.collection.a) this.f15378b.get(lVar)) != null && (nVar = (n) aVar.get(currentScene)) != null) {
            return nVar;
        }
        n nVar2 = (n) this.f15377a.get(lVar);
        return nVar2 != null ? nVar2 : f15374c;
    }

    public void setTransition(@NonNull l lVar, n nVar) {
        this.f15377a.put(lVar, nVar);
    }

    public void transitionTo(@NonNull l lVar) {
        a(lVar, c(lVar));
    }

    public static void beginDelayedTransition(@NonNull ViewGroup viewGroup, n nVar) {
        if (f15376e.contains(viewGroup) || !q1.isLaidOut(viewGroup)) {
            return;
        }
        f15376e.add(viewGroup);
        if (nVar == null) {
            nVar = f15374c;
        }
        n nVarMo3811clone = nVar.mo3811clone();
        e(viewGroup, nVarMo3811clone);
        l.b(viewGroup, null);
        d(viewGroup, nVarMo3811clone);
    }

    public static void go(@NonNull l lVar, n nVar) {
        a(lVar, nVar);
    }

    public void setTransition(@NonNull l lVar, @NonNull l lVar2, n nVar) {
        androidx.collection.a aVar = (androidx.collection.a) this.f15378b.get(lVar2);
        if (aVar == null) {
            aVar = new androidx.collection.a();
            this.f15378b.put(lVar2, aVar);
        }
        aVar.put(lVar, nVar);
    }
}
