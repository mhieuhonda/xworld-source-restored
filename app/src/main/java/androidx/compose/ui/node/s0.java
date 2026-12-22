package androidx.compose.ui.node;

import androidx.compose.ui.m;
import androidx.compose.ui.platform.h5;
import androidx.compose.ui.platform.x1;
import androidx.compose.ui.platform.y1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s0 implements m.b, x1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y1 f9662a;

    public final y1 a() {
        y1 y1Var = this.f9662a;
        if (y1Var != null) {
            return y1Var;
        }
        y1 y1Var2 = new y1();
        y1Var2.setName(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        inspectableProperties(y1Var2);
        this.f9662a = y1Var2;
        return y1Var2;
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return androidx.compose.ui.n.a(this, function1);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return androidx.compose.ui.n.b(this, function1);
    }

    @NotNull
    public abstract m.c create();

    public abstract boolean equals(Object obj);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.d(this, obj, function2);
    }

    @Override // androidx.compose.ui.platform.x1
    @NotNull
    public final Sequence<h5> getInspectableElements() {
        return a().getProperties();
    }

    @Override // androidx.compose.ui.platform.x1
    public final String getNameFallback() {
        return a().getName();
    }

    @Override // androidx.compose.ui.platform.x1
    public final Object getValueOverride() {
        return a().getValue();
    }

    public abstract int hashCode();

    public void inspectableProperties(@NotNull y1 y1Var) {
        androidx.compose.ui.b.tryPopulateReflectively(y1Var, this);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }

    public abstract void update(@NotNull m.c cVar);
}
