package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.q1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10673a;

    public /* synthetic */ d(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    /* JADX INFO: renamed from: copy-8_81llA$default, reason: not valid java name */
    public static /* synthetic */ d m3615copy8_81llA$default(d dVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = dVar.f10673a;
        }
        return dVar.m3617copy8_81llA(j10);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name */
    public final long m3616component10d7_KjU() {
        return this.f10673a;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-8_81llA, reason: not valid java name */
    public final d m3617copy8_81llA(long j10) {
        return new d(j10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && b2.m2314equalsimpl0(this.f10673a, ((d) obj).f10673a);
    }

    @Override // androidx.compose.ui.text.style.m
    public float getAlpha() {
        return b2.m2315getAlphaimpl(mo3614getColor0d7_KjU());
    }

    @Override // androidx.compose.ui.text.style.m
    public q1 getBrush() {
        return null;
    }

    @Override // androidx.compose.ui.text.style.m
    /* JADX INFO: renamed from: getColor-0d7_KjU */
    public long mo3614getColor0d7_KjU() {
        return this.f10673a;
    }

    /* JADX INFO: renamed from: getValue-0d7_KjU, reason: not valid java name */
    public final long m3618getValue0d7_KjU() {
        return this.f10673a;
    }

    public int hashCode() {
        return b2.m2320hashCodeimpl(this.f10673a);
    }

    @Override // androidx.compose.ui.text.style.m
    @NotNull
    public /* bridge */ /* synthetic */ m merge(@NotNull m mVar) {
        return TextForegroundStyle$CC.a(this, mVar);
    }

    @Override // androidx.compose.ui.text.style.m
    @NotNull
    public /* bridge */ /* synthetic */ m takeOrElse(@NotNull Function0 function0) {
        return TextForegroundStyle$CC.b(this, function0);
    }

    @NotNull
    public String toString() {
        return "ColorStyle(value=" + ((Object) b2.m2321toStringimpl(this.f10673a)) + ')';
    }

    public d(long j10) {
        this.f10673a = j10;
        if (j10 == b2.Companion.m2349getUnspecified0d7_KjU()) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }
}
