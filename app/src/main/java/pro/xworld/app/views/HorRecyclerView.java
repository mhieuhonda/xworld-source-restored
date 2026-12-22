package pro.xworld.app.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018¨\u0006 "}, d2 = {"Lpro/xworld/app/views/HorRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "H", "()V", "slopConstant", "setScrollingTouchSlop", "(I)V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "e", "onInterceptTouchEvent", "a", "I", "mScrollPointerId", "b", "mInitialTouchX", "c", "mInitialTouchY", "d", "mTouchSlop", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HorRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int mScrollPointerId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int mInitialTouchX;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int mInitialTouchY;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int mTouchSlop;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void H() {
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        RecyclerView.o layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return super.onInterceptTouchEvent(e10);
        }
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = layoutManager.canScrollVertically();
        int actionMasked = e10.getActionMasked();
        int actionIndex = e10.getActionIndex();
        if (actionMasked == 0) {
            this.mScrollPointerId = e10.getPointerId(0);
            this.mInitialTouchX = (int) (e10.getX() + 0.5f);
            this.mInitialTouchY = (int) (e10.getY() + 0.5f);
            return super.onInterceptTouchEvent(e10);
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                return super.onInterceptTouchEvent(e10);
            }
            this.mScrollPointerId = e10.getPointerId(actionIndex);
            this.mInitialTouchX = (int) (e10.getX(actionIndex) + 0.5f);
            this.mInitialTouchY = (int) (e10.getY(actionIndex) + 0.5f);
            return super.onInterceptTouchEvent(e10);
        }
        int iFindPointerIndex = e10.findPointerIndex(this.mScrollPointerId);
        if (iFindPointerIndex < 0) {
            return false;
        }
        int x10 = (int) (e10.getX(iFindPointerIndex) + 0.5f);
        int y10 = (int) (e10.getY(iFindPointerIndex) + 0.5f);
        if (getScrollState() == 1) {
            return super.onInterceptTouchEvent(e10);
        }
        int i10 = x10 - this.mInitialTouchX;
        int i11 = y10 - this.mInitialTouchY;
        boolean z10 = zCanScrollHorizontally && Math.abs(i10) > this.mTouchSlop && Math.abs(i10) > Math.abs(i11);
        if (zCanScrollVertically && Math.abs(i11) > this.mTouchSlop && Math.abs(i11) > Math.abs(i10)) {
            z10 = true;
        }
        return z10 && super.onInterceptTouchEvent(e10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int slopConstant) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (slopConstant == 0) {
            this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (slopConstant == 1) {
            this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        super.setScrollingTouchSlop(slopConstant);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorRecyclerView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorRecyclerView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        H();
    }

    public /* synthetic */ HorRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
