package tech.sud.gip.core.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import tech.sud.gip.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
public class SudRoundFrameLayout extends FrameLayout {
    private final boolean leftBottomCorner;
    private final boolean leftTopCorner;
    private final Path path;
    private final float[] radiusArray;
    private final RectF rectF;
    private final boolean rightBottomCorner;
    private final boolean rightTopCorner;

    public SudRoundFrameLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.leftTopCorner || this.leftBottomCorner || this.rightTopCorner || this.rightBottomCorner) {
            canvas.clipPath(this.path);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.rectF.right = getMeasuredWidth();
        this.rectF.bottom = getMeasuredHeight();
        this.path.reset();
        this.path.addRoundRect(this.rectF, this.radiusArray, Path.Direction.CW);
    }

    public SudRoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SudRoundFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.radiusArray = fArr;
        this.path = new Path();
        this.rectF = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.fsm_mgp_RoundFrameLayout, i10, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.fsm_mgp_RoundFrameLayout_sudTopLeftEnabled, true);
        this.leftTopCorner = z10;
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.fsm_mgp_RoundFrameLayout_sudTopRightEnabled, true);
        this.rightTopCorner = z11;
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.fsm_mgp_RoundFrameLayout_sudBottomLeftEnabled, true);
        this.leftBottomCorner = z12;
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.fsm_mgp_RoundFrameLayout_sudBottomRightEnabled, true);
        this.rightBottomCorner = z13;
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.fsm_mgp_RoundFrameLayout_sudCornerRadius, 0.0f);
        if (z10) {
            float f10 = dimension;
            fArr[0] = f10;
            fArr[1] = f10;
        }
        if (z11) {
            float f11 = dimension;
            fArr[2] = f11;
            fArr[3] = f11;
        }
        if (z13) {
            float f12 = dimension;
            fArr[6] = f12;
            fArr[7] = f12;
        }
        if (z12) {
            float f13 = dimension;
            fArr[4] = f13;
            fArr[5] = f13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
