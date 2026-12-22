package pro.xworld.app.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-¨\u00060"}, d2 = {"Lpro/xworld/app/views/BannerViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "scrollable", "setScrollable", "(Z)Lpro/xworld/app/views/BannerViewPager;", "firstLayoutToField", "setFirstLayoutToField", "", "duration", "setPagerScrollDuration", "(I)Lpro/xworld/app/views/BannerViewPager;", "Landroid/view/MotionEvent;", "ev", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "", "onAttachedToWindow", "()V", "Lpro/xworld/app/views/b1;", "scroller", "u", "(Lpro/xworld/app/views/b1;)V", "v", "", "a", "F", "lastX", "b", "lastY", "c", "startX", "d", "startY", "e", "I", "scaledTouchSlop", "f", "Z", "g", "isFirstLayoutToField", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BannerViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public float lastX;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public float lastY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public float startX;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public float startY;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int scaledTouchSlop;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean scrollable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean isFirstLayoutToField;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BannerViewPager(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isFirstLayoutToField) {
            v();
        } else {
            this.isFirstLayoutToField = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            int action = ev.getAction();
            if (action != 0) {
                boolean z10 = true;
                if (action != 1) {
                    if (action == 2) {
                        this.lastX = ev.getRawX();
                        this.lastY = ev.getRawY();
                        if (this.scrollable) {
                            float fAbs = (float) Math.abs(this.lastX - this.startX);
                            float fAbs2 = (float) Math.abs(this.lastY - this.startY);
                            ViewParent parent = getParent();
                            if (fAbs <= this.scaledTouchSlop || fAbs <= fAbs2) {
                                z10 = false;
                            }
                            parent.requestDisallowInterceptTouchEvent(z10);
                        }
                    } else if (action != 3) {
                    }
                }
                return Math.abs((double) (this.lastX - this.startX)) > ((double) this.scaledTouchSlop) || Math.abs((double) (this.lastY - this.startY)) > ((double) this.scaledTouchSlop);
            }
            float rawX = ev.getRawX();
            this.lastX = rawX;
            this.startX = rawX;
            float rawY = ev.getRawY();
            this.lastY = rawY;
            this.startY = rawY;
            if (this.scrollable) {
                return super.onInterceptTouchEvent(ev);
            }
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            if (this.scrollable) {
                if (super.onTouchEvent(ev)) {
                    return true;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        return false;
    }

    @NotNull
    public final BannerViewPager setFirstLayoutToField(boolean firstLayoutToField) {
        this.isFirstLayoutToField = firstLayoutToField;
        return this;
    }

    @NotNull
    public final BannerViewPager setPagerScrollDuration(int duration) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        b1 b1Var = new b1(context);
        u(b1Var);
        b1Var.setScrollDuration(duration);
        return this;
    }

    @NotNull
    public final BannerViewPager setScrollable(boolean scrollable) {
        this.scrollable = scrollable;
        return this;
    }

    public final void u(b1 scroller) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, scroller);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
        }
    }

    public final void v() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mFirstLayout");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.FALSE);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchFieldException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerViewPager(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() >> 1;
        this.scrollable = true;
    }

    public /* synthetic */ BannerViewPager(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }
}
