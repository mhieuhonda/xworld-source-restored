package androidx.compose.ui.input.pointer;

import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface h0 extends m.b {
    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2);

    @NotNull
    f0 getPointerInputFilter();

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar);
}
