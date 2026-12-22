package pro.xworld.app.ui.main;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.net.bean.StoreBanner;
import pro.xworld.app.views.IndicatorView;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u0019\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lpro/xworld/app/ui/main/HomeBannerViewPager;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lpro/xworld/app/net/bean/StoreBanner;", "mediaList", "", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Ljava/util/List;)V", "delayNext", "()V", "cancelDelayNext", "", "isShowed", "()Z", "nextPage", "onDetachedFromWindow", "b", "needCheckWindow", "c", "(Z)Z", "Landroidx/viewpager/widget/ViewPager;", "a", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Lpro/xworld/app/views/IndicatorView;", "Lpro/xworld/app/views/IndicatorView;", "indicatorView", "Lpro/xworld/app/ui/main/k0;", "Lpro/xworld/app/ui/main/k0;", "mPagerAdapter", "Lpro/xworld/app/ui/main/da;", "d", "Lpro/xworld/app/ui/main/da;", "handler", "e", "Z", "Landroid/graphics/Rect;", "f", "Landroid/graphics/Rect;", "rect", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HomeBannerViewPager extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ViewPager viewPager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public IndicatorView indicatorView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public k0 mPagerAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final da handler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean isShowed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Rect rect;

    public static final class a implements ViewPager.j {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            IndicatorView indicatorView = HomeBannerViewPager.this.indicatorView;
            if (indicatorView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
                indicatorView = null;
            }
            indicatorView.changeIndicator(i10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeBannerViewPager(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ boolean d(HomeBannerViewPager homeBannerViewPager, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return homeBannerViewPager.c(z10);
    }

    public static final boolean e(HomeBannerViewPager homeBannerViewPager, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            homeBannerViewPager.cancelDelayNext();
            return false;
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return false;
        }
        homeBannerViewPager.delayNext();
        return false;
    }

    public final void b() {
        View.inflate(getContext(), R$layout.layout_banner_viewpager, this);
        View viewFindViewById = findViewById(R$id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPager = (ViewPager) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.indicatorView = (IndicatorView) viewFindViewById2;
    }

    public final boolean c(boolean needCheckWindow) {
        if (needCheckWindow && (getWindowVisibility() != 0 || !hasWindowFocus())) {
            return false;
        }
        this.rect.setEmpty();
        return getLocalVisibleRect(this.rect) && getVisibility() == 0;
    }

    public final void cancelDelayNext() {
        this.handler.removeMessages(1);
    }

    public final void delayNext() {
        cancelDelayNext();
        this.handler.sendEmptyMessageDelayed(1, 5000L);
    }

    /* JADX INFO: renamed from: isShowed, reason: from getter */
    public final boolean getIsShowed() {
        return this.isShowed;
    }

    public final void nextPage() {
        ViewPager viewPager = null;
        if (d(this, false, 1, null)) {
            ViewPager viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            androidx.viewpager.widget.a adapter = viewPager2.getAdapter();
            if (adapter != null) {
                int count = adapter.getCount();
                ViewPager viewPager3 = this.viewPager;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager3 = null;
                }
                int currentItem = (viewPager3.getCurrentItem() + 1) % count;
                ViewPager viewPager4 = this.viewPager;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager = viewPager4;
                }
                viewPager.setCurrentItem(currentItem, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelDelayNext();
    }

    public final void show(@NotNull List<StoreBanner> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        this.mPagerAdapter = new k0(mediaList);
        ViewPager viewPager = this.viewPager;
        IndicatorView indicatorView = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setAdapter(this.mPagerAdapter);
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.addOnPageChangeListener(new a());
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.setOnTouchListener(new View.OnTouchListener() { // from class: pro.xworld.app.ui.main.i0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return HomeBannerViewPager.e(this.f39443a, view, motionEvent);
            }
        });
        IndicatorView indicatorView2 = this.indicatorView;
        if (indicatorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
            indicatorView2 = null;
        }
        indicatorView2.initIndicatorCount(mediaList.size());
        IndicatorView indicatorView3 = this.indicatorView;
        if (indicatorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
            indicatorView3 = null;
        }
        indicatorView3.changeIndicator(0);
        IndicatorView indicatorView4 = this.indicatorView;
        if (indicatorView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
        } else {
            indicatorView = indicatorView4;
        }
        indicatorView.setVisibility(mediaList.size() <= 1 ? 8 : 0);
        delayNext();
        this.isShowed = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeBannerViewPager(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeBannerViewPager(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.handler = new da(this);
        this.rect = new Rect();
        b();
    }

    public /* synthetic */ HomeBannerViewPager(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
