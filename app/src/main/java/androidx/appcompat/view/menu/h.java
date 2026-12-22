package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.R$layout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.menu.m;

/* JADX INFO: loaded from: classes.dex */
public class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AlertDialog f932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m.a f934d;

    public h(g gVar) {
        this.f931a = gVar;
    }

    public void dismiss() {
        AlertDialog alertDialog = this.f932b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f931a.performItemAction((j) this.f933c.getAdapter().getItem(i10), 0);
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void onCloseMenu(@NonNull g gVar, boolean z10) {
        if (z10 || gVar == this.f931a) {
            dismiss();
        }
        m.a aVar = this.f934d;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f933c.onCloseMenu(this.f931a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f932b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f932b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f931a.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f931a.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean onOpenSubMenu(@NonNull g gVar) {
        m.a aVar = this.f934d;
        if (aVar != null) {
            return aVar.onOpenSubMenu(gVar);
        }
        return false;
    }

    public void setPresenterCallback(m.a aVar) {
        this.f934d = aVar;
    }

    public void show(IBinder iBinder) {
        g gVar = this.f931a;
        AlertDialog.a aVar = new AlertDialog.a(gVar.getContext());
        e eVar = new e(aVar.getContext(), R$layout.abc_list_menu_item_layout);
        this.f933c = eVar;
        eVar.setCallback(this);
        this.f931a.addMenuPresenter(this.f933c);
        aVar.setAdapter(this.f933c.getAdapter(), this);
        View headerView = gVar.getHeaderView();
        if (headerView != null) {
            aVar.setCustomTitle(headerView);
        } else {
            aVar.setIcon(gVar.getHeaderIcon()).setTitle(gVar.getHeaderTitle());
        }
        aVar.setOnKeyListener(this);
        AlertDialog alertDialogCreate = aVar.create();
        this.f932b = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f932b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f932b.show();
    }
}
