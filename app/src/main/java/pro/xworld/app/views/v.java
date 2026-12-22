package pro.xworld.app.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.mikaelzero.mojito.interfaces.IIndicator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements IIndicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f42896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42901g;

    public interface a {
    }

    public static final class b extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public static final class c implements ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager.widget.a f42902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ v f42903b;

        public c(androidx.viewpager.widget.a aVar, v vVar) {
            this.f42902a = aVar;
            this.f42903b = vVar;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10 + 1);
            sb2.append('/');
            sb2.append(this.f42902a.getCount());
            String string = sb2.toString();
            TextView textView = this.f42903b.f42896b;
            if (textView != null) {
                textView.setText(string);
            }
            this.f42903b.f42901g = i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static final void d(FrameLayout.LayoutParams layoutParams, TextView textView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (layoutParams != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.topMargin = ((Integer) animatedValue).intValue();
        }
        textView.setLayoutParams(layoutParams);
    }

    @Override // net.mikaelzero.mojito.interfaces.IIndicator
    public void attach(@NotNull FrameLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        b(parent);
    }

    public final void b(FrameLayout frameLayout) {
        int iDip2px = kd.f.dip2px(frameLayout.getContext(), 32.0f);
        this.f42897c = iDip2px;
        this.f42898d = iDip2px;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, kd.f.dip2px(frameLayout.getContext(), 36.0f));
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.f42897c;
        TextView textView = new TextView(frameLayout.getContext());
        this.f42896b = textView;
        textView.setGravity(16);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(-1);
        textView.setTextSize(16.0f);
        frameLayout.addView(textView);
    }

    public final void c(boolean z10, boolean z11) {
        int i10;
        int i11;
        final TextView textView = this.f42896b;
        if (textView != null) {
            if (z10) {
                i10 = this.f42898d;
                i11 = this.f42897c;
            } else {
                i10 = 0;
                i11 = 0;
            }
            if (z11) {
                textView.setVisibility(8);
                return;
            }
            if (i10 == i11) {
                return;
            }
            final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pro.xworld.app.views.u
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    v.d(layoutParams, textView, valueAnimator);
                }
            });
            valueAnimatorOfInt.addListener(new b());
            valueAnimatorOfInt.setDuration(300L).start();
        }
    }

    public final void e(float f10) {
        TextView textView = this.f42896b;
        if (textView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            int iRoundToInt = vb.d.roundToInt(this.f42897c - (f10 / 6.0f));
            this.f42898d = iRoundToInt;
            int i10 = this.f42897c;
            if (iRoundToInt > i10) {
                this.f42898d = i10;
            }
            if (layoutParams != null) {
                layoutParams.topMargin = this.f42898d;
            }
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // net.mikaelzero.mojito.interfaces.IIndicator
    public void fingerRelease(boolean z10, boolean z11) {
        c(z10, z11);
    }

    @Override // net.mikaelzero.mojito.interfaces.IIndicator
    public void move(float f10, float f11) {
        e(f11);
    }

    @Override // net.mikaelzero.mojito.interfaces.IIndicator
    public void onShow(@NotNull ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        TextView textView = this.f42896b;
        if (textView != null) {
            textView.setVisibility(0);
        }
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        if (adapter != null) {
            viewPager.addOnPageChangeListener(new c(adapter, this));
            this.f42901g = viewPager.getCurrentItem();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(viewPager.getCurrentItem() + 1);
            sb2.append('/');
            sb2.append(adapter.getCount());
            String string = sb2.toString();
            TextView textView2 = this.f42896b;
            if (textView2 != null) {
                textView2.setText(string);
            }
        }
    }

    public final void setOnItemClickListener(a aVar) {
    }

    public v(boolean z10, a aVar) {
        this.f42895a = z10;
        this.f42897c = 10;
        this.f42898d = 10;
        this.f42899e = 10;
        this.f42900f = 10;
    }

    public /* synthetic */ v(boolean z10, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : aVar);
    }
}
