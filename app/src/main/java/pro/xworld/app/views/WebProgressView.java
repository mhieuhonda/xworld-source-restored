package pro.xworld.app.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import cn.e4;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$mipmap;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001-B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\fJ!\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fJ)\u0010&\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\u00062\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\n¢\u0006\u0004\b(\u0010\fJ\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ#\u0010+\u001a\u00020\n2\b\b\u0002\u0010*\u001a\u00020\u00062\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b+\u0010!R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00102R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00109¨\u0006;"}, d2 = {"Lpro/xworld/app/views/WebProgressView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "d", "()V", "e", "g", "n", "c", "h", "", "x1", "x2", "j", "(FF)V", "o", "k", "p", "f", "m", "onDetachedFromWindow", "type", "", "text", "showGuideView", "(ILjava/lang/String;)V", "updateLastTouchTime", "duration", "Lkotlin/Function0;", "loadFinish", "startProgressAnimation", "(ILkotlin/jvm/functions/Function0;)V", "resumeProgressAnimation", "stopProgressAnimation", "icon", "updateProgressView", "Lcn/e4;", "a", "Lcn/e4;", "binding", "Landroid/animation/ObjectAnimator;", "b", "Landroid/animation/ObjectAnimator;", "animator", "animatorLight", "", "J", "lastTouchTime", "Lpro/xworld/app/views/WebProgressView$a;", "Lpro/xworld/app/views/WebProgressView$a;", "updateHandler", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebProgressView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public e4 binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator animator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator animatorLight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public long lastTouchTime;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final a updateHandler;

    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f42081a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull WebProgressView view) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(view, "view");
            this.f42081a = new WeakReference(view);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            WebProgressView webProgressView;
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 0) {
                WebProgressView webProgressView2 = (WebProgressView) this.f42081a.get();
                if (webProgressView2 != null) {
                    webProgressView2.n();
                }
                WebProgressView webProgressView3 = (WebProgressView) this.f42081a.get();
                if (webProgressView3 != null) {
                    webProgressView3.p();
                }
            }
            if (msg.what != 1 || (webProgressView = (WebProgressView) this.f42081a.get()) == null) {
                return;
            }
            WebProgressView.updateProgressView$default(webProgressView, 0, null, 3, null);
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            WebProgressView.this.binding.ivSweep.setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void i(WebProgressView webProgressView) {
        float x10 = webProgressView.binding.llGuide.getX();
        webProgressView.j(x10 - webProgressView.binding.ivSweep.getWidth(), x10 + webProgressView.binding.llGuide.getWidth());
    }

    public static final Unit l(WebProgressView webProgressView, Function0 function0, float f10) {
        if (System.currentTimeMillis() - webProgressView.lastTouchTime > 5000) {
            webProgressView.binding.cpvProgress.pauseAnimation();
        }
        if (f10 >= 100.0f && function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showGuideView$default(WebProgressView webProgressView, int i10, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        webProgressView.showGuideView(i10, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void startProgressAnimation$default(WebProgressView webProgressView, int i10, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 60000;
        }
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        webProgressView.startProgressAnimation(i10, function0);
    }

    public static /* synthetic */ void updateProgressView$default(WebProgressView webProgressView, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        webProgressView.updateProgressView(i10, str);
    }

    public final void c() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.animator;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
        }
        ObjectAnimator objectAnimator3 = this.animator;
        if (objectAnimator3 != null) {
            objectAnimator3.removeAllUpdateListeners();
        }
    }

    public final void d() {
        n();
        p();
        this.binding.cpvProgress.stopAnimation(false);
        this.updateHandler.removeMessages(1);
        this.updateHandler.removeCallbacksAndMessages(null);
    }

    public final void e() {
        this.updateHandler.removeMessages(1);
        this.updateHandler.sendEmptyMessageDelayed(1, 1800L);
    }

    public final void f() {
        m();
        this.updateHandler.sendEmptyMessageDelayed(0, 3000L);
    }

    public final void g() {
        this.binding.llGuide.setVisibility(0);
        c();
        if (this.animator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.llGuide, "translationY", 0.0f, 10.0f, 0.0f);
            this.animator = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
                objectAnimatorOfFloat.setDuration(800L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(1);
            }
        }
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                objectAnimator.cancel();
            }
            objectAnimator.start();
        }
        h();
        f();
    }

    public final void h() {
        o();
        this.binding.llGuide.post(new Runnable() { // from class: pro.xworld.app.views.c1
            @Override // java.lang.Runnable
            public final void run() {
                WebProgressView.i(this.f42193a);
            }
        });
    }

    public final void j(float x12, float x22) {
        this.binding.ivSweep.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.ivSweep, "translationX", x12, x22);
        this.animatorLight = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.setDuration(600L);
            objectAnimatorOfFloat.addListener(new b());
            objectAnimatorOfFloat.start();
        }
    }

    public final void k() {
    }

    public final void m() {
        this.updateHandler.removeMessages(0);
    }

    public final void n() {
        this.binding.llGuide.setVisibility(8);
        c();
        this.animator = null;
        o();
        m();
    }

    public final void o() {
        ObjectAnimator objectAnimator = this.animatorLight;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            objectAnimator.removeAllListeners();
        }
        this.animatorLight = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    public final void p() {
    }

    public final void resumeProgressAnimation() {
        this.lastTouchTime = System.currentTimeMillis();
        this.binding.cpvProgress.resumeAnimation();
    }

    public final void showGuideView(int type, String text) {
        if (type == 1) {
            this.binding.tvGuide.setText(text);
            g();
            p();
        }
        if (type == 2) {
            k();
            n();
        }
    }

    public final void startProgressAnimation(int duration, final Function0<Unit> loadFinish) {
        this.binding.cpvProgress.setDuration(duration);
        this.binding.cpvProgress.setProgress(100.0f, true);
        this.binding.cpvProgress.setOnProgressChangedListener(new Function1() { // from class: pro.xworld.app.views.d1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebProgressView.l(this.f42207a, loadFinish, ((Float) obj).floatValue());
            }
        });
    }

    public final void stopProgressAnimation() {
        this.binding.cpvProgress.stopAnimation(true);
    }

    public final void updateLastTouchTime() {
        this.lastTouchTime = System.currentTimeMillis();
    }

    public final void updateProgressView(int icon, String text) {
        this.binding.ivProgress.setBackgroundResource(icon != 1 ? icon != 2 ? R$mipmap.ic_mini_loading : R$mipmap.ic_mini_complete : R$mipmap.ic_mini_award);
        if (text == null || text.length() == 0) {
            this.binding.tvProgress.setVisibility(8);
            this.binding.tvProgress.setText("");
        } else {
            this.binding.tvProgress.setText(text);
            this.binding.tvProgress.setVisibility(0);
        }
        if (icon == 1) {
            e();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebProgressView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebProgressView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.updateHandler = new a(this);
        e4 e4VarInflate = e4.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(e4VarInflate, "inflate(...)");
        this.binding = e4VarInflate;
        addView(e4VarInflate.getRoot(), new FrameLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ WebProgressView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
