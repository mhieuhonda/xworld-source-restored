package pro.xworld.app.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\b\u0016\u0018\u0000 \u0084\u0001*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003:\u0002 \u0011B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u000eJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000eJ'\u0010*\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0015J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0015J\u0019\u00101\u001a\u00020\u00162\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0014¢\u0006\u0004\b3\u0010\u000eJ\u001f\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0004¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\f2\u0006\u00104\u001a\u00020\bH\u0004¢\u0006\u0004\b7\u0010\u0015J\u001b\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00108\u001a\u00020\u0016¢\u0006\u0004\b9\u0010:J\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010;\u001a\u00020\u0019¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010>\u001a\u00020\b¢\u0006\u0004\b>\u0010?J\u001b\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010@\u001a\u00020\b¢\u0006\u0004\bA\u0010?J!\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000B¢\u0006\u0004\bD\u0010EJ\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\b¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020L2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\b¢\u0006\u0004\bQ\u0010KJ\u000f\u0010R\u001a\u00020\fH\u0014¢\u0006\u0004\bR\u0010\u000eJ\u0017\u0010T\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010SH\u0014¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020\f2\u0006\u0010W\u001a\u00020VH\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\fH\u0014¢\u0006\u0004\bZ\u0010\u000eJ\u000f\u0010[\u001a\u00020\fH\u0014¢\u0006\u0004\b[\u0010\u000eJ\u000f\u0010\\\u001a\u00020\fH\u0014¢\u0006\u0004\b\\\u0010\u000eR\u0014\u0010_\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010^R\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010aR\u001e\u0010d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010cR\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010eR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020L0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010fR\u0016\u0010k\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u00109\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010jR\u0016\u0010m\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010lR\u0018\u0010>\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010v\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010qR\u0014\u0010x\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bw\u0010qR\u0016\u0010z\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010qR\"\u0010\u007f\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010j\u001a\u0004\b|\u0010\u0018\"\u0004\b}\u0010~R&\u0010\u0083\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010j\u001a\u0005\b\u0081\u0001\u0010\u0018\"\u0005\b\u0082\u0001\u0010~¨\u0006\u0085\u0001"}, d2 = {"Lpro/xworld/app/views/Banner;", o5.a.GPS_DIRECTION_TRUE, "Landroid/widget/FrameLayout;", "Landroidx/viewpager/widget/ViewPager$j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "c", "()V", "", FirebaseAnalytics.Param.ITEMS, "a", "(Ljava/util/List;)V", "startPosition", "i", "(I)V", "", "d", "()Z", "", "delay", "f", "(J)V", "h", "e", "position", "b", "(I)I", "data", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Ljava/util/List;I)V", "startAnimator", "stopAnimator", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "(IFI)V", "onPageSelected", ServerProtocol.DIALOG_PARAM_STATE, "onPageScrollStateChanged", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "onDetachedFromWindow", "what", "sendMessage", "(IJ)V", "removeMessage", "autoPlay", "isAutoPlay", "(Z)Lpro/xworld/app/views/Banner;", "turningTime", "refreshTime", "(J)Lpro/xworld/app/views/Banner;", "scrollDuration", "(I)Lpro/xworld/app/views/Banner;", "limit", "setOffscreenPageLimit", "Lpro/xworld/app/views/g0;", "holderCreator", "setHolderCreator", "(Lpro/xworld/app/views/g0;)Lpro/xworld/app/views/Banner;", "Lpro/xworld/app/views/h0;", "indicator", "setIndicator", "(Lpro/xworld/app/views/h0;)Lpro/xworld/app/views/Banner;", "bannerCount", "()I", "Landroid/view/View;", "itemView", "(I)Landroid/view/View;", "currentItemData", "()Ljava/lang/Object;", "currentPosition", "clear", "Lpro/xworld/app/views/m;", "getBannerAdapter", "()Lpro/xworld/app/views/m;", "Landroid/os/Message;", androidx.core.app.v.CATEGORY_MESSAGE, "handleMessage", "(Landroid/os/Message;)V", "startItemAnimator", "stopItemAnimator", "detachedFromWindow", "Lpro/xworld/app/views/BannerViewPager;", "Lpro/xworld/app/views/BannerViewPager;", "viewPager", "Lpro/xworld/app/views/Banner$b;", "Lpro/xworld/app/views/Banner$b;", "handler", "Lpro/xworld/app/views/m;", "bannerAdapter", "Lpro/xworld/app/views/g0;", "Ljava/util/List;", "views", "lastData", "g", "Z", "isShowed", "J", "autoTurningTime", "j", "Ljava/lang/Integer;", "k", "I", "currentPage", "l", "realCount", "m", "needCount", "n", "needPage", "o", "sidePage", "p", "getDetached", "setDetached", "(Z)V", "detached", "q", "getNeedAnimator", "setNeedAnimator", "needAnimator", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Banner.kt\npro/xworld/app/views/Banner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,567:1\n1#2:568\n*E\n"})
public class Banner<T> extends FrameLayout implements ViewPager.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final BannerViewPager viewPager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public b handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public m bannerAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public g0 holderCreator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final List views;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final List lastData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean isShowed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isAutoPlay;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public long autoTurningTime;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Integer scrollDuration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int currentPage;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public int realCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int needCount;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final int needPage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int sidePage;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public boolean detached;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public boolean needAnimator;

    public static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f41737a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull Banner<Object> banner) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(banner, "banner");
            this.f41737a = new WeakReference(banner);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Banner banner;
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 887 && (banner = (Banner) this.f41737a.get()) != null) {
                banner.e();
            }
            Banner banner2 = (Banner) this.f41737a.get();
            if (banner2 != null) {
                banner2.handleMessage(msg);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void c() {
        this.handler = new b(this);
        addView(this.viewPager, new FrameLayout.LayoutParams(-1, -1));
    }

    private final boolean d() {
        return this.isAutoPlay && this.realCount > 1;
    }

    public static /* synthetic */ void g(Banner banner, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: restartSendMessage");
        }
        if ((i10 & 1) != 0) {
            j10 = banner.autoTurningTime;
        }
        banner.f(j10);
    }

    private final void h() {
        b bVar = this.handler;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            bVar = null;
        }
        bVar.removeMessages(887);
    }

    public static /* synthetic */ void show$default(Banner banner, List list, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        banner.show(list, i10);
    }

    public final void a(List items) {
        if (items.isEmpty() || this.holderCreator == null) {
            this.realCount = 0;
            this.needCount = 0;
            return;
        }
        int size = items.size();
        this.realCount = size;
        int i10 = this.needPage;
        this.sidePage = i10 / 2;
        int i11 = size + i10;
        this.needCount = i11;
        for (int i12 = 0; i12 < i11; i12++) {
            int iB = b(i12);
            g0 g0Var = this.holderCreator;
            Intrinsics.checkNotNull(g0Var);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.views.add(g0Var.createView(context, i12, iB, items.get(iB)));
        }
    }

    public final int b(int position) {
        int i10 = this.realCount;
        int i11 = i10 != 0 ? (position - this.sidePage) % i10 : 0;
        if (i11 < 0) {
            i11 += i10;
        }
        int i12 = i11 >= 0 ? i11 : 0;
        return i12 >= i10 ? i10 - 1 : i12;
    }

    public final int bannerCount() {
        int i10 = this.realCount;
        return i10 > 1 ? this.needCount : i10;
    }

    public void clear() {
        stopAnimator();
        this.lastData.clear();
        this.viewPager.clearOnPageChangeListeners();
        this.views.clear();
    }

    public final T currentItemData() {
        try {
            return (T) this.lastData.get(b(this.currentPage));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: currentPosition, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    public void detachedFromWindow() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (d()) {
            Integer numValueOf = ev != null ? Integer.valueOf(ev.getAction()) : null;
            if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 2)) {
                h();
            } else if ((numValueOf != null && numValueOf.intValue() == 1) || ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 4))) {
                g(this, 0L, 1, null);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void e() {
        if (this.lastData.isEmpty()) {
            stopAnimator();
            return;
        }
        int i10 = this.currentPage + 1;
        this.currentPage = i10;
        int i11 = this.realCount;
        int i12 = this.sidePage;
        if (i10 == i11 + i12 + 1) {
            this.viewPager.setCurrentItem(i12, false);
            f(0L);
        } else {
            if (this.scrollDuration != null) {
                this.viewPager.setCurrentItem(i10);
            } else {
                this.viewPager.setCurrentItem(i10, true);
            }
            g(this, 0L, 1, null);
        }
    }

    public final void f(long delay) {
        h();
        if (this.isShowed && d()) {
            sendMessage(887, delay);
        }
    }

    public m getBannerAdapter() {
        return null;
    }

    public final boolean getDetached() {
        return this.detached;
    }

    public final boolean getNeedAnimator() {
        return this.needAnimator;
    }

    public void handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void i(int startPosition) {
        m bannerAdapter = getBannerAdapter();
        if (bannerAdapter == null) {
            bannerAdapter = new m(this);
        }
        this.viewPager.setAdapter(bannerAdapter);
        m mVar = this.bannerAdapter;
        if (mVar != null) {
            mVar.clear();
        }
        this.bannerAdapter = bannerAdapter;
        this.currentPage = startPosition + this.sidePage;
        this.viewPager.addOnPageChangeListener(this);
        BannerViewPager bannerViewPager = this.viewPager;
        bannerViewPager.setScrollable(this.realCount > 1);
        bannerViewPager.setFirstLayoutToField(false);
        Integer num = this.scrollDuration;
        if (num != null) {
            bannerViewPager.setPagerScrollDuration(num.intValue());
        }
        bannerViewPager.setFocusable(true);
        bannerViewPager.setCurrentItem(this.currentPage);
        if (this.needAnimator) {
            startAnimator();
        }
    }

    @NotNull
    public final Banner<T> isAutoPlay(boolean autoPlay) {
        this.isAutoPlay = autoPlay;
        return this;
    }

    @NotNull
    public final View itemView(int position) {
        return (View) this.views.get(position);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.detached = true;
        detachedFromWindow();
        clear();
        m mVar = this.bannerAdapter;
        if (mVar != null) {
            mVar.clear();
        }
        this.bannerAdapter = null;
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrollStateChanged(int state) {
        if (state == 1) {
            int i10 = this.currentPage;
            int i11 = this.sidePage;
            if (i10 == i11 - 1) {
                this.viewPager.setCurrentItem(this.realCount + i10, false);
            } else if (i10 == this.needCount - i11) {
                this.viewPager.setCurrentItem(i11, false);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        b(position);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    @Override // androidx.viewpager.widget.ViewPager.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageSelected(int r5) {
        /*
            r4 = this;
            int r0 = r4.currentPage
            int r1 = r4.sidePage
            int r2 = r1 + (-1)
            if (r0 == r2) goto L18
            int r2 = r4.needCount
            int r3 = r1 + (-1)
            int r3 = r2 - r3
            if (r0 == r3) goto L18
            if (r5 == r0) goto L16
            int r2 = r2 - r0
            if (r2 != r1) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            r4.currentPage = r5
            if (r0 == 0) goto L1e
            return
        L1e:
            r4.b(r5)
            r4.startItemAnimator()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.views.Banner.onPageSelected(int):void");
    }

    @NotNull
    public final Banner<T> refreshTime(long turningTime) {
        this.autoTurningTime = turningTime;
        return this;
    }

    public final void removeMessage(int what) {
        b bVar = this.handler;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            bVar = null;
        }
        bVar.removeMessages(what);
    }

    @NotNull
    public final Banner<T> scrollDuration(int scrollDuration) {
        this.scrollDuration = Integer.valueOf(scrollDuration);
        return this;
    }

    public final void sendMessage(int what, long delay) {
        removeMessage(what);
        if (this.isShowed) {
            b bVar = this.handler;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                bVar = null;
            }
            bVar.sendEmptyMessageDelayed(what, delay);
        }
    }

    public final void setDetached(boolean z10) {
        this.detached = z10;
    }

    @NotNull
    public final Banner<T> setHolderCreator(@NotNull g0 holderCreator) {
        Intrinsics.checkNotNullParameter(holderCreator, "holderCreator");
        this.holderCreator = holderCreator;
        return this;
    }

    @NotNull
    public final Banner<T> setIndicator(h0 indicator) {
        if (indicator != null) {
            addView(indicator.getView(), indicator.getParams());
        }
        return this;
    }

    public final void setNeedAnimator(boolean z10) {
        this.needAnimator = z10;
    }

    @NotNull
    public final Banner<T> setOffscreenPageLimit(int limit) {
        this.viewPager.setOffscreenPageLimit(limit);
        return this;
    }

    public final void show(List<T> data, int startPosition) {
        List<T> list = data;
        if (list == null || list.isEmpty() || this.holderCreator == null) {
            if (!this.lastData.isEmpty() || getVisibility() == 8) {
                return;
            }
            this.realCount = 0;
            this.needCount = 0;
            setVisibility(8);
            return;
        }
        clear();
        this.lastData.addAll(list);
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        this.isShowed = true;
        a(data);
        i(startPosition);
    }

    public final void startAnimator() {
        g(this, 0L, 1, null);
        if (this.isShowed) {
            startItemAnimator();
        }
    }

    public void startItemAnimator() {
    }

    public final void stopAnimator() {
        h();
        stopItemAnimator();
        b bVar = this.handler;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            bVar = null;
        }
        bVar.removeCallbacksAndMessages(null);
    }

    public void stopItemAnimator() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Banner(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewPager = new BannerViewPager(context, null, 2, null);
        this.views = new ArrayList();
        this.lastData = new ArrayList();
        this.isAutoPlay = true;
        this.autoTurningTime = 5000L;
        this.needPage = 2;
        this.needAnimator = true;
        c();
    }

    public /* synthetic */ Banner(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
