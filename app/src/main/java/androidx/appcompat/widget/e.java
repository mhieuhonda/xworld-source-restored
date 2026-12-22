package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f1386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f1387b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f1388c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1389d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1390e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1391f;

    public e(CompoundButton compoundButton) {
        this.f1386a = compoundButton;
    }

    public void a() {
        Drawable buttonDrawable = androidx.core.widget.d.getButtonDrawable(this.f1386a);
        if (buttonDrawable != null) {
            if (this.f1389d || this.f1390e) {
                Drawable drawableMutate = w4.a.wrap(buttonDrawable).mutate();
                if (this.f1389d) {
                    w4.a.setTintList(drawableMutate, this.f1387b);
                }
                if (this.f1390e) {
                    w4.a.setTintMode(drawableMutate, this.f1388c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1386a.getDrawableState());
                }
                this.f1386a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.f1387b;
    }

    public PorterDuff.Mode c() {
        return this.f1388c;
    }

    public void d(AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(this.f1386a.getContext(), attributeSet, R$styleable.CompoundButton, i10, 0);
        CompoundButton compoundButton = this.f1386a;
        q1.saveAttributeDataForStyleable(compoundButton, compoundButton.getContext(), R$styleable.CompoundButton, attributeSet, m0VarObtainStyledAttributes.getWrappedTypeArray(), i10, 0);
        try {
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.CompoundButton_buttonCompat) && (resourceId2 = m0VarObtainStyledAttributes.getResourceId(R$styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1386a;
                    compoundButton2.setButtonDrawable(o1.a.getDrawable(compoundButton2.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (m0VarObtainStyledAttributes.hasValue(R$styleable.CompoundButton_android_button)) {
                        CompoundButton compoundButton3 = this.f1386a;
                        compoundButton3.setButtonDrawable(o1.a.getDrawable(compoundButton3.getContext(), resourceId));
                    }
                }
            } else if (m0VarObtainStyledAttributes.hasValue(R$styleable.CompoundButton_android_button) && (resourceId = m0VarObtainStyledAttributes.getResourceId(R$styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton32 = this.f1386a;
                compoundButton32.setButtonDrawable(o1.a.getDrawable(compoundButton32.getContext(), resourceId));
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.CompoundButton_buttonTint)) {
                androidx.core.widget.d.setButtonTintList(this.f1386a, m0VarObtainStyledAttributes.getColorStateList(R$styleable.CompoundButton_buttonTint));
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.CompoundButton_buttonTintMode)) {
                androidx.core.widget.d.setButtonTintMode(this.f1386a, z.parseTintMode(m0VarObtainStyledAttributes.getInt(R$styleable.CompoundButton_buttonTintMode, -1), null));
            }
            m0VarObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            m0VarObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void e() {
        if (this.f1391f) {
            this.f1391f = false;
        } else {
            this.f1391f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.f1387b = colorStateList;
        this.f1389d = true;
        a();
    }

    public void g(PorterDuff.Mode mode) {
        this.f1388c = mode;
        this.f1390e = true;
        a();
    }
}
