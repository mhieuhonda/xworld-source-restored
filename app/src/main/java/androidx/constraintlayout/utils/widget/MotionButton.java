package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class MotionButton extends AppCompatButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Path f11988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewOutlineProvider f11989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f11990e;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), (Math.min(r3, r4) * MotionButton.this.f11986a) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f11987b);
        }
    }

    public MotionButton(Context context) {
        super(context);
        this.f11986a = 0.0f;
        this.f11987b = Float.NaN;
        c(context, null);
    }

    private void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.f11987b;
    }

    public float getRoundPercent() {
        return this.f11986a;
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f11987b = f10;
            float f11 = this.f11986a;
            this.f11986a = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f11987b != f10;
        this.f11987b = f10;
        if (f10 != 0.0f) {
            if (this.f11988c == null) {
                this.f11988c = new Path();
            }
            if (this.f11990e == null) {
                this.f11990e = new RectF();
            }
            if (this.f11989d == null) {
                b bVar = new b();
                this.f11989d = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f11990e.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f11988c.reset();
            Path path = this.f11988c;
            RectF rectF = this.f11990e;
            float f12 = this.f11987b;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f11986a != f10;
        this.f11986a = f10;
        if (f10 != 0.0f) {
            if (this.f11988c == null) {
                this.f11988c = new Path();
            }
            if (this.f11990e == null) {
                this.f11990e = new RectF();
            }
            if (this.f11989d == null) {
                a aVar = new a();
                this.f11989d = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f11986a) / 2.0f;
            this.f11990e.set(0.0f, 0.0f, width, height);
            this.f11988c.reset();
            this.f11988c.addRoundRect(this.f11990e, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11986a = 0.0f;
        this.f11987b = Float.NaN;
        c(context, attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11986a = 0.0f;
        this.f11987b = Float.NaN;
        c(context, attributeSet);
    }
}
