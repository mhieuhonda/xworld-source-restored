package androidx.compose.ui.modifier;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {
    public static final int $stable = 0;

    @NotNull
    public static final b INSTANCE = new b();

    public b() {
        super(null);
    }

    @Override // androidx.compose.ui.modifier.g
    public boolean contains$ui_release(@NotNull c cVar) {
        return false;
    }

    @Override // androidx.compose.ui.modifier.g
    public <T> T get$ui_release(@NotNull c cVar) {
        throw new IllegalStateException("");
    }

    @Override // androidx.compose.ui.modifier.g
    @NotNull
    /* JADX INFO: renamed from: set$ui_release, reason: merged with bridge method [inline-methods] */
    public <T> Void mo3047set$ui_release(@NotNull c cVar, T t10) {
        throw new IllegalStateException("");
    }
}
