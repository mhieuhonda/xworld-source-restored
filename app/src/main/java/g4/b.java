package g4;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z3.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f25084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f25085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f25086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f25087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f25088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f25089f;

    public b() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final void a(Menu menu, MenuItemOption menuItemOption, Function0 function0) {
        if (function0 != null && menu.findItem(menuItemOption.getId()) == null) {
            addMenuItem$ui_release(menu, menuItemOption);
        } else {
            if (function0 != null || menu.findItem(menuItemOption.getId()) == null) {
                return;
            }
            menu.removeItem(menuItemOption.getId());
        }
    }

    public final void addMenuItem$ui_release(@NotNull Menu menu, @NotNull MenuItemOption menuItemOption) {
        menu.add(0, menuItemOption.getId(), menuItemOption.getOrder(), menuItemOption.getTitleResource()).setShowAsAction(1);
    }

    public final Function0<Unit> getOnActionModeDestroy() {
        return this.f25084a;
    }

    public final Function0<Unit> getOnCopyRequested() {
        return this.f25086c;
    }

    public final Function0<Unit> getOnCutRequested() {
        return this.f25088e;
    }

    public final Function0<Unit> getOnPasteRequested() {
        return this.f25087d;
    }

    public final Function0<Unit> getOnSelectAllRequested() {
        return this.f25089f;
    }

    @NotNull
    public final h getRect() {
        return this.f25085b;
    }

    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        Intrinsics.checkNotNull(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == MenuItemOption.Copy.getId()) {
            Function0 function0 = this.f25086c;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (itemId == MenuItemOption.Paste.getId()) {
            Function0 function02 = this.f25087d;
            if (function02 != null) {
                function02.invoke();
            }
        } else if (itemId == MenuItemOption.Cut.getId()) {
            Function0 function03 = this.f25088e;
            if (function03 != null) {
                function03.invoke();
            }
        } else {
            if (itemId != MenuItemOption.SelectAll.getId()) {
                return false;
            }
            Function0 function04 = this.f25089f;
            if (function04 != null) {
                function04.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (this.f25086c != null) {
            addMenuItem$ui_release(menu, MenuItemOption.Copy);
        }
        if (this.f25087d != null) {
            addMenuItem$ui_release(menu, MenuItemOption.Paste);
        }
        if (this.f25088e != null) {
            addMenuItem$ui_release(menu, MenuItemOption.Cut);
        }
        if (this.f25089f == null) {
            return true;
        }
        addMenuItem$ui_release(menu, MenuItemOption.SelectAll);
        return true;
    }

    public final void onDestroyActionMode() {
        Function0 function0 = this.f25084a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        updateMenuItems$ui_release(menu);
        return true;
    }

    public final void setOnCopyRequested(Function0<Unit> function0) {
        this.f25086c = function0;
    }

    public final void setOnCutRequested(Function0<Unit> function0) {
        this.f25088e = function0;
    }

    public final void setOnPasteRequested(Function0<Unit> function0) {
        this.f25087d = function0;
    }

    public final void setOnSelectAllRequested(Function0<Unit> function0) {
        this.f25089f = function0;
    }

    public final void setRect(@NotNull h hVar) {
        this.f25085b = hVar;
    }

    public final void updateMenuItems$ui_release(@NotNull Menu menu) {
        a(menu, MenuItemOption.Copy, this.f25086c);
        a(menu, MenuItemOption.Paste, this.f25087d);
        a(menu, MenuItemOption.Cut, this.f25088e);
        a(menu, MenuItemOption.SelectAll, this.f25089f);
    }

    public b(Function0<Unit> function0, @NotNull h hVar, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05) {
        this.f25084a = function0;
        this.f25085b = hVar;
        this.f25086c = function02;
        this.f25087d = function03;
        this.f25088e = function04;
        this.f25089f = function05;
    }

    public /* synthetic */ b(Function0 function0, h hVar, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function0, (i10 & 2) != 0 ? h.Companion.getZero() : hVar, (i10 & 4) != 0 ? null : function02, (i10 & 8) != 0 ? null : function03, (i10 & 16) != 0 ? null : function04, (i10 & 32) != 0 ? null : function05);
    }
}
