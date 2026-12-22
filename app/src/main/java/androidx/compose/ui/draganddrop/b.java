package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DragEvent f8452a;

    public b(@NotNull DragEvent dragEvent) {
        this.f8452a = dragEvent;
    }

    @NotNull
    public final DragEvent getDragEvent$ui_release() {
        return this.f8452a;
    }
}
