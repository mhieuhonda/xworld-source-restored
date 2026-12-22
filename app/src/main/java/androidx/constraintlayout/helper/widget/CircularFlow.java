package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class CircularFlow extends VirtualLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f11441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static float f11442o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintLayout f11443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f11445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f11446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f11449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f11450k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Float f11451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f11452m;

    public CircularFlow(Context context) {
        super(context);
    }

    public static int[] removeElementFromArray(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length - 1];
        int i11 = 0;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            if (i12 != i10) {
                iArr2[i11] = iArr[i12];
                i11++;
            }
        }
        return iArr2;
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f11448i = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                g(str.substring(i10).trim());
                return;
            } else {
                g(str.substring(i10, iIndexOf).trim());
                i10 = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f11447h = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                h(str.substring(i10).trim());
                return;
            } else {
                h(str.substring(i10, iIndexOf).trim());
                i10 = iIndexOf + 1;
            }
        }
    }

    public void addViewToCircularFlow(View view, int i10, float f10) {
        if (containsId(view.getId())) {
            return;
        }
        addView(view);
        this.f11448i++;
        float[] angles = getAngles();
        this.f11445f = angles;
        angles[this.f11448i - 1] = f10;
        this.f11447h++;
        int[] radius = getRadius();
        this.f11446g = radius;
        radius[this.f11447h - 1] = (int) (i10 * this.myContext.getResources().getDisplayMetrics().density);
        i();
    }

    public final void g(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.myContext == null || (fArr = this.f11445f) == null) {
            return;
        }
        if (this.f11448i + 1 > fArr.length) {
            this.f11445f = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f11445f[this.f11448i] = Integer.parseInt(str);
        this.f11448i++;
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f11445f, this.f11448i);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f11446g, this.f11447h);
    }

    public final void h(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.myContext == null || (iArr = this.f11446g) == null) {
            return;
        }
        if (this.f11447h + 1 > iArr.length) {
            this.f11446g = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f11446g[this.f11447h] = (int) (Integer.parseInt(str) * this.myContext.getResources().getDisplayMetrics().density);
        this.f11447h++;
    }

    public final void i() {
        this.f11443d = (ConstraintLayout) getParent();
        for (int i10 = 0; i10 < this.mCount; i10++) {
            View viewById = this.f11443d.getViewById(this.mIds[i10]);
            if (viewById != null) {
                int i11 = f11441n;
                float f10 = f11442o;
                int[] iArr = this.f11446g;
                if (iArr == null || i10 >= iArr.length) {
                    Integer num = this.f11452m;
                    if (num == null || num.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + this.mMap.get(Integer.valueOf(viewById.getId())));
                    } else {
                        this.f11447h++;
                        if (this.f11446g == null) {
                            this.f11446g = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f11446g = radius;
                        radius[this.f11447h - 1] = i11;
                    }
                } else {
                    i11 = iArr[i10];
                }
                float[] fArr = this.f11445f;
                if (fArr == null || i10 >= fArr.length) {
                    Float f11 = this.f11451l;
                    if (f11 == null || f11.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + this.mMap.get(Integer.valueOf(viewById.getId())));
                    } else {
                        this.f11448i++;
                        if (this.f11445f == null) {
                            this.f11445f = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f11445f = angles;
                        angles[this.f11448i - 1] = f10;
                    }
                } else {
                    f10 = fArr[i10];
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) viewById.getLayoutParams();
                bVar.circleAngle = f10;
                bVar.circleConstraint = this.f11444e;
                bVar.circleRadius = i11;
                viewById.setLayoutParams(bVar);
            }
        }
        applyLayoutFeatures();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.f11444e = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_angles) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f11449j = string;
                    setAngles(string);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f11450k = string2;
                    setRadius(string2);
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, f11442o));
                    this.f11451l = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == R$styleable.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, f11441n));
                    this.f11452m = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public boolean isUpdatable(View view) {
        return containsId(view.getId()) && indexFromId(view.getId()) != -1;
    }

    public final float[] j(float[] fArr, int i10) {
        return (fArr == null || i10 < 0 || i10 >= this.f11448i) ? fArr : removeElementFromArray(fArr, i10);
    }

    public final int[] k(int[] iArr, int i10) {
        return (iArr == null || i10 < 0 || i10 >= this.f11447h) ? iArr : removeElementFromArray(iArr, i10);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f11449j;
        if (str != null) {
            this.f11445f = new float[1];
            setAngles(str);
        }
        String str2 = this.f11450k;
        if (str2 != null) {
            this.f11446g = new int[1];
            setRadius(str2);
        }
        Float f10 = this.f11451l;
        if (f10 != null) {
            setDefaultAngle(f10.floatValue());
        }
        Integer num = this.f11452m;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        i();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public int removeView(View view) {
        int iRemoveView = super.removeView(view);
        if (iRemoveView == -1) {
            return iRemoveView;
        }
        b bVar = new b();
        bVar.clone(this.f11443d);
        bVar.clear(view.getId(), 8);
        bVar.applyTo(this.f11443d);
        float[] fArr = this.f11445f;
        if (iRemoveView < fArr.length) {
            this.f11445f = j(fArr, iRemoveView);
            this.f11448i--;
        }
        int[] iArr = this.f11446g;
        if (iRemoveView < iArr.length) {
            this.f11446g = k(iArr, iRemoveView);
            this.f11447h--;
        }
        i();
        return iRemoveView;
    }

    public void setDefaultAngle(float f10) {
        f11442o = f10;
    }

    public void setDefaultRadius(int i10) {
        f11441n = i10;
    }

    public void updateAngle(View view, float f10) {
        if (!isUpdatable(view)) {
            Log.e("CircularFlow", "It was not possible to update angle to view with id: " + view.getId());
            return;
        }
        int iIndexFromId = indexFromId(view.getId());
        if (iIndexFromId > this.f11445f.length) {
            return;
        }
        float[] angles = getAngles();
        this.f11445f = angles;
        angles[iIndexFromId] = f10;
        i();
    }

    public void updateRadius(View view, int i10) {
        if (!isUpdatable(view)) {
            Log.e("CircularFlow", "It was not possible to update radius to view with id: " + view.getId());
            return;
        }
        int iIndexFromId = indexFromId(view.getId());
        if (iIndexFromId > this.f11446g.length) {
            return;
        }
        int[] radius = getRadius();
        this.f11446g = radius;
        radius[iIndexFromId] = (int) (i10 * this.myContext.getResources().getDisplayMetrics().density);
        i();
    }

    public void updateReference(View view, int i10, float f10) {
        if (!isUpdatable(view)) {
            Log.e("CircularFlow", "It was not possible to update radius and angle to view with id: " + view.getId());
            return;
        }
        int iIndexFromId = indexFromId(view.getId());
        if (getAngles().length > iIndexFromId) {
            float[] angles = getAngles();
            this.f11445f = angles;
            angles[iIndexFromId] = f10;
        }
        if (getRadius().length > iIndexFromId) {
            int[] radius = getRadius();
            this.f11446g = radius;
            radius[iIndexFromId] = (int) (i10 * this.myContext.getResources().getDisplayMetrics().density);
        }
        i();
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public static float[] removeElementFromArray(float[] fArr, int i10) {
        float[] fArr2 = new float[fArr.length - 1];
        int i11 = 0;
        for (int i12 = 0; i12 < fArr.length; i12++) {
            if (i12 != i10) {
                fArr2[i11] = fArr[i12];
                i11++;
            }
        }
        return fArr2;
    }
}
