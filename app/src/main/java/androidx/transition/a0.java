package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class a0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewOverlay f15264a;

    public a0(View view) {
        this.f15264a = view.getOverlay();
    }

    @Override // androidx.transition.b0
    public void add(@NonNull Drawable drawable) {
        this.f15264a.add(drawable);
    }

    @Override // androidx.transition.b0
    public void remove(@NonNull Drawable drawable) {
        this.f15264a.remove(drawable);
    }
}
