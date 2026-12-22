package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a0 {
    Object animateScrollBy(float f10, @NotNull kotlin.coroutines.e<? super Unit> eVar);

    @NotNull
    androidx.compose.ui.semantics.b collectionInfo();

    boolean getCanScrollForward();

    int getFirstVisibleItemIndex();

    int getFirstVisibleItemScrollOffset();

    float pseudoMaxScrollOffset();

    float pseudoScrollOffset();

    Object scrollToItem(int i10, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
