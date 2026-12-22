package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f5465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5466b = o4.c.Constraints$default(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f5468d;

    public c(@NotNull Function2<? super o4.e, ? super o4.b, y> function2) {
        this.f5465a = function2;
    }

    @Override // androidx.compose.foundation.lazy.grid.z
    @NotNull
    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public y mo706invoke0kLqBqw(@NotNull o4.e eVar, long j10) {
        if (this.f5468d != null && o4.b.m5576equalsimpl0(this.f5466b, j10) && this.f5467c == eVar.getDensity()) {
            y yVar = this.f5468d;
            Intrinsics.checkNotNull(yVar);
            return yVar;
        }
        this.f5466b = j10;
        this.f5467c = eVar.getDensity();
        y yVar2 = (y) this.f5465a.invoke(eVar, o4.b.m5571boximpl(j10));
        this.f5468d = yVar2;
        return yVar2;
    }
}
