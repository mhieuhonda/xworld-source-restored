package m3;

import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.x1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements b, x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33051a;

    public f(float f10) {
        this.f33051a = f10;
        if (f10 < 0.0f || f10 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    public static /* synthetic */ f copy$default(f fVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fVar.f33051a;
        }
        return fVar.copy(f10);
    }

    @NotNull
    public final f copy(float f10) {
        return new f(f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f33051a, ((f) obj).f33051a) == 0;
    }

    @Override // androidx.compose.ui.platform.x1
    @NotNull
    public /* bridge */ /* synthetic */ Sequence getInspectableElements() {
        return w1.a(this);
    }

    @Override // androidx.compose.ui.platform.x1
    public /* bridge */ /* synthetic */ String getNameFallback() {
        return w1.b(this);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f33051a);
    }

    @Override // m3.b
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public float mo5284toPxTmRCtEA(long j10, @NotNull o4.e eVar) {
        return l.m6915getMinDimensionimpl(j10) * (this.f33051a / 100.0f);
    }

    @NotNull
    public String toString() {
        return "CornerSize(size = " + this.f33051a + "%)";
    }

    @Override // androidx.compose.ui.platform.x1
    @NotNull
    public String getValueOverride() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33051a);
        sb2.append('%');
        return sb2.toString();
    }
}
