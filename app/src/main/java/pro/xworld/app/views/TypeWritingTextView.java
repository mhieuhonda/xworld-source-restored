package pro.xworld.app.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes8.dex */
public class TypeWritingTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f42070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DynamicStyle f42072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f42073f;

    public enum DynamicStyle {
        NORMAL(0),
        TYPEWRITING(1);

        private int mValue;

        DynamicStyle(int i10) {
            this.mValue = i10;
        }

        private static DynamicStyle getFromInt(int i10) {
            for (DynamicStyle dynamicStyle : values()) {
                if (dynamicStyle.mValue == i10) {
                    return dynamicStyle;
                }
            }
            return NORMAL;
        }
    }

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (TypeWritingTextView.this.getHeight() <= 0 || TextUtils.isEmpty(TypeWritingTextView.this.getText())) {
                return;
            }
            TypeWritingTextView.this.getLayoutParams().height = TypeWritingTextView.this.getHeight();
            TypeWritingTextView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DynamicStyle.TYPEWRITING != TypeWritingTextView.this.f42072e) {
                TypeWritingTextView typeWritingTextView = TypeWritingTextView.this;
                typeWritingTextView.setText(typeWritingTextView.f42070c);
                TypeWritingTextView.this.f42069b = false;
                TypeWritingTextView.g(TypeWritingTextView.this);
                return;
            }
            TypeWritingTextView typeWritingTextView2 = TypeWritingTextView.this;
            typeWritingTextView2.setText(typeWritingTextView2.f42070c.subSequence(0, TypeWritingTextView.this.f42071d));
            if (TypeWritingTextView.this.f42071d >= TypeWritingTextView.this.f42070c.length()) {
                TypeWritingTextView.g(TypeWritingTextView.this);
                TypeWritingTextView.this.f42069b = false;
                TypeWritingTextView.g(TypeWritingTextView.this);
            } else {
                TypeWritingTextView.g(TypeWritingTextView.this);
                TypeWritingTextView.d(TypeWritingTextView.this);
                TypeWritingTextView typeWritingTextView3 = TypeWritingTextView.this;
                typeWritingTextView3.postDelayed(typeWritingTextView3.f42073f, TypeWritingTextView.this.f42068a);
            }
        }
    }

    public interface c {
    }

    public TypeWritingTextView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ int d(TypeWritingTextView typeWritingTextView) {
        int i10 = typeWritingTextView.f42071d;
        typeWritingTextView.f42071d = i10 + 1;
        return i10;
    }

    public static /* synthetic */ c g(TypeWritingTextView typeWritingTextView) {
        typeWritingTextView.getClass();
        return null;
    }

    private void j(Context context, AttributeSet attributeSet) {
        if (DynamicStyle.TYPEWRITING == this.f42072e) {
            getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    public int getDuration() {
        return this.f42068a;
    }

    public CharSequence getDynamicText() {
        return this.f42070c;
    }

    public boolean isWriting() {
        return this.f42069b;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (DynamicStyle.TYPEWRITING != this.f42072e || TextUtils.isEmpty(getText())) {
            return;
        }
        start();
    }

    public void setDuration(int i10) {
        this.f42068a = i10;
    }

    public void setDynamicText(int i10) {
        this.f42070c = getResources().getText(i10);
    }

    public void setOnDynamicListener(c cVar) {
    }

    public void start() {
        if (this.f42069b) {
            return;
        }
        if (TextUtils.isEmpty(this.f42070c)) {
            this.f42070c = getText();
        }
        this.f42071d = 0;
        if (TextUtils.isEmpty(this.f42070c)) {
            this.f42069b = false;
        } else {
            this.f42069b = true;
            post(this.f42073f);
        }
    }

    public void stopWriting() {
        if (this.f42069b) {
            this.f42072e = DynamicStyle.NORMAL;
        }
    }

    public TypeWritingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setDynamicText(CharSequence charSequence) {
        this.f42070c = charSequence;
    }

    public TypeWritingTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42068a = 30;
        this.f42072e = DynamicStyle.TYPEWRITING;
        this.f42073f = new b();
        j(context, attributeSet);
    }
}
