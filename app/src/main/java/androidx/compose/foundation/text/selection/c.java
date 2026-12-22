package androidx.compose.foundation.text.selection;

import androidx.compose.ui.platform.n5;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n5 f6345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.z f6347c;

    public c(@NotNull n5 n5Var) {
        this.f6345a = n5Var;
    }

    public final int getClicks() {
        return this.f6346b;
    }

    public final androidx.compose.ui.input.pointer.z getPrevClick() {
        return this.f6347c;
    }

    public final boolean positionIsTolerable(@NotNull androidx.compose.ui.input.pointer.z zVar, @NotNull androidx.compose.ui.input.pointer.z zVar2) {
        return ((double) z3.f.m6845getDistanceimpl(z3.f.m6851minusMKHz9U(zVar2.m2962getPositionF1C5BW0(), zVar.m2962getPositionF1C5BW0()))) < 100.0d;
    }

    public final void setClicks(int i10) {
        this.f6346b = i10;
    }

    public final void setPrevClick(androidx.compose.ui.input.pointer.z zVar) {
        this.f6347c = zVar;
    }

    public final boolean timeIsTolerable(@NotNull androidx.compose.ui.input.pointer.z zVar, @NotNull androidx.compose.ui.input.pointer.z zVar2) {
        return zVar2.getUptimeMillis() - zVar.getUptimeMillis() < this.f6345a.getDoubleTapTimeoutMillis();
    }

    public final void update(@NotNull androidx.compose.ui.input.pointer.q qVar) {
        androidx.compose.ui.input.pointer.z zVar = this.f6347c;
        androidx.compose.ui.input.pointer.z zVar2 = qVar.getChanges().get(0);
        if (zVar != null && timeIsTolerable(zVar, zVar2) && positionIsTolerable(zVar, zVar2)) {
            this.f6346b++;
        } else {
            this.f6346b = 1;
        }
        this.f6347c = zVar2;
    }
}
