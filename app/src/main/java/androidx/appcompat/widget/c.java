package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1363a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k0 f1366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k0 f1367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k0 f1368f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1365c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f1364b = f.get();

    public c(View view) {
        this.f1363a = view;
    }

    public final boolean a(Drawable drawable) {
        if (this.f1368f == null) {
            this.f1368f = new k0();
        }
        k0 k0Var = this.f1368f;
        k0Var.a();
        ColorStateList backgroundTintList = q1.getBackgroundTintList(this.f1363a);
        if (backgroundTintList != null) {
            k0Var.mHasTintList = true;
            k0Var.mTintList = backgroundTintList;
        }
        PorterDuff.Mode backgroundTintMode = q1.getBackgroundTintMode(this.f1363a);
        if (backgroundTintMode != null) {
            k0Var.mHasTintMode = true;
            k0Var.mTintMode = backgroundTintMode;
        }
        if (!k0Var.mHasTintList && !k0Var.mHasTintMode) {
            return false;
        }
        f.d(drawable, k0Var, this.f1363a.getDrawableState());
        return true;
    }

    public void b() {
        Drawable background = this.f1363a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            k0 k0Var = this.f1367e;
            if (k0Var != null) {
                f.d(background, k0Var, this.f1363a.getDrawableState());
                return;
            }
            k0 k0Var2 = this.f1366d;
            if (k0Var2 != null) {
                f.d(background, k0Var2, this.f1363a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        k0 k0Var = this.f1367e;
        if (k0Var != null) {
            return k0Var.mTintList;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        k0 k0Var = this.f1367e;
        if (k0Var != null) {
            return k0Var.mTintMode;
        }
        return null;
    }

    public void e(AttributeSet attributeSet, int i10) {
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(this.f1363a.getContext(), attributeSet, R$styleable.ViewBackgroundHelper, i10, 0);
        View view = this.f1363a;
        q1.saveAttributeDataForStyleable(view, view.getContext(), R$styleable.ViewBackgroundHelper, attributeSet, m0VarObtainStyledAttributes.getWrappedTypeArray(), i10, 0);
        try {
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.ViewBackgroundHelper_android_background)) {
                this.f1365c = m0VarObtainStyledAttributes.getResourceId(R$styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListC = this.f1364b.c(this.f1363a.getContext(), this.f1365c);
                if (colorStateListC != null) {
                    h(colorStateListC);
                }
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.ViewBackgroundHelper_backgroundTint)) {
                q1.setBackgroundTintList(this.f1363a, m0VarObtainStyledAttributes.getColorStateList(R$styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (m0VarObtainStyledAttributes.hasValue(R$styleable.ViewBackgroundHelper_backgroundTintMode)) {
                q1.setBackgroundTintMode(this.f1363a, z.parseTintMode(m0VarObtainStyledAttributes.getInt(R$styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
            m0VarObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            m0VarObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void f(Drawable drawable) {
        this.f1365c = -1;
        h(null);
        b();
    }

    public void g(int i10) {
        this.f1365c = i10;
        f fVar = this.f1364b;
        h(fVar != null ? fVar.c(this.f1363a.getContext(), i10) : null);
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1366d == null) {
                this.f1366d = new k0();
            }
            k0 k0Var = this.f1366d;
            k0Var.mTintList = colorStateList;
            k0Var.mHasTintList = true;
        } else {
            this.f1366d = null;
        }
        b();
    }

    public void i(ColorStateList colorStateList) {
        if (this.f1367e == null) {
            this.f1367e = new k0();
        }
        k0 k0Var = this.f1367e;
        k0Var.mTintList = colorStateList;
        k0Var.mHasTintList = true;
        b();
    }

    public void j(PorterDuff.Mode mode) {
        if (this.f1367e == null) {
            this.f1367e = new k0();
        }
        k0 k0Var = this.f1367e;
        k0Var.mTintMode = mode;
        k0Var.mHasTintMode = true;
        b();
    }

    public final boolean k() {
        return this.f1366d != null;
    }
}
