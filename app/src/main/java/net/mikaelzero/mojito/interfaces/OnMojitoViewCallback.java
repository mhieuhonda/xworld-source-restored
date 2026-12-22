package net.mikaelzero.mojito.interfaces;

import net.mikaelzero.mojito.MojitoView;

/* JADX INFO: loaded from: classes7.dex */
public interface OnMojitoViewCallback {
    void onDrag(MojitoView mojitoView, float f10, float f11);

    void onLock(boolean z10);

    void onLongImageMove(float f10);

    void onMojitoViewFinish();

    void onRelease(boolean z10, boolean z11);

    void showFinish(MojitoView mojitoView, boolean z10);
}
