package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class HeroCarouselStrategy extends CarouselStrategy {
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {0, 1};

    @Override // com.google.android.material.carousel.CarouselStrategy
    @NonNull
    public KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view) {
        int containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        float measuredWidth = view.getMeasuredWidth() * 2;
        if (carousel.isHorizontal()) {
            f10 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
            measuredWidth = view.getMeasuredHeight() * 2;
        }
        float smallSizeMin = CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f10;
        float smallSizeMax = CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f10;
        float f11 = containerHeight;
        float fMin = Math.min(measuredWidth + f10, f11);
        float fClamp = z4.a.clamp((measuredWidth / 3.0f) + f10, CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f10, CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f10);
        float f12 = (fMin + fClamp) / 2.0f;
        int iMax = (int) Math.max(1.0d, Math.floor((f11 - (CarouselStrategyHelper.maxValue(SMALL_COUNTS) * smallSizeMax)) / fMin));
        int iCeil = (((int) Math.ceil(f11 / fMin)) - iMax) + 1;
        int[] iArr = new int[iCeil];
        for (int i10 = 0; i10 < iCeil; i10++) {
            iArr[i10] = iMax + i10;
        }
        return CarouselStrategyHelper.createLeftAlignedKeylineState(view.getContext(), f10, f11, Arrangement.findLowestCostArrangement(f11, fClamp, smallSizeMin, smallSizeMax, SMALL_COUNTS, f12, MEDIUM_COUNTS, fMin, iArr));
    }
}
