package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f15343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewGroup f15345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f15346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f15347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f15348f;

    public l(@NonNull ViewGroup viewGroup) {
        this.f15344b = -1;
        this.f15345c = viewGroup;
    }

    public static void b(ViewGroup viewGroup, l lVar) {
        viewGroup.setTag(R$id.transition_current_scene, lVar);
    }

    public static l getCurrentScene(@NonNull ViewGroup viewGroup) {
        return (l) viewGroup.getTag(R$id.transition_current_scene);
    }

    @NonNull
    public static l getSceneForLayout(@NonNull ViewGroup viewGroup, int i10, @NonNull Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(R$id.transition_scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(R$id.transition_scene_layoutid_cache, sparseArray);
        }
        l lVar = (l) sparseArray.get(i10);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(viewGroup, i10, context);
        sparseArray.put(i10, lVar2);
        return lVar2;
    }

    public boolean a() {
        return this.f15344b > 0;
    }

    public void enter() {
        if (this.f15344b > 0 || this.f15346d != null) {
            getSceneRoot().removeAllViews();
            if (this.f15344b > 0) {
                LayoutInflater.from(this.f15343a).inflate(this.f15344b, this.f15345c);
            } else {
                this.f15345c.addView(this.f15346d);
            }
        }
        Runnable runnable = this.f15347e;
        if (runnable != null) {
            runnable.run();
        }
        b(this.f15345c, this);
    }

    public void exit() {
        Runnable runnable;
        if (getCurrentScene(this.f15345c) != this || (runnable = this.f15348f) == null) {
            return;
        }
        runnable.run();
    }

    @NonNull
    public ViewGroup getSceneRoot() {
        return this.f15345c;
    }

    public void setEnterAction(Runnable runnable) {
        this.f15347e = runnable;
    }

    public void setExitAction(Runnable runnable) {
        this.f15348f = runnable;
    }

    public l(ViewGroup viewGroup, int i10, Context context) {
        this.f15343a = context;
        this.f15345c = viewGroup;
        this.f15344b = i10;
    }

    public l(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f15344b = -1;
        this.f15345c = viewGroup;
        this.f15346d = view;
    }
}
