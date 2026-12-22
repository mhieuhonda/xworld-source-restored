package androidx.compose.ui;

import androidx.compose.ui.m;
import androidx.compose.ui.platform.y1;
import androidx.compose.ui.platform.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class f extends z1 implements m.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ub.n f8486c;

    public f(@NotNull Function1<? super y1, Unit> function1, @NotNull ub.n nVar) {
        super(function1);
        this.f8486c = nVar;
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return n.a(this, function1);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return n.b(this, function1);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return n.d(this, obj, function2);
    }

    @NotNull
    public final ub.n getFactory() {
        return this.f8486c;
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ m then(@NotNull m mVar) {
        return l.a(this, mVar);
    }
}
