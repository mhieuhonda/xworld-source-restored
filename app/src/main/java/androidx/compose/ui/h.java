package androidx.compose.ui;

import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9106e;

    public h(@NotNull String str, Object obj, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        super(function1, nVar);
        this.f9105d = str;
        this.f9106e = obj;
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return n.a(this, function1);
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return n.b(this, function1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f9105d, hVar.f9105d) && Intrinsics.areEqual(this.f9106e, hVar.f9106e);
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return n.d(this, obj, function2);
    }

    @NotNull
    public final String getFqName() {
        return this.f9105d;
    }

    public final Object getKey1() {
        return this.f9106e;
    }

    public int hashCode() {
        int iHashCode = this.f9105d.hashCode() * 31;
        Object obj = this.f9106e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ m then(@NotNull m mVar) {
        return l.a(this, mVar);
    }
}
