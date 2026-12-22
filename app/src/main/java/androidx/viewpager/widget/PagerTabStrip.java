package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes3.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public boolean A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f15520B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f15521D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public float f15522E;
    public int F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f15523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f15525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f15526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f15527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f15528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f15529w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f15530x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f15531y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f15532z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerTabStrip.this.f15537a.setCurrentItem(r2.getCurrentItem() - 1);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f15537a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(@NonNull Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void c(int i10, float f10, boolean z10) {
        Rect rect = this.f15530x;
        int height = getHeight();
        int left = this.f15539c.getLeft() - this.f15528v;
        int right = this.f15539c.getRight() + this.f15528v;
        int i11 = height - this.f15524r;
        rect.set(left, i11, right, height);
        super.c(i10, f10, z10);
        this.f15531y = (int) (Math.abs(f10 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f15539c.getLeft() - this.f15528v, i11, this.f15539c.getRight() + this.f15528v, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f15532z;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f15527u);
    }

    public int getTabIndicatorColor() {
        return this.f15523q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f15539c.getLeft() - this.f15528v;
        int right = this.f15539c.getRight() + this.f15528v;
        int i10 = height - this.f15524r;
        this.f15529w.setColor((this.f15531y << 24) | (this.f15523q & q1.MEASURED_SIZE_MASK));
        float f10 = height;
        canvas.drawRect(left, i10, right, f10, this.f15529w);
        if (this.f15532z) {
            this.f15529w.setColor((this.f15523q & q1.MEASURED_SIZE_MASK) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.f15520B, getWidth() - getPaddingRight(), f10, this.f15529w);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.C) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            this.f15521D = x10;
            this.f15522E = y10;
            this.C = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x10 - this.f15521D) > this.F || Math.abs(y10 - this.f15522E) > this.F)) {
                this.C = true;
            }
        } else if (x10 < this.f15539c.getLeft() - this.f15528v) {
            ViewPager viewPager = this.f15537a;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x10 > this.f15539c.getRight() + this.f15528v) {
            ViewPager viewPager2 = this.f15537a;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        if (this.A) {
            return;
        }
        this.f15532z = (i10 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.A) {
            return;
        }
        this.f15532z = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        if (this.A) {
            return;
        }
        this.f15532z = i10 == 0;
    }

    public void setDrawFullUnderline(boolean z10) {
        this.f15532z = z10;
        this.A = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        int i14 = this.f15525s;
        if (i13 < i14) {
            i13 = i14;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setTabIndicatorColor(int i10) {
        this.f15523q = i10;
        this.f15529w.setColor(i10);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i10) {
        setTabIndicatorColor(ContextCompat.getColor(getContext(), i10));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i10) {
        int i11 = this.f15526t;
        if (i10 < i11) {
            i10 = i11;
        }
        super.setTextSpacing(i10);
    }

    public PagerTabStrip(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f15529w = paint;
        this.f15530x = new Rect();
        this.f15531y = 255;
        this.f15532z = false;
        this.A = false;
        int i10 = this.f15550n;
        this.f15523q = i10;
        paint.setColor(i10);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f15524r = (int) ((3.0f * f10) + 0.5f);
        this.f15525s = (int) ((6.0f * f10) + 0.5f);
        this.f15526t = (int) (64.0f * f10);
        this.f15528v = (int) ((16.0f * f10) + 0.5f);
        this.f15520B = (int) ((1.0f * f10) + 0.5f);
        this.f15527u = (int) ((f10 * 32.0f) + 0.5f);
        this.F = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f15538b.setFocusable(true);
        this.f15538b.setOnClickListener(new a());
        this.f15540d.setFocusable(true);
        this.f15540d.setOnClickListener(new b());
        if (getBackground() == null) {
            this.f15532z = true;
        }
    }
}
