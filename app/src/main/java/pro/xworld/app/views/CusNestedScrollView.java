package pro.xworld.app.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import com.facebook.internal.ServerProtocol;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ/\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010\u0017J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u0017J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010&R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00102¨\u00064"}, d2 = {"Lpro/xworld/app/views/CusNestedScrollView;", "Landroidx/core/widget/NestedScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ServerProtocol.DIALOG_PARAM_STATE, "", "setScrollState", "(I)V", "", "needCheck", "setNeedCheck", "(Z)V", "Lpro/xworld/app/views/l0;", "onScrollListener", "setOnScrollListener", "(Lpro/xworld/app/views/l0;)V", "onDetachedFromWindow", "()V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "l", "t", "oldl", "oldt", "onScrollChanged", "(IIII)V", "K", "L", "I", "(Landroid/view/MotionEvent;)V", "J", o5.a.LONGITUDE_EAST, "Z", "isTouched", "F", "G", "scrollState", "Lpro/xworld/app/views/CusNestedScrollView$a;", "H", "Lpro/xworld/app/views/CusNestedScrollView$a;", "updateHandler", "Lpro/xworld/app/views/l0;", "a", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CusNestedScrollView extends NestedScrollView {

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    public boolean isTouched;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public boolean needCheck;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int scrollState;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    public final a updateHandler;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public l0 onScrollListener;

    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference f41828b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull CusNestedScrollView view) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(view, "view");
            this.f41827a = Integer.MIN_VALUE;
            this.f41828b = new WeakReference(view);
        }

        public final int getLastY() {
            return this.f41827a;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            CusNestedScrollView cusNestedScrollView = (CusNestedScrollView) this.f41828b.get();
            if (cusNestedScrollView != null && msg.what == 1) {
                int scrollY = cusNestedScrollView.getScrollY();
                if (cusNestedScrollView.isTouched || this.f41827a != scrollY) {
                    this.f41827a = scrollY;
                    cusNestedScrollView.K();
                } else {
                    this.f41827a = Integer.MIN_VALUE;
                    cusNestedScrollView.setScrollState(0);
                    cusNestedScrollView.L();
                }
            }
        }

        public final void setLastY(int i10) {
            this.f41827a = i10;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CusNestedScrollView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrollState(int state) {
        if (this.needCheck && this.scrollState != state) {
            this.scrollState = state;
            l0 l0Var = this.onScrollListener;
            if (l0Var != null) {
                l0Var.onScrollStateChanged(this, state);
            }
        }
    }

    public final void I(MotionEvent ev) {
        if (this.needCheck && ev.getAction() == 0) {
            this.isTouched = true;
        }
    }

    public final void J(MotionEvent ev) {
        if (this.needCheck) {
            int action = ev.getAction();
            if (action == 1 || action == 3) {
                this.isTouched = false;
                K();
            }
        }
    }

    public final void K() {
        L();
        if (this.needCheck) {
            this.updateHandler.sendEmptyMessageDelayed(1, 80L);
        }
    }

    public final void L() {
        this.updateHandler.removeMessages(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        L();
        this.onScrollListener = null;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        I(ev);
        return super.onInterceptTouchEvent(ev);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int l10, int t10, int oldl, int oldt) {
        super.onScrollChanged(l10, t10, oldl, oldt);
        if (this.needCheck) {
            if (this.isTouched) {
                setScrollState(1);
            } else {
                setScrollState(2);
                K();
            }
            l0 l0Var = this.onScrollListener;
            if (l0Var != null) {
                l0Var.onScroll(this, this.isTouched, l10, t10, oldl, oldt);
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        J(ev);
        return super.onTouchEvent(ev);
    }

    public final void setNeedCheck(boolean needCheck) {
        this.needCheck = needCheck;
    }

    public final void setOnScrollListener(@NotNull l0 onScrollListener) {
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        this.onScrollListener = onScrollListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CusNestedScrollView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CusNestedScrollView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.needCheck = true;
        this.updateHandler = new a(this);
    }

    public /* synthetic */ CusNestedScrollView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
