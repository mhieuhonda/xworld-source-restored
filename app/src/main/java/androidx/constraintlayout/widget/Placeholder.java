package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes3.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f12078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12079c;

    public Placeholder(Context context) {
        super(context);
        this.f12077a = -1;
        this.f12078b = null;
        this.f12079c = 4;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f12079c);
        this.f12077a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_placeholder);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_placeholder_content) {
                    this.f12077a = typedArrayObtainStyledAttributes.getResourceId(index, this.f12077a);
                } else if (index == R$styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.f12079c = typedArrayObtainStyledAttributes.getInt(index, this.f12079c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f12078b;
    }

    public int getEmptyVisibility() {
        return this.f12079c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f12077a == i10) {
            return;
        }
        View view = this.f12078b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f12078b.getLayoutParams()).f12055j = false;
            this.f12078b = null;
        }
        this.f12077a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f12079c = i10;
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
        if (this.f12078b == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f12078b.getLayoutParams();
        bVar2.f12067v.setVisibility(0);
        ConstraintWidget.DimensionBehaviour horizontalDimensionBehaviour = bVar.f12067v.getHorizontalDimensionBehaviour();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (horizontalDimensionBehaviour != dimensionBehaviour) {
            bVar.f12067v.setWidth(bVar2.f12067v.getWidth());
        }
        if (bVar.f12067v.getVerticalDimensionBehaviour() != dimensionBehaviour) {
            bVar.f12067v.setHeight(bVar2.f12067v.getHeight());
        }
        bVar2.f12067v.setVisibility(8);
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (this.f12077a == -1 && !isInEditMode()) {
            setVisibility(this.f12079c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f12077a);
        this.f12078b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).f12055j = true;
            this.f12078b.setVisibility(0);
            setVisibility(0);
        }
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12077a = -1;
        this.f12078b = null;
        this.f12079c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12077a = -1;
        this.f12078b = null;
        this.f12079c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f12077a = -1;
        this.f12078b = null;
        this.f12079c = 4;
        a(attributeSet);
    }
}
