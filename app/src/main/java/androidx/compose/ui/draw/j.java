package androidx.compose.ui.draw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f8477a;

    public j(@NotNull Function1<? super a4.d, Unit> function1) {
        this.f8477a = function1;
    }

    @NotNull
    public final Function1<a4.d, Unit> getBlock$ui_release() {
        return this.f8477a;
    }

    public final void setBlock$ui_release(@NotNull Function1<? super a4.d, Unit> function1) {
        this.f8477a = function1;
    }
}
