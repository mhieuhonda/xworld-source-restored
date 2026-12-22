package androidx.window.layout;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements y {

    @NotNull
    public static final n INSTANCE = new n();

    @Override // androidx.window.layout.y
    @NotNull
    public x decorate(@NotNull x tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        return tracker;
    }
}
