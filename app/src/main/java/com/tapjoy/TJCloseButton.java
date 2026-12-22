package com.tapjoy;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes6.dex */
public class TJCloseButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ClosePosition f22010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22012c;

    public enum ClosePosition {
        TOP_LEFT(new int[]{10, 9}),
        TOP_CENTER(new int[]{10, 14}),
        TOP_RIGHT(new int[]{10, 11}),
        CENTER(new int[]{13}),
        BOTTOM_LEFT(new int[]{12, 9}),
        BOTTOM_CENTER(new int[]{12, 14}),
        BOTTOM_RIGHT(new int[]{12, 11});


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RelativeLayout.LayoutParams f22014a = new RelativeLayout.LayoutParams((int) (((double) TapjoyConnectCore.getDeviceScreenDensityScale()) * 75.0d), (int) (((double) TapjoyConnectCore.getDeviceScreenDensityScale()) * 75.0d));

        ClosePosition(int[] iArr) {
            for (int i10 : iArr) {
                this.f22014a.addRule(i10);
            }
            int deviceScreenDensityScale = (int) (TapjoyConnectCore.getDeviceScreenDensityScale() * (-10.0f));
            this.f22014a.setMargins(0, deviceScreenDensityScale, deviceScreenDensityScale, 0);
        }

        public RelativeLayout.LayoutParams a() {
            return this.f22014a;
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: com.tapjoy.TJCloseButton$a$a, reason: collision with other inner class name */
        public class C0334a implements Animator.AnimatorListener {
            public C0334a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TJCloseButton tJCloseButton = TJCloseButton.this;
                tJCloseButton.setClickable(tJCloseButton.f22011b);
                TJCloseButton.this.f22012c = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TJCloseButton tJCloseButton = TJCloseButton.this;
                tJCloseButton.setClickable(tJCloseButton.f22011b);
                TJCloseButton.this.f22012c = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TJCloseButton.this.animate().alpha(1.0f).setDuration(500L).setListener(new C0334a());
        }
    }

    public TJCloseButton(Context context) {
        this(context, ClosePosition.TOP_RIGHT);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        setAlpha(0.0f);
        setVisibility(0);
        this.f22012c = true;
        setClickable(false);
        new Handler().postDelayed(new a(), 2000L);
    }

    public void setClickableRequested(boolean z10) {
        this.f22011b = z10;
        if (this.f22012c) {
            return;
        }
        setClickable(z10);
    }

    public TJCloseButton(Context context, ClosePosition closePosition) {
        super(context);
        this.f22011b = true;
        this.f22010a = closePosition;
        setImageBitmap(TapjoyIcons.getCloseCircularImage(new TapjoyDisplayMetricsUtil(getContext()).getScreenDensityScale()));
        setScaleType(ImageView.ScaleType.FIT_XY);
        setBackgroundColor(q1.MEASURED_SIZE_MASK);
        setLayoutParams(this.f22010a.a());
    }
}
