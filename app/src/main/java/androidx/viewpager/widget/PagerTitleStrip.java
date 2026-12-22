package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.q1;
import androidx.core.widget.n;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@ViewPager.e
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f15535o = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f15536p = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager f15537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f15538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f15539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f15540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f15547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f15548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f15550n;

    public class a extends DataSetObserver implements ViewPager.j, ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15551a;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onAdapterChanged(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            PagerTitleStrip.this.a(aVar, aVar2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.b(pagerTitleStrip.f15537a.getCurrentItem(), PagerTitleStrip.this.f15537a.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f10 = pagerTitleStrip2.f15542f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pagerTitleStrip2.c(pagerTitleStrip2.f15537a.getCurrentItem(), f10, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
            this.f15551a = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
            if (f10 > 0.5f) {
                i10++;
            }
            PagerTitleStrip.this.c(i10, f10, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            if (this.f15551a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.b(pagerTitleStrip.f15537a.getCurrentItem(), PagerTitleStrip.this.f15537a.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f10 = pagerTitleStrip2.f15542f;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                pagerTitleStrip2.c(pagerTitleStrip2.f15537a.getCurrentItem(), f10, true);
            }
        }
    }

    public static class b extends SingleLineTransformationMethod {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Locale f15553a;

        public b(Context context) {
            this.f15553a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f15553a);
            }
            return null;
        }
    }

    public PagerTitleStrip(@NonNull Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    public void a(androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
        if (aVar != null) {
            aVar.unregisterDataSetObserver(this.f15547k);
            this.f15548l = null;
        }
        if (aVar2 != null) {
            aVar2.registerDataSetObserver(this.f15547k);
            this.f15548l = new WeakReference(aVar2);
        }
        ViewPager viewPager = this.f15537a;
        if (viewPager != null) {
            this.f15541e = -1;
            this.f15542f = -1.0f;
            b(viewPager.getCurrentItem(), aVar2);
            requestLayout();
        }
    }

    public void b(int i10, androidx.viewpager.widget.a aVar) {
        int count = aVar != null ? aVar.getCount() : 0;
        this.f15545i = true;
        CharSequence pageTitle = null;
        this.f15538b.setText((i10 < 1 || aVar == null) ? null : aVar.getPageTitle(i10 - 1));
        this.f15539c.setText((aVar == null || i10 >= count) ? null : aVar.getPageTitle(i10));
        int i11 = i10 + 1;
        if (i11 < count && aVar != null) {
            pageTitle = aVar.getPageTitle(i11);
        }
        this.f15540d.setText(pageTitle);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f15538b.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f15539c.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f15540d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f15541e = i10;
        if (!this.f15546j) {
            c(i10, this.f15542f, false);
        }
        this.f15545i = false;
    }

    public void c(int i10, float f10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (i10 != this.f15541e) {
            b(i10, this.f15537a.getAdapter());
        } else if (!z10 && f10 == this.f15542f) {
            return;
        }
        this.f15546j = true;
        int measuredWidth = this.f15538b.getMeasuredWidth();
        int measuredWidth2 = this.f15539c.getMeasuredWidth();
        int measuredWidth3 = this.f15540d.getMeasuredWidth();
        int i15 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i16 = paddingRight + i15;
        int i17 = (width - (paddingLeft + i15)) - i16;
        float f11 = 0.5f + f10;
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        }
        int i18 = ((width - i16) - ((int) (i17 * f11))) - i15;
        int i19 = measuredWidth2 + i18;
        int baseline = this.f15538b.getBaseline();
        int baseline2 = this.f15539c.getBaseline();
        int baseline3 = this.f15540d.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i20 = iMax - baseline;
        int i21 = iMax - baseline2;
        int i22 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f15538b.getMeasuredHeight() + i20, this.f15539c.getMeasuredHeight() + i21), this.f15540d.getMeasuredHeight() + i22);
        int i23 = this.f15544h & 112;
        if (i23 == 16) {
            i11 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        } else {
            if (i23 != 80) {
                i12 = i20 + paddingTop;
                i13 = i21 + paddingTop;
                i14 = paddingTop + i22;
                TextView textView = this.f15539c;
                textView.layout(i18, i13, i19, textView.getMeasuredHeight() + i13);
                int iMin = Math.min(paddingLeft, (i18 - this.f15543g) - measuredWidth);
                TextView textView2 = this.f15538b;
                textView2.layout(iMin, i12, iMin + measuredWidth, textView2.getMeasuredHeight() + i12);
                int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.f15543g);
                TextView textView3 = this.f15540d;
                textView3.layout(iMax3, i14, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i14);
                this.f15542f = f10;
                this.f15546j = false;
            }
            i11 = (height - paddingBottom) - iMax2;
        }
        i12 = i20 + i11;
        i13 = i21 + i11;
        i14 = i11 + i22;
        TextView textView4 = this.f15539c;
        textView4.layout(i18, i13, i19, textView4.getMeasuredHeight() + i13);
        int iMin2 = Math.min(paddingLeft, (i18 - this.f15543g) - measuredWidth);
        TextView textView22 = this.f15538b;
        textView22.layout(iMin2, i12, iMin2 + measuredWidth, textView22.getMeasuredHeight() + i12);
        int iMax32 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.f15543g);
        TextView textView32 = this.f15540d;
        textView32.layout(iMax32, i14, iMax32 + measuredWidth3, textView32.getMeasuredHeight() + i14);
        this.f15542f = f10;
        this.f15546j = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f15543g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        androidx.viewpager.widget.a adapter = viewPager.getAdapter();
        viewPager.setInternalPageChangeListener(this.f15547k);
        viewPager.addOnAdapterChangeListener(this.f15547k);
        this.f15537a = viewPager;
        WeakReference weakReference = this.f15548l;
        a(weakReference != null ? (androidx.viewpager.widget.a) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f15537a;
        if (viewPager != null) {
            a(viewPager.getAdapter(), null);
            this.f15537a.setInternalPageChangeListener(null);
            this.f15537a.removeOnAdapterChangeListener(this.f15547k);
            this.f15537a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f15537a != null) {
            float f10 = this.f15542f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            c(this.f15541e, f10, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int iMax;
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i10);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, (int) (size * 0.2f), -2);
        this.f15538b.measure(childMeasureSpec2, childMeasureSpec);
        this.f15539c.measure(childMeasureSpec2, childMeasureSpec);
        this.f15540d.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i11);
        } else {
            iMax = Math.max(getMinHeight(), this.f15539c.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i11, this.f15539c.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f15545i) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i10) {
        this.f15544h = i10;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f10) {
        int i10 = ((int) (f10 * 255.0f)) & 255;
        this.f15549m = i10;
        int i11 = (i10 << 24) | (this.f15550n & q1.MEASURED_SIZE_MASK);
        this.f15538b.setTextColor(i11);
        this.f15540d.setTextColor(i11);
    }

    public void setTextColor(int i10) {
        this.f15550n = i10;
        this.f15539c.setTextColor(i10);
        int i11 = (this.f15549m << 24) | (this.f15550n & q1.MEASURED_SIZE_MASK);
        this.f15538b.setTextColor(i11);
        this.f15540d.setTextColor(i11);
    }

    public void setTextSize(int i10, float f10) {
        this.f15538b.setTextSize(i10, f10);
        this.f15539c.setTextSize(i10, f10);
        this.f15540d.setTextSize(i10, f10);
    }

    public void setTextSpacing(int i10) {
        this.f15543g = i10;
        requestLayout();
    }

    public PagerTitleStrip(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15541e = -1;
        this.f15542f = -1.0f;
        this.f15547k = new a();
        TextView textView = new TextView(context);
        this.f15538b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f15539c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f15540d = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15535o);
        boolean z10 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            n.setTextAppearance(this.f15538b, resourceId);
            n.setTextAppearance(this.f15539c, resourceId);
            n.setTextAppearance(this.f15540d, resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            setTextSize(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.f15538b.setTextColor(color);
            this.f15539c.setTextColor(color);
            this.f15540d.setTextColor(color);
        }
        this.f15544h = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.f15550n = this.f15539c.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextView textView4 = this.f15538b;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.f15539c.setEllipsize(truncateAt);
        this.f15540d.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f15536p);
            z10 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z10) {
            setSingleLineAllCaps(this.f15538b);
            setSingleLineAllCaps(this.f15539c);
            setSingleLineAllCaps(this.f15540d);
        } else {
            this.f15538b.setSingleLine();
            this.f15539c.setSingleLine();
            this.f15540d.setSingleLine();
        }
        this.f15543g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
