package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;
import androidx.appcompat.view.menu.m;
import androidx.core.view.a0;

/* JADX INFO: loaded from: classes.dex */
public class l implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m.a f974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f976k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PopupWindow.OnDismissListener f977l;

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.onDismiss();
        }
    }

    public l(@NonNull Context context, @NonNull g gVar) {
        this(context, gVar, null, false, R$attr.popupMenuStyle, 0);
    }

    public final k a() {
        Display defaultDisplay = ((WindowManager) this.f966a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        k dVar = Math.min(point.x, point.y) >= this.f966a.getResources().getDimensionPixelSize(R$dimen.abc_cascading_menus_min_smallest_width) ? new d(this.f966a, this.f971f, this.f969d, this.f970e, this.f968c) : new q(this.f966a, this.f967b, this.f971f, this.f969d, this.f970e, this.f968c);
        dVar.addMenu(this.f967b);
        dVar.setOnDismissListener(this.f977l);
        dVar.setAnchorView(this.f971f);
        dVar.setCallback(this.f974i);
        dVar.setForceShowIcon(this.f973h);
        dVar.setGravity(this.f972g);
        return dVar;
    }

    public final void b(int i10, int i11, boolean z10, boolean z11) {
        k popup = getPopup();
        popup.setShowTitle(z11);
        if (z10) {
            if ((a0.getAbsoluteGravity(this.f972g, this.f971f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f971f.getWidth();
            }
            popup.setHorizontalOffset(i10);
            popup.setVerticalOffset(i11);
            int i12 = (int) ((this.f966a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            popup.setEpicenterBounds(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        popup.show();
    }

    @Override // androidx.appcompat.view.menu.i
    public void dismiss() {
        if (isShowing()) {
            this.f975j.dismiss();
        }
    }

    public int getGravity() {
        return this.f972g;
    }

    public ListView getListView() {
        return getPopup().getListView();
    }

    @NonNull
    public k getPopup() {
        if (this.f975j == null) {
            this.f975j = a();
        }
        return this.f975j;
    }

    public boolean isShowing() {
        k kVar = this.f975j;
        return kVar != null && kVar.isShowing();
    }

    public void onDismiss() {
        this.f975j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f976k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void setAnchorView(@NonNull View view) {
        this.f971f = view;
    }

    public void setForceShowIcon(boolean z10) {
        this.f973h = z10;
        k kVar = this.f975j;
        if (kVar != null) {
            kVar.setForceShowIcon(z10);
        }
    }

    public void setGravity(int i10) {
        this.f972g = i10;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f976k = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.i
    public void setPresenterCallback(m.a aVar) {
        this.f974i = aVar;
        k kVar = this.f975j;
        if (kVar != null) {
            kVar.setCallback(aVar);
        }
    }

    public void show() {
        if (!tryShow()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean tryShow() {
        if (isShowing()) {
            return true;
        }
        if (this.f971f == null) {
            return false;
        }
        b(0, 0, false, false);
        return true;
    }

    public l(@NonNull Context context, @NonNull g gVar, @NonNull View view) {
        this(context, gVar, view, false, R$attr.popupMenuStyle, 0);
    }

    public l(@NonNull Context context, @NonNull g gVar, @NonNull View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    public void show(int i10, int i11) {
        if (!tryShow(i10, i11)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public l(@NonNull Context context, @NonNull g gVar, @NonNull View view, boolean z10, int i10, int i11) {
        this.f972g = a0.START;
        this.f977l = new a();
        this.f966a = context;
        this.f967b = gVar;
        this.f971f = view;
        this.f968c = z10;
        this.f969d = i10;
        this.f970e = i11;
    }

    public boolean tryShow(int i10, int i11) {
        if (isShowing()) {
            return true;
        }
        if (this.f971f == null) {
            return false;
        }
        b(i10, i11, true, true);
        return true;
    }
}
