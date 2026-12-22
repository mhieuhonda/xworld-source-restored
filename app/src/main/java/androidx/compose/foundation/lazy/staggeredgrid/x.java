package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.c;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.c f5823a;

    public x(@NotNull androidx.compose.foundation.lazy.layout.c cVar) {
        this.f5823a = cVar;
    }

    @NotNull
    public final androidx.compose.foundation.lazy.layout.c getIntervals() {
        return this.f5823a;
    }

    public final boolean isFullSpan(int i10) {
        if (i10 >= 0 && i10 < this.f5823a.getSize()) {
            c.a aVar = this.f5823a.get(i10);
            Function1<Integer, a0> span = ((e) aVar.getValue()).getSpan();
            int startIndex = i10 - aVar.getStartIndex();
            if (span != null && span.invoke(Integer.valueOf(startIndex)) == a0.Companion.getFullLine()) {
                return true;
            }
        }
        return false;
    }
}
