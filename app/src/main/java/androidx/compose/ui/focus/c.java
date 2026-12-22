package androidx.compose.ui.focus;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c extends m.c implements e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f8526n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public v f8527o;

    public c(@NotNull Function1<? super v, Unit> function1) {
        this.f8526n = function1;
    }

    @NotNull
    public final Function1<v, Unit> getOnFocusChanged() {
        return this.f8526n;
    }

    @Override // androidx.compose.ui.focus.e
    public void onFocusEvent(@NotNull v vVar) {
        if (Intrinsics.areEqual(this.f8527o, vVar)) {
            return;
        }
        this.f8527o = vVar;
        this.f8526n.invoke(vVar);
    }

    public final void setOnFocusChanged(@NotNull Function1<? super v, Unit> function1) {
        this.f8526n = function1;
    }
}
