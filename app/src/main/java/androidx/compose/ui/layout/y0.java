package androidx.compose.ui.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    @NotNull
    public static final androidx.compose.ui.m onGloballyPositioned(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super s, Unit> function1) {
        return mVar.then(new OnGloballyPositionedElement(function1));
    }
}
