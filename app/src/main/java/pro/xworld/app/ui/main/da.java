package pro.xworld.app.ui.main;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class da extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f39283a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(@NotNull HomeBannerViewPager viewPager) {
        super(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.f39283a = new WeakReference(viewPager);
    }

    @Override // android.os.Handler
    public void handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        if (msg.what == 1) {
            HomeBannerViewPager homeBannerViewPager = (HomeBannerViewPager) this.f39283a.get();
            if (homeBannerViewPager != null) {
                homeBannerViewPager.delayNext();
            }
            HomeBannerViewPager homeBannerViewPager2 = (HomeBannerViewPager) this.f39283a.get();
            if (homeBannerViewPager2 != null) {
                homeBannerViewPager2.nextPage();
            }
        }
    }
}
