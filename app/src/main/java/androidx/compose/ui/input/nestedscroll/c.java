package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    @NotNull
    public static final m nestedScroll(@NotNull m mVar, @NotNull b bVar, NestedScrollDispatcher nestedScrollDispatcher) {
        return mVar.then(new NestedScrollElement(bVar, nestedScrollDispatcher));
    }

    public static /* synthetic */ m nestedScroll$default(m mVar, b bVar, NestedScrollDispatcher nestedScrollDispatcher, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nestedScrollDispatcher = null;
        }
        return nestedScroll(mVar, bVar, nestedScrollDispatcher);
    }
}
