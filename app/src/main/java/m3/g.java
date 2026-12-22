package m3;

import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.x1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b, x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33052a;

    public g(float f10) {
        this.f33052a = f10;
    }

    public static /* synthetic */ g copy$default(g gVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = gVar.f33052a;
        }
        return gVar.copy(f10);
    }

    @NotNull
    public final g copy(float f10) {
        return new g(f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Float.compare(this.f33052a, ((g) obj).f33052a) == 0;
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
        return Float.floatToIntBits(this.f33052a);
    }

    @Override // m3.b
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public float mo5284toPxTmRCtEA(long j10, @NotNull o4.e eVar) {
        return this.f33052a;
    }

    @NotNull
    public String toString() {
        return "CornerSize(size = " + this.f33052a + ".px)";
    }

    @Override // androidx.compose.ui.platform.x1
    @NotNull
    public String getValueOverride() {
        return this.f33052a + "px";
    }
}
