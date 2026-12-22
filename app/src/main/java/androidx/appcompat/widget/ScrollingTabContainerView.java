package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Interpolator f1255j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Runnable f1256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f1257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutCompat f1258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Spinner f1259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1264i;
    protected final d mVisAnimListener;
    protected ViewPropertyAnimator mVisibilityAnim;

    public class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f1265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ActionBar.d f1266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f1267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ImageView f1268d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f1269e;

        public TabView(Context context, ActionBar.d dVar, boolean z10) {
            super(context, null, R$attr.actionBarTabStyle);
            int[] iArr = {R.attr.background};
            this.f1265a = iArr;
            this.f1266b = dVar;
            m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, null, iArr, R$attr.actionBarTabStyle, 0);
            if (m0VarObtainStyledAttributes.hasValue(0)) {
                setBackgroundDrawable(m0VarObtainStyledAttributes.getDrawable(0));
            }
            m0VarObtainStyledAttributes.recycle();
            if (z10) {
                setGravity(8388627);
            }
            update();
        }

        public void bindTab(ActionBar.d dVar) {
            this.f1266b = dVar;
            update();
        }

        public ActionBar.d getTab() {
            return this.f1266b;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (ScrollingTabContainerView.this.f1261f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = ScrollingTabContainerView.this.f1261f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }

        public void update() {
            ActionBar.d dVar = this.f1266b;
            View customView = dVar.getCustomView();
            if (customView != null) {
                ViewParent parent = customView.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(customView);
                    }
                    addView(customView);
                }
                this.f1269e = customView;
                TextView textView = this.f1267c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1268d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1268d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1269e;
            if (view != null) {
                removeView(view);
                this.f1269e = null;
            }
            Drawable icon = dVar.getIcon();
            CharSequence text = dVar.getText();
            if (icon != null) {
                if (this.f1268d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1268d = appCompatImageView;
                }
                this.f1268d.setImageDrawable(icon);
                this.f1268d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1268d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1268d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(text);
            if (zIsEmpty) {
                TextView textView2 = this.f1267c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1267c.setText((CharSequence) null);
                }
            } else {
                if (this.f1267c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R$attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1267c = appCompatTextView;
                }
                this.f1267c.setText(text);
                this.f1267c.setVisibility(0);
            }
            ImageView imageView3 = this.f1268d;
            if (imageView3 != null) {
                imageView3.setContentDescription(dVar.getContentDescription());
            }
            r0.setTooltipText(this, zIsEmpty ? dVar.getContentDescription() : null);
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f1271a;

        public a(View view) {
            this.f1271a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f1271a.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f1271a.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f1256a = null;
        }
    }

    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1258c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((TabView) ScrollingTabContainerView.this.f1258c.getChildAt(i10)).getTab();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.c((ActionBar.d) getItem(i10), true);
            }
            ((TabView) view).bindTab((ActionBar.d) getItem(i10));
            return view;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TabView) view).getTab().select();
            int childCount = ScrollingTabContainerView.this.f1258c.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = ScrollingTabContainerView.this.f1258c.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1275a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1276b;

        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1275a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f1275a) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
            scrollingTabContainerView.mVisibilityAnim = null;
            scrollingTabContainerView.setVisibility(this.f1276b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.f1275a = false;
        }

        public d withFinalVisibility(ViewPropertyAnimator viewPropertyAnimator, int i10) {
            this.f1276b = i10;
            ScrollingTabContainerView.this.mVisibilityAnim = viewPropertyAnimator;
            return this;
        }
    }

    public ScrollingTabContainerView(@NonNull Context context) {
        super(context);
        this.mVisAnimListener = new d();
        setHorizontalScrollBarEnabled(false);
        s1.a aVar = s1.a.get(context);
        setContentHeight(aVar.getTabContainerHeight());
        this.f1262g = aVar.getStackedTabMaxWidth();
        LinearLayoutCompat linearLayoutCompatB = b();
        this.f1258c = linearLayoutCompatB;
        addView(linearLayoutCompatB, new ViewGroup.LayoutParams(-2, -1));
    }

    public final Spinner a() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R$attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    public void addTab(ActionBar.d dVar, boolean z10) {
        TabView tabViewC = c(dVar, false);
        this.f1258c.addView(tabViewC, new LinearLayoutCompat.a(0, -1, 1.0f));
        Spinner spinner = this.f1259d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z10) {
            tabViewC.setSelected(true);
        }
        if (this.f1260e) {
            requestLayout();
        }
    }

    public void animateToTab(int i10) {
        View childAt = this.f1258c.getChildAt(i10);
        Runnable runnable = this.f1256a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1256a = aVar;
        post(aVar);
    }

    public void animateToVisibility(int i10) {
        ViewPropertyAnimator viewPropertyAnimator = this.mVisibilityAnim;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        if (i10 != 0) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = animate().alpha(0.0f);
            viewPropertyAnimatorAlpha.setDuration(200L);
            viewPropertyAnimatorAlpha.setInterpolator(f1255j);
            viewPropertyAnimatorAlpha.setListener(this.mVisAnimListener.withFinalVisibility(viewPropertyAnimatorAlpha, i10));
            viewPropertyAnimatorAlpha.start();
            return;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAlpha2 = animate().alpha(1.0f);
        viewPropertyAnimatorAlpha2.setDuration(200L);
        viewPropertyAnimatorAlpha2.setInterpolator(f1255j);
        viewPropertyAnimatorAlpha2.setListener(this.mVisAnimListener.withFinalVisibility(viewPropertyAnimatorAlpha2, i10));
        viewPropertyAnimatorAlpha2.start();
    }

    public final LinearLayoutCompat b() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R$attr.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        return linearLayoutCompat;
    }

    public TabView c(ActionBar.d dVar, boolean z10) {
        TabView tabView = new TabView(getContext(), dVar, z10);
        if (z10) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1263h));
            return tabView;
        }
        tabView.setFocusable(true);
        if (this.f1257b == null) {
            this.f1257b = new c();
        }
        tabView.setOnClickListener(this.f1257b);
        return tabView;
    }

    public final boolean d() {
        Spinner spinner = this.f1259d;
        return spinner != null && spinner.getParent() == this;
    }

    public final void e() {
        if (d()) {
            return;
        }
        if (this.f1259d == null) {
            this.f1259d = a();
        }
        removeView(this.f1258c);
        addView(this.f1259d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1259d.getAdapter() == null) {
            this.f1259d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1256a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1256a = null;
        }
        this.f1259d.setSelection(this.f1264i);
    }

    public final boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1259d);
        addView(this.f1258c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1259d.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1256a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s1.a aVar = s1.a.get(getContext());
        setContentHeight(aVar.getTabContainerHeight());
        this.f1262g = aVar.getStackedTabMaxWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1256a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((TabView) view).getTab().select();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.f1258c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1261f = -1;
        } else {
            if (childCount > 2) {
                this.f1261f = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f1261f = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f1261f = Math.min(this.f1261f, this.f1262g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1263h, 1073741824);
        if (z10 || !this.f1260e) {
            f();
        } else {
            this.f1258c.measure(0, iMakeMeasureSpec);
            if (this.f1258c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                e();
            } else {
                f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f1264i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void removeAllTabs() {
        this.f1258c.removeAllViews();
        Spinner spinner = this.f1259d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1260e) {
            requestLayout();
        }
    }

    public void removeTabAt(int i10) {
        this.f1258c.removeViewAt(i10);
        Spinner spinner = this.f1259d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1260e) {
            requestLayout();
        }
    }

    public void setAllowCollapse(boolean z10) {
        this.f1260e = z10;
    }

    public void setContentHeight(int i10) {
        this.f1263h = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f1264i = i10;
        int childCount = this.f1258c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f1258c.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                animateToTab(i10);
            }
            i11++;
        }
        Spinner spinner = this.f1259d;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }

    public void updateTab(int i10) {
        ((TabView) this.f1258c.getChildAt(i10)).update();
        Spinner spinner = this.f1259d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (this.f1260e) {
            requestLayout();
        }
    }

    public void addTab(ActionBar.d dVar, int i10, boolean z10) {
        TabView tabViewC = c(dVar, false);
        this.f1258c.addView(tabViewC, i10, new LinearLayoutCompat.a(0, -1, 1.0f));
        Spinner spinner = this.f1259d;
        if (spinner != null) {
            ((b) spinner.getAdapter()).notifyDataSetChanged();
        }
        if (z10) {
            tabViewC.setSelected(true);
        }
        if (this.f1260e) {
            requestLayout();
        }
    }
}
