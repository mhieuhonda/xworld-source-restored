package androidx.compose.material3.pulltorefresh;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void endRefresh();

    @NotNull
    androidx.compose.ui.input.nestedscroll.b getNestedScrollConnection();

    float getPositionalThreshold();

    float getProgress();

    float getVerticalOffset();

    boolean isRefreshing();

    void setNestedScrollConnection(@NotNull androidx.compose.ui.input.nestedscroll.b bVar);

    void startRefresh();
}
