package androidx.compose.ui;

import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9109f;

    public i(@NotNull String str, Object obj, Object obj2, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        super(function1, nVar);
        this.f9107d = str;
        this.f9108e = obj;
        this.f9109f = obj2;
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
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f9107d, iVar.f9107d) && Intrinsics.areEqual(this.f9108e, iVar.f9108e) && Intrinsics.areEqual(this.f9109f, iVar.f9109f);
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
        return this.f9107d;
    }

    public final Object getKey1() {
        return this.f9108e;
    }

    public final Object getKey2() {
        return this.f9109f;
    }

    public int hashCode() {
        int iHashCode = this.f9107d.hashCode() * 31;
        Object obj = this.f9108e;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f9109f;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ m then(@NotNull m mVar) {
        return l.a(this, mVar);
    }
}
