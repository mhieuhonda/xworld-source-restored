package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R$styleable;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CheckedTextView f1380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f1381b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f1382c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1383d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1384e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1385f;

    public d(CheckedTextView checkedTextView) {
        this.f1380a = checkedTextView;
    }

    public void a() {
        Drawable checkMarkDrawable = androidx.core.widget.c.getCheckMarkDrawable(this.f1380a);
        if (checkMarkDrawable != null) {
            if (this.f1383d || this.f1384e) {
                Drawable drawableMutate = w4.a.wrap(checkMarkDrawable).mutate();
                if (this.f1383d) {
                    w4.a.setTintList(drawableMutate, this.f1381b);
                }
                if (this.f1384e) {
                    w4.a.setTintMode(drawableMutate, this.f1382c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1380a.getDrawableState());
                }
                this.f1380a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public ColorStateList b() {
        return this.f1381b;
    }

    public PorterDuff.Mode c() {
        return this.f1382c;
    }

    public void d(AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(this.f1380a.getContext(), attributeSet, R$styleable.CheckedTextView, i10, 0);
        CheckedTextView checkedTextView = this.f1380a;
        q1.saveAttributeDataForStyleable(checkedTextView, checkedTextView.getContext(), R$styleable.CheckedTextView, attributeSet, m0VarObtainStyledAttributes.getWrappedTypeArray(), i10, 0);
        try {
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.CheckedTextView_checkMarkCompat) && (resourceId2 = m0VarObtainStyledAttributes.getResourceId(R$styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f1380a;
                    checkedTextView2.setCheckMarkDrawable(o1.a.getDrawable(checkedTextView2.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (m0VarObtainStyledAttributes.hasValue(R$styleable.CheckedTextView_android_checkMark)) {
                        CheckedTextView checkedTextView3 = this.f1380a;
                        checkedTextView3.setCheckMarkDrawable(o1.a.getDrawable(checkedTextView3.getContext(), resourceId));
                    }
                }
            } else if (m0VarObtainStyledAttributes.hasValue(R$styleable.CheckedTextView_android_checkMark) && (resourceId = m0VarObtainStyledAttributes.getResourceId(R$styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView32 = this.f1380a;
                checkedTextView32.setCheckMarkDrawable(o1.a.getDrawable(checkedTextView32.getContext(), resourceId));
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.CheckedTextView_checkMarkTint)) {
                androidx.core.widget.c.setCheckMarkTintList(this.f1380a, m0VarObtainStyledAttributes.getColorStateList(R$styleable.CheckedTextView_checkMarkTint));
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.CheckedTextView_checkMarkTintMode)) {
                androidx.core.widget.c.setCheckMarkTintMode(this.f1380a, z.parseTintMode(m0VarObtainStyledAttributes.getInt(R$styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
            m0VarObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            m0VarObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void e() {
        if (this.f1385f) {
            this.f1385f = false;
        } else {
            this.f1385f = true;
            a();
        }
    }

    public void f(ColorStateList colorStateList) {
        this.f1381b = colorStateList;
        this.f1383d = true;
        a();
    }

    public void g(PorterDuff.Mode mode) {
        this.f1382c = mode;
        this.f1384e = true;
        a();
    }
}
