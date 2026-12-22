package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface x extends b0 {
    @Override // androidx.transition.b0
    /* synthetic */ void add(@NonNull Drawable drawable);

    void add(@NonNull View view);

    @Override // androidx.transition.b0
    /* synthetic */ void remove(@NonNull Drawable drawable);

    void remove(@NonNull View view);
}
