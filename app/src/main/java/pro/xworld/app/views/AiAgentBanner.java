package pro.xworld.app.views;

import android.annotation.SuppressLint;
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
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.TokenData;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\rJ'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\rJ\u000f\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\rR\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010.R\u0016\u00102\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00104¨\u00066"}, d2 = {"Lpro/xworld/app/views/AiAgentBanner;", "Landroid/widget/FrameLayout;", "Landroidx/viewpager/widget/ViewPager$j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "()V", "", "Lpro/xworld/app/net/bean/TokenData;", "aiAgents", TJAdUnitConstants.String.BEACON_SHOW_PATH, "(Ljava/util/List;)V", "startAnimator", "stopAnimator", "position", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "(IFI)V", "onPageSelected", "(I)V", ServerProtocol.DIALOG_PARAM_STATE, "onPageScrollStateChanged", "onDetachedFromWindow", "d", "f", "c", "g", "Landroidx/viewpager/widget/ViewPager;", "a", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "Lpro/xworld/app/views/o;", "Lpro/xworld/app/views/o;", "bannerAdapter", "Lpro/xworld/app/views/AiAgentBanner$a;", "Lpro/xworld/app/views/AiAgentBanner$a;", "handler", "Ljava/util/List;", "lastAiAgents", "e", "I", "lastPosition", "", "Z", "isShowed", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AiAgentBanner extends FrameLayout implements ViewPager.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final ViewPager viewPager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public o bannerAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final a handler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final List lastAiAgents;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int lastPosition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean isShowed;

    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f41652a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull AiAgentBanner viewPager) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(viewPager, "viewPager");
            this.f41652a = new WeakReference(viewPager);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            AiAgentBanner aiAgentBanner;
            AiAgentBanner aiAgentBanner2;
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 1 && (aiAgentBanner2 = (AiAgentBanner) this.f41652a.get()) != null) {
                aiAgentBanner2.c();
            }
            if (msg.what != 2 || (aiAgentBanner = (AiAgentBanner) this.f41652a.get()) == null) {
                return;
            }
            aiAgentBanner.g();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiAgentBanner(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void b() {
        stopAnimator();
        this.lastAiAgents.clear();
        this.viewPager.clearOnPageChangeListeners();
    }

    public static final boolean e(AiAgentBanner aiAgentBanner, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            aiAgentBanner.f();
            return false;
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return false;
        }
        aiAgentBanner.d();
        return false;
    }

    public final void c() {
        d();
        if (!this.lastAiAgents.isEmpty()) {
            int size = this.lastAiAgents.size() - 1;
            int i10 = this.lastPosition;
            this.viewPager.setCurrentItem(i10 >= size ? 0 : i10 + 1, true);
        } else {
            o oVar = this.bannerAdapter;
            if (oVar != null) {
                oVar.stopAnimator();
            }
        }
    }

    public final void d() {
        if (this.isShowed) {
            f();
            this.handler.sendEmptyMessageDelayed(1, 5000L);
        }
    }

    public final void f() {
        this.handler.removeMessages(1);
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void g() {
        o oVar = this.bannerAdapter;
        if (oVar != null) {
            oVar.updateAnimator();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        o oVar = this.bannerAdapter;
        if (oVar != null) {
            oVar.clear();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void onPageSelected(int position) {
        this.lastPosition = position;
        o oVar = this.bannerAdapter;
        if (oVar != null) {
            oVar.startAnimator(position);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void show(List<TokenData> aiAgents) {
        if (aiAgents == null) {
            return;
        }
        b();
        this.lastAiAgents.addAll(aiAgents);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        o oVar = new o(context, aiAgents, this.handler);
        this.viewPager.setAdapter(oVar);
        o oVar2 = this.bannerAdapter;
        if (oVar2 != null) {
            oVar2.clear();
        }
        this.bannerAdapter = oVar;
        this.viewPager.addOnPageChangeListener(this);
        this.viewPager.setOnTouchListener(new View.OnTouchListener() { // from class: pro.xworld.app.views.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AiAgentBanner.e(this.f42215a, view, motionEvent);
            }
        });
        this.isShowed = true;
        this.lastPosition = 0;
        startAnimator();
    }

    public final void startAnimator() {
        o oVar;
        d();
        if (!this.isShowed || (oVar = this.bannerAdapter) == null) {
            return;
        }
        oVar.startAnimator(this.lastPosition);
    }

    public final void stopAnimator() {
        f();
        o oVar = this.bannerAdapter;
        if (oVar != null) {
            oVar.stopAnimator();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiAgentBanner(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiAgentBanner(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewPager viewPager = new ViewPager(context);
        this.viewPager = viewPager;
        this.handler = new a(this);
        this.lastAiAgents = new ArrayList();
        addView(viewPager, new FrameLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ AiAgentBanner(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
