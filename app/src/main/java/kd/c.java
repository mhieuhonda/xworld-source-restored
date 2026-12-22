package kd;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.a0;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup.MarginLayoutParams f30110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f30111b;

    public c(View view) {
        this.f30111b = view;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f30110a = marginLayoutParams;
        if (marginLayoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) marginLayoutParams).gravity = a0.START;
        }
    }

    public int getHeight() {
        return this.f30110a.height;
    }

    public int getMarginBottom() {
        return this.f30110a.bottomMargin;
    }

    public int getMarginLeft() {
        return this.f30110a.leftMargin;
    }

    public int getMarginRight() {
        return this.f30110a.rightMargin;
    }

    public int getMarginTop() {
        return this.f30110a.topMargin;
    }

    public int getWidth() {
        return this.f30110a.width;
    }

    public void setHeight(float f10) {
        this.f30110a.height = Math.round(f10);
        this.f30111b.setLayoutParams(this.f30110a);
    }

    public void setMarginBottom(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f30110a;
        marginLayoutParams.bottomMargin = i10;
        this.f30111b.setLayoutParams(marginLayoutParams);
    }

    public void setMarginLeft(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f30110a;
        marginLayoutParams.leftMargin = i10;
        this.f30111b.setLayoutParams(marginLayoutParams);
    }

    public void setMarginRight(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f30110a;
        marginLayoutParams.rightMargin = i10;
        this.f30111b.setLayoutParams(marginLayoutParams);
    }

    public void setMarginTop(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f30110a;
        marginLayoutParams.topMargin = i10;
        this.f30111b.setLayoutParams(marginLayoutParams);
    }

    public void setWidth(float f10) {
        this.f30110a.width = Math.round(f10);
        this.f30111b.setLayoutParams(this.f30110a);
    }
}
