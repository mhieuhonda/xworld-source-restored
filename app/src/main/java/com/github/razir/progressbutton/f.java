package com.github.razir.progressbutton;

import android.animation.Animator;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.a0;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f18278a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f18279b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f18280c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f18281d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f18282e = new a();

    public static final class a implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            d dVar;
            Object drawable;
            WeakHashMap<TextView, d> activeViews = f.getActiveViews();
            if (activeViews == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            }
            if (!activeViews.containsKey(view) || (dVar = f.getActiveViews().get(view)) == null || (drawable = dVar.getDrawable()) == null || !(drawable instanceof Animatable)) {
                return;
            }
            ((Animatable) drawable).start();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            d dVar;
            Object drawable;
            WeakHashMap<TextView, d> activeViews = f.getActiveViews();
            if (activeViews == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            }
            if (!activeViews.containsKey(view) || (dVar = f.getActiveViews().get(view)) == null || (drawable = dVar.getDrawable()) == null || !(drawable instanceof Animatable)) {
                return;
            }
            ((Animatable) drawable).stop();
        }
    }

    public static final class b implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v10) {
            Intrinsics.checkParameterIsNotNull(v10, "v");
            WeakHashMap<TextView, h> attachedViews = f.getAttachedViews();
            if (attachedViews == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            }
            if (attachedViews.containsKey(v10)) {
                ButtonTextAnimatorExtensionsKt.cancelAnimations((TextView) v10);
            }
        }
    }

    public static final void a(TextView textView) {
        textView.removeOnAttachStateChangeListener(f18282e);
    }

    public static final void addDrawableAttachViewListener(@NotNull TextView addDrawableAttachViewListener) {
        Intrinsics.checkParameterIsNotNull(addDrawableAttachViewListener, "$this$addDrawableAttachViewListener");
        addDrawableAttachViewListener.addOnAttachStateChangeListener(f18282e);
    }

    public static final void addTextAnimationAttachViewListener(@NotNull TextView addTextAnimationAttachViewListener) {
        Intrinsics.checkParameterIsNotNull(addTextAnimationAttachViewListener, "$this$addTextAnimationAttachViewListener");
        addTextAnimationAttachViewListener.addOnAttachStateChangeListener(f18281d);
    }

    public static final void bindProgressButton(@NotNull a0 bindProgressButton, @NotNull TextView button) {
        Intrinsics.checkParameterIsNotNull(bindProgressButton, "$this$bindProgressButton");
        Intrinsics.checkParameterIsNotNull(button, "button");
        bindProgressButton.getLifecycle().addObserver(new e(new WeakReference(button)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void cleanUpDrawable(@NotNull TextView cleanUpDrawable) {
        Drawable drawable;
        Intrinsics.checkParameterIsNotNull(cleanUpDrawable, "$this$cleanUpDrawable");
        WeakHashMap weakHashMap = f18280c;
        if (weakHashMap.containsKey(cleanUpDrawable)) {
            d dVar = (d) weakHashMap.get(cleanUpDrawable);
            if (dVar != null && (drawable = dVar.getDrawable()) != 0) {
                if (drawable instanceof Animatable) {
                    ((Animatable) drawable).stop();
                }
                drawable.setCallback(null);
            }
            weakHashMap.remove(cleanUpDrawable);
        }
    }

    @NotNull
    public static final WeakHashMap<TextView, List<Animator>> getActiveAnimations() {
        return f18279b;
    }

    @NotNull
    public static final WeakHashMap<TextView, d> getActiveViews() {
        return f18280c;
    }

    @NotNull
    public static final WeakHashMap<TextView, h> getAttachedViews() {
        return f18278a;
    }

    public static final void removeTextAnimationAttachViewListener(@NotNull TextView removeTextAnimationAttachViewListener) {
        Intrinsics.checkParameterIsNotNull(removeTextAnimationAttachViewListener, "$this$removeTextAnimationAttachViewListener");
        removeTextAnimationAttachViewListener.removeOnAttachStateChangeListener(f18281d);
    }
}
