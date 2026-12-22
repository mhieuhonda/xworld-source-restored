package com.google.android.material.carousel;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.R;
import com.google.android.material.carousel.KeylineState;

/* JADX INFO: loaded from: classes4.dex */
final class CarouselStrategyHelper {
    private CarouselStrategyHelper() {
    }

    public static KeylineState createLeftAlignedKeylineState(@NonNull Context context, float f10, float f11, @NonNull Arrangement arrangement) {
        float extraSmallSize = getExtraSmallSize(context) + f10;
        float f12 = extraSmallSize / 2.0f;
        float f13 = 0.0f - f12;
        float f14 = (arrangement.largeSize / 2.0f) + 0.0f;
        float fMax = Math.max(0, arrangement.largeCount - 1);
        float f15 = arrangement.largeSize;
        float f16 = (fMax * f15) + f14;
        float f17 = (f15 / 2.0f) + f16;
        int i10 = arrangement.mediumCount;
        if (i10 > 0) {
            f16 = (arrangement.mediumSize / 2.0f) + f17;
        }
        if (i10 > 0) {
            f17 = (arrangement.mediumSize / 2.0f) + f16;
        }
        float f18 = arrangement.smallCount > 0 ? f17 + (arrangement.smallSize / 2.0f) : f16;
        float f19 = f11 + f12;
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(extraSmallSize, f15, f10);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(arrangement.smallSize, arrangement.largeSize, f10);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(arrangement.mediumSize, arrangement.largeSize, f10);
        KeylineState.Builder builderAddKeylineRange = new KeylineState.Builder(arrangement.largeSize).addKeyline(f13, childMaskPercentage, extraSmallSize).addKeylineRange(f14, 0.0f, arrangement.largeSize, arrangement.largeCount, true);
        if (arrangement.mediumCount > 0) {
            builderAddKeylineRange.addKeyline(f16, childMaskPercentage3, arrangement.mediumSize);
        }
        int i11 = arrangement.smallCount;
        if (i11 > 0) {
            builderAddKeylineRange.addKeylineRange(f18, childMaskPercentage2, arrangement.smallSize, i11);
        }
        builderAddKeylineRange.addKeyline(f19, childMaskPercentage, extraSmallSize);
        return builderAddKeylineRange.build();
    }

    public static float getExtraSmallSize(@NonNull Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_gone_size);
    }

    public static float getSmallSizeMax(@NonNull Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
    }

    public static float getSmallSizeMin(@NonNull Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
    }

    public static int maxValue(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }
}
