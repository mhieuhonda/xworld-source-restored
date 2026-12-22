package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.m0;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class TabItem extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, attributeSet, R.styleable.TabItem);
        this.text = m0VarObtainStyledAttributes.getText(R.styleable.TabItem_android_text);
        this.icon = m0VarObtainStyledAttributes.getDrawable(R.styleable.TabItem_android_icon);
        this.customLayout = m0VarObtainStyledAttributes.getResourceId(R.styleable.TabItem_android_layout, 0);
        m0VarObtainStyledAttributes.recycle();
    }
}
