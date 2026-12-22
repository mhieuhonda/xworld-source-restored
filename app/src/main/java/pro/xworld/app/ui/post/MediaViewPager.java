package pro.xworld.app.ui.post;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$id;
import pro.xworld.app.R$layout;
import pro.xworld.app.net.bean.PostMedia;
import pro.xworld.app.views.IndicatorView;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lpro/xworld/app/ui/post/MediaViewPager;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lpro/xworld/app/net/bean/PostMedia;", "mediaList", "", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Ljava/util/List;)V", "a", "()V", "Landroidx/viewpager/widget/ViewPager;", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Lpro/xworld/app/views/IndicatorView;", "b", "Lpro/xworld/app/views/IndicatorView;", "indicatorView", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "tvIndicatorView", "Lpro/xworld/app/ui/post/d;", "d", "Lpro/xworld/app/ui/post/d;", "mPagerAdapter", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaViewPager extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ViewPager viewPager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public IndicatorView indicatorView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public TextView tvIndicatorView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public d mPagerAdapter;

    public static final class a implements ViewPager.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f40099b;

        public a(List list) {
            this.f40099b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            IndicatorView indicatorView = MediaViewPager.this.indicatorView;
            TextView textView = null;
            if (indicatorView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
                indicatorView = null;
            }
            indicatorView.changeIndicator(i10);
            TextView textView2 = MediaViewPager.this.tvIndicatorView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvIndicatorView");
            } else {
                textView = textView2;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10 + 1);
            sb2.append('/');
            sb2.append(this.f40099b.size());
            textView.setText(sb2.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaViewPager(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        a();
    }

    public final void a() {
        View.inflate(getContext(), R$layout.layout_postdetail_viewpager, this);
        View viewFindViewById = findViewById(R$id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPager = (ViewPager) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.indicatorView = (IndicatorView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvIndicatorView = (TextView) viewFindViewById3;
    }

    public final void show(@NotNull List<PostMedia> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        this.mPagerAdapter = new d(mediaList);
        ViewPager viewPager = this.viewPager;
        TextView textView = null;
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
        viewPager2.addOnPageChangeListener(new a(mediaList));
        IndicatorView indicatorView = this.indicatorView;
        if (indicatorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
            indicatorView = null;
        }
        indicatorView.initIndicatorCount(mediaList.size());
        IndicatorView indicatorView2 = this.indicatorView;
        if (indicatorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
            indicatorView2 = null;
        }
        indicatorView2.changeIndicator(0);
        IndicatorView indicatorView3 = this.indicatorView;
        if (indicatorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorView");
            indicatorView3 = null;
        }
        indicatorView3.setVisibility(mediaList.size() > 1 ? 0 : 8);
        TextView textView2 = this.tvIndicatorView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvIndicatorView");
            textView2 = null;
        }
        textView2.setVisibility(mediaList.size() <= 1 ? 8 : 0);
        TextView textView3 = this.tvIndicatorView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvIndicatorView");
        } else {
            textView = textView3;
        }
        textView.setText("1/" + mediaList.size());
    }
}
