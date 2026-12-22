package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class k extends PopupWindow {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f1457b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1458a;

    public k(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet, i10, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, attributeSet, R$styleable.PopupWindow, i10, i11);
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.PopupWindow_overlapAnchor)) {
            b(m0VarObtainStyledAttributes.getBoolean(R$styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(m0VarObtainStyledAttributes.getDrawable(R$styleable.PopupWindow_android_popupBackground));
        m0VarObtainStyledAttributes.recycle();
    }

    public final void b(boolean z10) {
        if (f1457b) {
            this.f1458a = z10;
        } else {
            androidx.core.widget.m.setOverlapAnchor(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f1457b && this.f1458a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f1457b && this.f1458a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    public k(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f1457b && this.f1458a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
