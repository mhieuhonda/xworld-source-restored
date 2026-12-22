package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.m0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f842q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f841p == null) {
            this.f841p = LayoutInflater.from(getContext());
        }
        return this.f841p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f832g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    public final void a(View view) {
        b(view, -1);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f833h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f833h.getLayoutParams();
        rect.top += this.f833h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final void b(View view, int i10) {
        LinearLayout linearLayout = this.f834i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    public final void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R$layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f830e = checkBox;
        a(checkBox);
    }

    public final void d() {
        ImageView imageView = (ImageView) getInflater().inflate(R$layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f827b = imageView;
        b(imageView, 0);
    }

    public final void e() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R$layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f828c = radioButton;
        a(radioButton);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public j getItemData() {
        return this.f826a;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void initialize(j jVar, int i10) {
        this.f826a = jVar;
        setVisibility(jVar.isVisible() ? 0 : 8);
        setTitle(jVar.e(this));
        setCheckable(jVar.isCheckable());
        setShortcut(jVar.i(), jVar.c());
        setIcon(jVar.getIcon());
        setEnabled(jVar.isEnabled());
        setSubMenuArrowVisible(jVar.hasSubMenu());
        setContentDescription(jVar.getContentDescription());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f835j);
        TextView textView = (TextView) findViewById(R$id.title);
        this.f829d = textView;
        int i10 = this.f836k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f837l, i10);
        }
        this.f831f = (TextView) findViewById(R$id.shortcut);
        ImageView imageView = (ImageView) findViewById(R$id.submenuarrow);
        this.f832g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f839n);
        }
        this.f833h = (ImageView) findViewById(R$id.group_divider);
        this.f834i = (LinearLayout) findViewById(R$id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f827b != null && this.f838m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f827b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f828c == null && this.f830e == null) {
            return;
        }
        if (this.f826a.isExclusiveCheckable()) {
            if (this.f828c == null) {
                e();
            }
            compoundButton = this.f828c;
            view = this.f830e;
        } else {
            if (this.f830e == null) {
                c();
            }
            compoundButton = this.f830e;
            view = this.f828c;
        }
        if (z10) {
            compoundButton.setChecked(this.f826a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f830e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f828c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f826a.isExclusiveCheckable()) {
            if (this.f828c == null) {
                e();
            }
            compoundButton = this.f828c;
        } else {
            if (this.f830e == null) {
                c();
            }
            compoundButton = this.f830e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f842q = z10;
        this.f838m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f833h;
        if (imageView != null) {
            imageView.setVisibility((this.f840o || !z10) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setIcon(Drawable drawable) {
        boolean z10 = this.f826a.shouldShowIcon() || this.f842q;
        if (z10 || this.f838m) {
            ImageView imageView = this.f827b;
            if (imageView == null && drawable == null && !this.f838m) {
                return;
            }
            if (imageView == null) {
                d();
            }
            if (drawable == null && !this.f838m) {
                this.f827b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f827b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f827b.getVisibility() != 0) {
                this.f827b.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setShortcut(boolean z10, char c10) {
        int i10 = (z10 && this.f826a.i()) ? 0 : 8;
        if (i10 == 0) {
            this.f831f.setText(this.f826a.d());
        }
        if (this.f831f.getVisibility() != i10) {
            this.f831f.setVisibility(i10);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f829d.getVisibility() != 8) {
                this.f829d.setVisibility(8);
            }
        } else {
            this.f829d.setText(charSequence);
            if (this.f829d.getVisibility() != 0) {
                this.f829d.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean showsIcon() {
        return this.f842q;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MenuView, i10, 0);
        this.f835j = m0VarObtainStyledAttributes.getDrawable(R$styleable.MenuView_android_itemBackground);
        this.f836k = m0VarObtainStyledAttributes.getResourceId(R$styleable.MenuView_android_itemTextAppearance, -1);
        this.f838m = m0VarObtainStyledAttributes.getBoolean(R$styleable.MenuView_preserveIconSpacing, false);
        this.f837l = context;
        this.f839n = m0VarObtainStyledAttributes.getDrawable(R$styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, R$attr.dropDownListViewStyle, 0);
        this.f840o = typedArrayObtainStyledAttributes.hasValue(0);
        m0VarObtainStyledAttributes.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }
}
