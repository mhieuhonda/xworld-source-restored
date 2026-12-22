package androidx.compose.material3;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f7472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f7473b;

    /* JADX WARN: Multi-variable type inference failed */
    public i3() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return Intrinsics.areEqual(getActiveRange(), i3Var.getActiveRange()) && Arrays.equals(getTickFractions(), i3Var.getTickFractions());
    }

    @NotNull
    public final yb.d getActiveRange() {
        return (yb.d) this.f7472a.getValue();
    }

    @NotNull
    public final float[] getTickFractions() {
        return (float[]) this.f7473b.getValue();
    }

    public int hashCode() {
        return (getActiveRange().hashCode() * 31) + Arrays.hashCode(getTickFractions());
    }

    public final void setActiveRange$material3_release(@NotNull yb.d dVar) {
        this.f7472a.setValue(dVar);
    }

    public final void setTickFractions$material3_release(@NotNull float[] fArr) {
        this.f7473b.setValue(fArr);
    }

    public i3(@NotNull yb.d dVar, @NotNull float[] fArr) {
        this.f7472a = androidx.compose.runtime.j3.mutableStateOf$default(dVar, null, 2, null);
        this.f7473b = androidx.compose.runtime.j3.mutableStateOf$default(fArr, null, 2, null);
    }

    public /* synthetic */ i3(yb.d dVar, float[] fArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? yb.m.rangeTo(0.0f, 1.0f) : dVar, (i10 & 2) != 0 ? new float[0] : fArr);
    }
}
