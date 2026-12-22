package jd;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import net.mikaelzero.mojito.interfaces.OnMojitoViewCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void backToNormal();

    void beginBackToMin(boolean z10);

    boolean dispatchTouchEvent(boolean z10, boolean z11, boolean z12, boolean z13);

    void dragging(int i10, int i11, float f10);

    @NotNull
    RectF getDisplayRect();

    void init(@NotNull Context context, @NotNull String str, String str2, OnMojitoViewCallback onMojitoViewCallback);

    boolean isLongImage(int i10, int i11);

    void loadAnimFinish();

    boolean needReBuildSize();

    void onLongTapCallback(@NotNull g gVar);

    void onTapCallback(@NotNull h hVar);

    void pageChange(boolean z10);

    @NotNull
    View providerRealView();

    @NotNull
    View providerView();

    boolean useTransitionApi();
}
