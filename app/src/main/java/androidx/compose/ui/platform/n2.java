package androidx.compose.ui.platform;

import android.view.View;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface n2 extends l2, CoroutineScope {
    @Override // androidx.compose.ui.platform.l2
    @NotNull
    /* synthetic */ View getView();

    @Override // androidx.compose.ui.platform.l2
    /* synthetic */ Object startInputMethod(@NotNull j2 j2Var, @NotNull kotlin.coroutines.e eVar);
}
