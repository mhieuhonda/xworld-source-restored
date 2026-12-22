package com.github.razir.progressbutton;

import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.w;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f18277a;

    public e(@NotNull WeakReference<TextView> textView) {
        Intrinsics.checkParameterIsNotNull(textView, "textView");
        this.f18277a = textView;
    }

    @Override // androidx.lifecycle.w
    public void onStateChanged(@NotNull a0 source, @NotNull Lifecycle.Event event) {
        TextView it;
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event != Lifecycle.Event.ON_DESTROY || (it = (TextView) this.f18277a.get()) == null) {
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        ButtonTextAnimatorExtensionsKt.cancelAnimations(it);
        f.cleanUpDrawable(it);
        f.removeTextAnimationAttachViewListener(it);
        f.a(it);
        f.getAttachedViews().remove(it);
    }
}
