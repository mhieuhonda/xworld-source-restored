package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.MenuPopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f980v = R$layout.abc_popup_menu_item_layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MenuPopupWindow f988i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PopupWindow.OnDismissListener f991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f993n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m.a f994o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewTreeObserver f995p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f996q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f997r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f998s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1000u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewTreeObserver.OnGlobalLayoutListener f989j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f990k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f999t = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.isShowing() || q.this.f988i.isModal()) {
                return;
            }
            View view = q.this.f993n;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f988i.show();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f995p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f995p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f995p.removeGlobalOnLayoutListener(qVar.f989j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f981b = context;
        this.f982c = gVar;
        this.f984e = z10;
        this.f983d = new f(gVar, LayoutInflater.from(context), z10, f980v);
        this.f986g = i10;
        this.f987h = i11;
        Resources resources = context.getResources();
        this.f985f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f992m = view;
        this.f988i = new MenuPopupWindow(context, null, i10, i11);
        gVar.addMenuPresenter(this, context);
    }

    public final boolean a() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f996q || (view = this.f992m) == null) {
            return false;
        }
        this.f993n = view;
        this.f988i.setOnDismissListener(this);
        this.f988i.setOnItemClickListener(this);
        this.f988i.setModal(true);
        View view2 = this.f993n;
        boolean z10 = this.f995p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f995p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f989j);
        }
        view2.addOnAttachStateChangeListener(this.f990k);
        this.f988i.setAnchorView(view2);
        this.f988i.setDropDownGravity(this.f999t);
        if (!this.f997r) {
            this.f998s = k.measureIndividualMenuWidth(this.f983d, null, this.f981b, this.f985f);
            this.f997r = true;
        }
        this.f988i.setContentWidth(this.f998s);
        this.f988i.setInputMethodMode(2);
        this.f988i.setEpicenterBounds(getEpicenterBounds());
        this.f988i.show();
        ListView listView = this.f988i.getListView();
        listView.setOnKeyListener(this);
        if (this.f1000u && this.f982c.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f981b).inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f982c.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            listView.addHeaderView(frameLayout, null, false);
        }
        this.f988i.setAdapter(this.f983d);
        this.f988i.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void addMenu(g gVar) {
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.p
    public void dismiss() {
        if (isShowing()) {
            this.f988i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.p
    public ListView getListView() {
        return this.f988i.getListView();
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.p
    public boolean isShowing() {
        return !this.f996q && this.f988i.isShowing();
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        if (gVar != this.f982c) {
            return;
        }
        dismiss();
        m.a aVar = this.f994o;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f996q = true;
        this.f982c.close();
        ViewTreeObserver viewTreeObserver = this.f995p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f995p = this.f993n.getViewTreeObserver();
            }
            this.f995p.removeGlobalOnLayoutListener(this.f989j);
            this.f995p = null;
        }
        this.f993n.removeOnAttachStateChangeListener(this.f990k);
        PopupWindow.OnDismissListener onDismissListener = this.f991l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f981b, rVar, this.f993n, this.f984e, this.f986g, this.f987h);
            lVar.setPresenterCallback(this.f994o);
            lVar.setForceShowIcon(k.shouldPreserveIconSpacing(rVar));
            lVar.setOnDismissListener(this.f991l);
            this.f991l = null;
            this.f982c.close(false);
            int horizontalOffset = this.f988i.getHorizontalOffset();
            int verticalOffset = this.f988i.getVerticalOffset();
            if ((Gravity.getAbsoluteGravity(this.f999t, this.f992m.getLayoutDirection()) & 7) == 5) {
                horizontalOffset += this.f992m.getWidth();
            }
            if (lVar.tryShow(horizontalOffset, verticalOffset)) {
                m.a aVar = this.f994o;
                if (aVar == null) {
                    return true;
                }
                aVar.onOpenSubMenu(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setAnchorView(View view) {
        this.f992m = view;
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f994o = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setForceShowIcon(boolean z10) {
        this.f983d.setForceShowIcon(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void setGravity(int i10) {
        this.f999t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setHorizontalOffset(int i10) {
        this.f988i.setHorizontalOffset(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f991l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setShowTitle(boolean z10) {
        this.f1000u = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void setVerticalOffset(int i10) {
        this.f988i.setVerticalOffset(i10);
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.p
    public void show() {
        if (!a()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.k, androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        this.f997r = false;
        f fVar = this.f983d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }
}
