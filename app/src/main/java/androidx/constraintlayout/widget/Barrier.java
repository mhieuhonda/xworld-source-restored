package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;

/* JADX INFO: loaded from: classes3.dex */
public class Barrier extends ConstraintHelper {
    public static final int BOTTOM = 3;
    public static final int END = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int START = 5;
    public static final int TOP = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.a f12034d;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.f12034d.getAllowsGoneWidget();
    }

    public final void g(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f12033c = i10;
        if (z10) {
            int i11 = this.f12032b;
            if (i11 == 5) {
                this.f12033c = 1;
            } else if (i11 == 6) {
                this.f12033c = 0;
            }
        } else {
            int i12 = this.f12032b;
            if (i12 == 5) {
                this.f12033c = 0;
            } else if (i12 == 6) {
                this.f12033c = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            ((androidx.constraintlayout.core.widgets.a) constraintWidget).setBarrierType(this.f12033c);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f12034d.getAllowsGoneWidget();
    }

    public int getMargin() {
        return this.f12034d.getMargin();
    }

    public int getType() {
        return this.f12032b;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.f12034d = new androidx.constraintlayout.core.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f12034d.setAllowsGoneWidget(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f12034d.setMargin(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mHelperWidget = this.f12034d;
        validateParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void loadParameters(b.a aVar, h hVar, ConstraintLayout.b bVar, SparseArray<ConstraintWidget> sparseArray) {
        super.loadParameters(aVar, hVar, bVar, sparseArray);
        if (hVar instanceof androidx.constraintlayout.core.widgets.a) {
            androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) hVar;
            g(aVar2, aVar.layout.mBarrierDirection, ((androidx.constraintlayout.core.widgets.d) hVar.getParent()).isRtl());
            aVar2.setAllowsGoneWidget(aVar.layout.mBarrierAllowsGoneWidgets);
            aVar2.setMargin(aVar.layout.mBarrierMargin);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void resolveRtl(ConstraintWidget constraintWidget, boolean z10) {
        g(constraintWidget, this.f12032b, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f12034d.setAllowsGoneWidget(z10);
    }

    public void setDpMargin(int i10) {
        this.f12034d.setMargin((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f12034d.setMargin(i10);
    }

    public void setType(int i10) {
        this.f12032b = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }
}
