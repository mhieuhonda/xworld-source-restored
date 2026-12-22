package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class w implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroupOverlay f15416a;

    public w(ViewGroup viewGroup) {
        this.f15416a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.x, androidx.transition.b0
    public void add(@NonNull Drawable drawable) {
        this.f15416a.add(drawable);
    }

    @Override // androidx.transition.x, androidx.transition.b0
    public void remove(@NonNull Drawable drawable) {
        this.f15416a.remove(drawable);
    }

    @Override // androidx.transition.x
    public void add(@NonNull View view) {
        this.f15416a.add(view);
    }

    @Override // androidx.transition.x
    public void remove(@NonNull View view) {
        this.f15416a.remove(view);
    }
}
