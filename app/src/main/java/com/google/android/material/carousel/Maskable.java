package com.google.android.material.carousel;

import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
interface Maskable {
    @NonNull
    RectF getMaskRectF();

    @Deprecated
    float getMaskXPercentage();

    void setMaskRectF(@NonNull RectF rectF);

    @Deprecated
    void setMaskXPercentage(float f10);

    void setOnMaskChangedListener(OnMaskChangedListener onMaskChangedListener);
}
