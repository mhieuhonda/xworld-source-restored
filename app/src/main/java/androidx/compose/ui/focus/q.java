package androidx.compose.ui.focus;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q extends m.c implements o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r f8540n;

    public q(@NotNull r rVar) {
        this.f8540n = rVar;
    }

    @Override // androidx.compose.ui.focus.o
    public void applyFocusProperties(@NotNull m mVar) {
        this.f8540n.apply(mVar);
    }

    @NotNull
    public final r getFocusPropertiesScope() {
        return this.f8540n;
    }

    public final void setFocusPropertiesScope(@NotNull r rVar) {
        this.f8540n = rVar;
    }
}
