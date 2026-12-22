package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f11976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f11977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f11978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f11981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11985j;
    protected String mText;

    public MockView(Context context) {
        super(context);
        this.f11976a = new Paint();
        this.f11977b = new Paint();
        this.f11978c = new Paint();
        this.f11979d = true;
        this.f11980e = true;
        this.mText = null;
        this.f11981f = new Rect();
        this.f11982g = Color.argb(255, 0, 0, 0);
        this.f11983h = Color.argb(255, 200, 200, 200);
        this.f11984i = Color.argb(255, 50, 50, 50);
        this.f11985j = 4;
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MockView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MockView_mock_label) {
                    this.mText = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R$styleable.MockView_mock_showDiagonals) {
                    this.f11979d = typedArrayObtainStyledAttributes.getBoolean(index, this.f11979d);
                } else if (index == R$styleable.MockView_mock_diagonalsColor) {
                    this.f11982g = typedArrayObtainStyledAttributes.getColor(index, this.f11982g);
                } else if (index == R$styleable.MockView_mock_labelBackgroundColor) {
                    this.f11984i = typedArrayObtainStyledAttributes.getColor(index, this.f11984i);
                } else if (index == R$styleable.MockView_mock_labelColor) {
                    this.f11983h = typedArrayObtainStyledAttributes.getColor(index, this.f11983h);
                } else if (index == R$styleable.MockView_mock_showLabel) {
                    this.f11980e = typedArrayObtainStyledAttributes.getBoolean(index, this.f11980e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mText == null) {
            try {
                this.mText = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f11976a.setColor(this.f11982g);
        this.f11976a.setAntiAlias(true);
        this.f11977b.setColor(this.f11983h);
        this.f11977b.setAntiAlias(true);
        this.f11978c.setColor(this.f11984i);
        this.f11985j = Math.round(this.f11985j * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f11979d) {
            width--;
            height--;
            float f10 = width;
            float f11 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f10, f11, this.f11976a);
            canvas2.drawLine(0.0f, f11, f10, 0.0f, this.f11976a);
            canvas2.drawLine(0.0f, 0.0f, f10, 0.0f, this.f11976a);
            canvas2.drawLine(f10, 0.0f, f10, f11, this.f11976a);
            canvas2.drawLine(f10, f11, 0.0f, f11, this.f11976a);
            canvas2.drawLine(0.0f, f11, 0.0f, 0.0f, this.f11976a);
        } else {
            canvas2 = canvas;
        }
        String str = this.mText;
        if (str == null || !this.f11980e) {
            return;
        }
        this.f11977b.getTextBounds(str, 0, str.length(), this.f11981f);
        float fWidth = (width - this.f11981f.width()) / 2.0f;
        float fHeight = ((height - this.f11981f.height()) / 2.0f) + this.f11981f.height();
        this.f11981f.offset((int) fWidth, (int) fHeight);
        Rect rect = this.f11981f;
        int i10 = rect.left;
        int i11 = this.f11985j;
        rect.set(i10 - i11, rect.top - i11, rect.right + i11, rect.bottom + i11);
        canvas2.drawRect(this.f11981f, this.f11978c);
        canvas2.drawText(this.mText, fWidth, fHeight, this.f11977b);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11976a = new Paint();
        this.f11977b = new Paint();
        this.f11978c = new Paint();
        this.f11979d = true;
        this.f11980e = true;
        this.mText = null;
        this.f11981f = new Rect();
        this.f11982g = Color.argb(255, 0, 0, 0);
        this.f11983h = Color.argb(255, 200, 200, 200);
        this.f11984i = Color.argb(255, 50, 50, 50);
        this.f11985j = 4;
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11976a = new Paint();
        this.f11977b = new Paint();
        this.f11978c = new Paint();
        this.f11979d = true;
        this.f11980e = true;
        this.mText = null;
        this.f11981f = new Rect();
        this.f11982g = Color.argb(255, 0, 0, 0);
        this.f11983h = Color.argb(255, 200, 200, 200);
        this.f11984i = Color.argb(255, 50, 50, 50);
        this.f11985j = 4;
        a(context, attributeSet);
    }
}
