package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class MultiBrowseCarouselStrategy extends CarouselStrategy {
    private final boolean forceCompactArrangement;
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {1, 0};
    private static final int[] MEDIUM_COUNTS_COMPACT = {0};

    public MultiBrowseCarouselStrategy() {
        this(false);
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    @NonNull
    public KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view) {
        float containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        float f10 = containerHeight;
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carousel.isHorizontal()) {
            f11 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f12 = f11;
        float smallSizeMin = CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f12;
        float smallSizeMax = CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f12;
        float fMin = Math.min(measuredHeight + f12, f10);
        float fClamp = z4.a.clamp((measuredHeight / 3.0f) + f12, CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f12, CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f12);
        float f13 = (fMin + fClamp) / 2.0f;
        int[] iArr = SMALL_COUNTS;
        int[] iArr2 = this.forceCompactArrangement ? MEDIUM_COUNTS_COMPACT : MEDIUM_COUNTS;
        int iMax = (int) Math.max(1.0d, Math.floor(((f10 - (CarouselStrategyHelper.maxValue(iArr2) * f13)) - (CarouselStrategyHelper.maxValue(iArr) * smallSizeMax)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        return CarouselStrategyHelper.createLeftAlignedKeylineState(view.getContext(), f12, f10, Arrangement.findLowestCostArrangement(f10, fClamp, smallSizeMin, smallSizeMax, iArr, f13, iArr2, fMin, iArr3));
    }

    public MultiBrowseCarouselStrategy(boolean z10) {
        this.forceCompactArrangement = z10;
    }
}
