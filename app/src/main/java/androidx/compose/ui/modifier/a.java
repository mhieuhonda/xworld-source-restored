package androidx.compose.ui.modifier;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f9438a;

    public a(@NotNull l lVar) {
        super(null);
        this.f9438a = lVar;
    }

    @Override // androidx.compose.ui.modifier.g
    public boolean contains$ui_release(@NotNull c cVar) {
        return cVar == this.f9438a.getKey();
    }

    @Override // androidx.compose.ui.modifier.g
    public <T> T get$ui_release(@NotNull c cVar) {
        if (cVar == this.f9438a.getKey()) {
            return (T) this.f9438a.getValue();
        }
        throw new IllegalStateException("Check failed.");
    }

    @NotNull
    public final l getElement() {
        return this.f9438a;
    }

    @Override // androidx.compose.ui.modifier.g
    /* JADX INFO: renamed from: set$ui_release */
    public <T> void mo3047set$ui_release(@NotNull c cVar, T t10) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    public final void setElement(@NotNull l lVar) {
        this.f9438a = lVar;
    }
}
