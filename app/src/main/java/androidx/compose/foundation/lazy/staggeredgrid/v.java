package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f5817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5818b = o4.c.Constraints$default(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f5820d;

    public v(@NotNull Function2<? super o4.e, ? super o4.b, w> function2) {
        this.f5817a = function2;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.b
    @NotNull
    /* JADX INFO: renamed from: invoke-0kLqBqw */
    public w mo757invoke0kLqBqw(@NotNull o4.e eVar, long j10) {
        if (this.f5820d != null && o4.b.m5576equalsimpl0(this.f5818b, j10) && this.f5819c == eVar.getDensity()) {
            w wVar = this.f5820d;
            Intrinsics.checkNotNull(wVar);
            return wVar;
        }
        this.f5818b = j10;
        this.f5819c = eVar.getDensity();
        w wVar2 = (w) this.f5817a.invoke(eVar, o4.b.m5571boximpl(j10));
        this.f5820d = wVar2;
        return wVar2;
    }
}
