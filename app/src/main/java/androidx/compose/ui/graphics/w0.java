package androidx.compose.ui.graphics;

import android.graphics.PathEffect;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathEffect f9088a;

    public w0(@NotNull PathEffect pathEffect) {
        this.f9088a = pathEffect;
    }

    @NotNull
    public final PathEffect getNativePathEffect() {
        return this.f9088a;
    }
}
