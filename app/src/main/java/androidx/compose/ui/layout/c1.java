package androidx.compose.ui.layout;

import androidx.compose.ui.platform.y1;
import androidx.compose.ui.platform.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends z1 implements b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f9379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9380d;

    public c1(@NotNull Function1<? super o4.u, Unit> function1, @NotNull Function1<? super y1, Unit> function12) {
        super(function12);
        this.f9379c = function1;
        this.f9380d = o4.v.IntSize(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // androidx.compose.ui.layout.b1, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return androidx.compose.ui.n.a(this, function1);
    }

    @Override // androidx.compose.ui.layout.b1, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return androidx.compose.ui.n.b(this, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            return Intrinsics.areEqual(this.f9379c, ((c1) obj).f9379c);
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.b1, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.layout.b1, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.d(this, obj, function2);
    }

    @NotNull
    public final Function1<o4.u, Unit> getOnSizeChanged() {
        return this.f9379c;
    }

    public int hashCode() {
        return this.f9379c.hashCode();
    }

    @Override // androidx.compose.ui.layout.b1
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public void mo2991onRemeasuredozmzZPI(long j10) {
        if (o4.u.m5760equalsimpl0(this.f9380d, j10)) {
            return;
        }
        this.f9379c.invoke(o4.u.m5754boximpl(j10));
        this.f9380d = j10;
    }

    @Override // androidx.compose.ui.layout.b1, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }
}
