package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f12758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f12759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f12760c;

    public z0(View view, Runnable runnable) {
        this.f12758a = view;
        this.f12759b = view.getViewTreeObserver();
        this.f12760c = runnable;
    }

    @NonNull
    public static z0 add(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        z0 z0Var = new z0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(z0Var);
        view.addOnAttachStateChangeListener(z0Var);
        return z0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        removeListener();
        this.f12760c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NonNull View view) {
        this.f12759b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NonNull View view) {
        removeListener();
    }

    public void removeListener() {
        if (this.f12759b.isAlive()) {
            this.f12759b.removeOnPreDrawListener(this);
        } else {
            this.f12758a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f12758a.removeOnAttachStateChangeListener(this);
    }
}
