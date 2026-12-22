package net.mikaelzero.mojito.interfaces;

import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes7.dex */
public interface IIndicator {
    void attach(FrameLayout frameLayout);

    void fingerRelease(boolean z10, boolean z11);

    void move(float f10, float f11);

    void onShow(ViewPager viewPager);
}
