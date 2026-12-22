package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.m0;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements g.b, n, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f823c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f825b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.n
    public int getWindowAnimations() {
        return this.f825b;
    }

    @Override // androidx.appcompat.view.menu.n
    public void initialize(g gVar) {
        this.f824a = gVar;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean invokeItem(j jVar) {
        return this.f824a.performItemAction(jVar, 0);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        invokeItem((j) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, attributeSet, f823c, i10, 0);
        if (m0VarObtainStyledAttributes.hasValue(0)) {
            setBackgroundDrawable(m0VarObtainStyledAttributes.getDrawable(0));
        }
        if (m0VarObtainStyledAttributes.hasValue(1)) {
            setDivider(m0VarObtainStyledAttributes.getDrawable(1));
        }
        m0VarObtainStyledAttributes.recycle();
    }
}
