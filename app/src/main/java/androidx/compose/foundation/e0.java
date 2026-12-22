package androidx.compose.foundation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements androidx.compose.ui.draw.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f4791a;

    public e0(@NotNull d0 d0Var) {
        this.f4791a = d0Var;
    }

    @Override // androidx.compose.ui.draw.h, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return androidx.compose.ui.n.a(this, function1);
    }

    @Override // androidx.compose.ui.draw.h, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return androidx.compose.ui.n.b(this, function1);
    }

    @Override // androidx.compose.ui.draw.h
    public void draw(@NotNull a4.d dVar) {
        this.f4791a.drawIndication(dVar);
    }

    @Override // androidx.compose.ui.draw.h, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.draw.h, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.d(this, obj, function2);
    }

    @NotNull
    public final d0 getIndicationInstance() {
        return this.f4791a;
    }

    @Override // androidx.compose.ui.draw.h, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }
}
