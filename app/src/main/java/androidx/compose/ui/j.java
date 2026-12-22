package androidx.compose.ui;

import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f9273g;

    public j(@NotNull String str, Object obj, Object obj2, Object obj3, @NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        super(function1, nVar);
        this.f9270d = str;
        this.f9271e = obj;
        this.f9272f = obj2;
        this.f9273g = obj3;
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
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f9270d, jVar.f9270d) && Intrinsics.areEqual(this.f9271e, jVar.f9271e) && Intrinsics.areEqual(this.f9272f, jVar.f9272f) && Intrinsics.areEqual(this.f9273g, jVar.f9273g);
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
        return this.f9270d;
    }

    public final Object getKey1() {
        return this.f9271e;
    }

    public final Object getKey2() {
        return this.f9272f;
    }

    public final Object getKey3() {
        return this.f9273g;
    }

    public int hashCode() {
        int iHashCode = this.f9270d.hashCode() * 31;
        Object obj = this.f9271e;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f9272f;
        int iHashCode3 = (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object obj3 = this.f9273g;
        return iHashCode3 + (obj3 != null ? obj3.hashCode() : 0);
    }

    @Override // androidx.compose.ui.f, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ m then(@NotNull m mVar) {
        return l.a(this, mVar);
    }
}
