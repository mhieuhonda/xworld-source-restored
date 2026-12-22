package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.core.view.k1;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements k1, a0, androidx.core.widget.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1145d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f1147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f1148c;

    public AppCompatMultiAutoCompleteTextView(@NonNull Context context) {
        this(context, null);
    }

    public void a(g gVar) {
        KeyListener keyListener = getKeyListener();
        if (gVar.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = gVar.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c cVar = this.f1146a;
        if (cVar != null) {
            cVar.b();
        }
        p pVar = this.f1147b;
        if (pVar != null) {
            pVar.b();
        }
    }

    @Override // androidx.core.view.k1
    public ColorStateList getSupportBackgroundTintList() {
        c cVar = this.f1146a;
        if (cVar != null) {
            return cVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.k1
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c cVar = this.f1146a;
        if (cVar != null) {
            return cVar.d();
        }
        return null;
    }

    @Override // androidx.core.widget.r
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1147b.j();
    }

    @Override // androidx.core.widget.r
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1147b.k();
    }

    @Override // androidx.appcompat.widget.a0
    public boolean isEmojiCompatEnabled() {
        return this.f1148c.c();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f1148c.e(i.a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c cVar = this.f1146a;
        if (cVar != null) {
            cVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        c cVar = this.f1146a;
        if (cVar != null) {
            cVar.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        p pVar = this.f1147b;
        if (pVar != null) {
            pVar.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        p pVar = this.f1147b;
        if (pVar != null) {
            pVar.p();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(o1.a.getDrawable(getContext(), i10));
    }

    @Override // androidx.appcompat.widget.a0
    public void setEmojiCompatEnabled(boolean z10) {
        this.f1148c.f(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f1148c.a(keyListener));
    }

    @Override // androidx.core.view.k1
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c cVar = this.f1146a;
        if (cVar != null) {
            cVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.k1
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c cVar = this.f1146a;
        if (cVar != null) {
            cVar.j(mode);
        }
    }

    @Override // androidx.core.widget.r
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1147b.w(colorStateList);
        this.f1147b.b();
    }

    @Override // androidx.core.widget.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1147b.x(mode);
        this.f1147b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        p pVar = this.f1147b;
        if (pVar != null) {
            pVar.q(context, i10);
        }
    }

    public AppCompatMultiAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
    }

    public AppCompatMultiAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(j0.wrap(context), attributeSet, i10);
        i0.checkAppCompatTheme(this, getContext());
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(getContext(), attributeSet, f1145d, i10, 0);
        if (m0VarObtainStyledAttributes.hasValue(0)) {
            setDropDownBackgroundDrawable(m0VarObtainStyledAttributes.getDrawable(0));
        }
        m0VarObtainStyledAttributes.recycle();
        c cVar = new c(this);
        this.f1146a = cVar;
        cVar.e(attributeSet, i10);
        p pVar = new p(this);
        this.f1147b = pVar;
        pVar.m(attributeSet, i10);
        pVar.b();
        g gVar = new g(this);
        this.f1148c = gVar;
        gVar.d(attributeSet, i10);
        a(gVar);
    }
}
