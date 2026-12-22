package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class FocusedBoundsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.modifier.o f4700a = androidx.compose.ui.modifier.f.modifierLocalOf(new Function0<Function1<? super androidx.compose.ui.layout.s, ? extends Unit>>() { // from class: androidx.compose.foundation.FocusedBoundsKt$ModifierLocalFocusedBoundsObserver$1
        @Override // kotlin.jvm.functions.Function0
        public final Function1<? super androidx.compose.ui.layout.s, ? extends Unit> invoke() {
            return null;
        }
    });

    @NotNull
    public static final androidx.compose.ui.modifier.o getModifierLocalFocusedBoundsObserver() {
        return f4700a;
    }

    @NotNull
    public static final androidx.compose.ui.m onFocusedBoundsChanged(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super androidx.compose.ui.layout.s, Unit> function1) {
        return mVar.then(new FocusedBoundsObserverElement(function1));
    }
}
