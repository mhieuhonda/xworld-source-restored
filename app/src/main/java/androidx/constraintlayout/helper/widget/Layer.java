package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.camera.video.b;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class Layer extends ConstraintHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ConstraintLayout f11457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View[] f11461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11465m;
    protected float mComputedCenterX;
    protected float mComputedCenterY;
    protected float mComputedMaxX;
    protected float mComputedMaxY;
    protected float mComputedMinX;
    protected float mComputedMinY;

    public Layer(Context context) {
        super(context);
        this.f11454b = Float.NaN;
        this.f11455c = Float.NaN;
        this.f11456d = Float.NaN;
        this.f11458f = 1.0f;
        this.f11459g = 1.0f;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.f11460h = true;
        this.f11461i = null;
        this.f11462j = 0.0f;
        this.f11463k = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void applyLayoutFeaturesInConstraintSet(ConstraintLayout constraintLayout) {
        applyLayoutFeatures(constraintLayout);
    }

    public void calcCenters() {
        if (this.f11457e == null) {
            return;
        }
        if (this.f11460h || Float.isNaN(this.mComputedCenterX) || Float.isNaN(this.mComputedCenterY)) {
            if (!Float.isNaN(this.f11454b) && !Float.isNaN(this.f11455c)) {
                this.mComputedCenterY = this.f11455c;
                this.mComputedCenterX = this.f11454b;
                return;
            }
            View[] views = getViews(this.f11457e);
            int left = views[0].getLeft();
            int top = views[0].getTop();
            int right = views[0].getRight();
            int bottom = views[0].getBottom();
            for (int i10 = 0; i10 < this.mCount; i10++) {
                View view = views[i10];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.mComputedMaxX = right;
            this.mComputedMaxY = bottom;
            this.mComputedMinX = left;
            this.mComputedMinY = top;
            if (Float.isNaN(this.f11454b)) {
                this.mComputedCenterX = (left + right) / 2;
            } else {
                this.mComputedCenterX = this.f11454b;
            }
            if (Float.isNaN(this.f11455c)) {
                this.mComputedCenterY = (top + bottom) / 2;
            } else {
                this.mComputedCenterY = this.f11455c;
            }
        }
    }

    public final void g() {
        int i10;
        if (this.f11457e == null || (i10 = this.mCount) == 0) {
            return;
        }
        View[] viewArr = this.f11461i;
        if (viewArr == null || viewArr.length != i10) {
            this.f11461i = new View[i10];
        }
        for (int i11 = 0; i11 < this.mCount; i11++) {
            this.f11461i[i11] = this.f11457e.getViewById(this.mIds[i11]);
        }
    }

    public final void h() {
        if (this.f11457e == null) {
            return;
        }
        if (this.f11461i == null) {
            g();
        }
        calcCenters();
        double radians = Float.isNaN(this.f11456d) ? b.AUDIO_AMPLITUDE_NONE : Math.toRadians(this.f11456d);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f10 = this.f11458f;
        float f11 = f10 * fCos;
        float f12 = this.f11459g;
        float f13 = (-f12) * fSin;
        float f14 = f10 * fSin;
        float f15 = f12 * fCos;
        for (int i10 = 0; i10 < this.mCount; i10++) {
            View view = this.f11461i[i10];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f16 = left - this.mComputedCenterX;
            float f17 = top - this.mComputedCenterY;
            float f18 = (((f11 * f16) + (f13 * f17)) - f16) + this.f11462j;
            float f19 = (((f16 * f14) + (f15 * f17)) - f17) + this.f11463k;
            view.setTranslationX(f18);
            view.setTranslationY(f19);
            view.setScaleY(this.f11459g);
            view.setScaleX(this.f11458f);
            if (!Float.isNaN(this.f11456d)) {
                view.setRotation(this.f11456d);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mUseViewMeasure = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_android_visibility) {
                    this.f11464l = true;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_elevation) {
                    this.f11465m = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f11457e = (ConstraintLayout) getParent();
        if (this.f11464l || this.f11465m) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.mCount; i10++) {
                View viewById = this.f11457e.getViewById(this.mIds[i10]);
                if (viewById != null) {
                    if (this.f11464l) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.f11465m && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        applyLayoutFeatures();
    }

    @Override // android.view.View
    public void setPivotX(float f10) {
        this.f11454b = f10;
        h();
    }

    @Override // android.view.View
    public void setPivotY(float f10) {
        this.f11455c = f10;
        h();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f11456d = f10;
        h();
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        this.f11458f = f10;
        h();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        this.f11459g = f10;
        h();
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        this.f11462j = f10;
        h();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        this.f11463k = f10;
        h();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        applyLayoutFeatures();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void updatePostLayout(ConstraintLayout constraintLayout) {
        g();
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        ConstraintWidget constraintWidget = ((ConstraintLayout.b) getLayoutParams()).getConstraintWidget();
        constraintWidget.setWidth(0);
        constraintWidget.setHeight(0);
        calcCenters();
        layout(((int) this.mComputedMinX) - getPaddingLeft(), ((int) this.mComputedMinY) - getPaddingTop(), ((int) this.mComputedMaxX) + getPaddingRight(), ((int) this.mComputedMaxY) + getPaddingBottom());
        h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void updatePreDraw(ConstraintLayout constraintLayout) {
        this.f11457e = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f11456d = rotation;
        } else {
            if (Float.isNaN(this.f11456d)) {
                return;
            }
            this.f11456d = rotation;
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11454b = Float.NaN;
        this.f11455c = Float.NaN;
        this.f11456d = Float.NaN;
        this.f11458f = 1.0f;
        this.f11459g = 1.0f;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.f11460h = true;
        this.f11461i = null;
        this.f11462j = 0.0f;
        this.f11463k = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11454b = Float.NaN;
        this.f11455c = Float.NaN;
        this.f11456d = Float.NaN;
        this.f11458f = 1.0f;
        this.f11459g = 1.0f;
        this.mComputedCenterX = Float.NaN;
        this.mComputedCenterY = Float.NaN;
        this.mComputedMaxX = Float.NaN;
        this.mComputedMaxY = Float.NaN;
        this.mComputedMinX = Float.NaN;
        this.mComputedMinY = Float.NaN;
        this.f11460h = true;
        this.f11461i = null;
        this.f11462j = 0.0f;
        this.f11463k = 0.0f;
    }
}
