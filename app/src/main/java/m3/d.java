package m3;

import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b, x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33049a;

    public /* synthetic */ d(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
    public static /* synthetic */ d m5286copy0680j_4$default(d dVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = dVar.f33049a;
        }
        return dVar.m5287copy0680j_4(f10);
    }

    @NotNull
    /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
    public final d m5287copy0680j_4(float f10) {
        return new d(f10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && o4.i.m5607equalsimpl0(this.f33049a, ((d) obj).f33049a);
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

    @Override // androidx.compose.ui.platform.x1
    public /* bridge */ /* synthetic */ Object getValueOverride() {
        return o4.i.m5600boximpl(m5288getValueOverrideD9Ej5fM());
    }

    /* JADX INFO: renamed from: getValueOverride-D9Ej5fM, reason: not valid java name */
    public float m5288getValueOverrideD9Ej5fM() {
        return this.f33049a;
    }

    public int hashCode() {
        return o4.i.m5608hashCodeimpl(this.f33049a);
    }

    @Override // m3.b
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public float mo5284toPxTmRCtEA(long j10, @NotNull o4.e eVar) {
        return eVar.mo29toPx0680j_4(this.f33049a);
    }

    @NotNull
    public String toString() {
        return "CornerSize(size = " + this.f33049a + ".dp)";
    }

    public d(float f10) {
        this.f33049a = f10;
    }
}
