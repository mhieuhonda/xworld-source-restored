package androidx.compose.foundation.text.selection;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface u {
    @NotNull
    Map<Long, l> createSubSelections(@NotNull l lVar);

    void forEachMiddleInfo(@NotNull Function1<? super k, Unit> function1);

    @NotNull
    CrossStatus getCrossStatus();

    @NotNull
    k getCurrentInfo();

    @NotNull
    k getEndInfo();

    int getEndSlot();

    @NotNull
    k getFirstInfo();

    @NotNull
    k getLastInfo();

    l getPreviousSelection();

    int getSize();

    @NotNull
    k getStartInfo();

    int getStartSlot();

    boolean isStartHandle();

    boolean shouldRecomputeSelection(u uVar);
}
