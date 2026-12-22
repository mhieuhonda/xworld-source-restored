package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AndroidTextToolbar implements e5 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f9834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ActionMode f9835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g4.b f9836c = new g4.b(new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidTextToolbar$textActionModeCallback$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.this$0.f9835b = null;
        }
    }, null, null, null, null, null, 62, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextToolbarStatus f9837d = TextToolbarStatus.Hidden;

    public AndroidTextToolbar(@NotNull View view) {
        this.f9834a = view;
    }

    @Override // androidx.compose.ui.platform.e5
    @NotNull
    public TextToolbarStatus getStatus() {
        return this.f9837d;
    }

    @Override // androidx.compose.ui.platform.e5
    public void hide() {
        this.f9837d = TextToolbarStatus.Hidden;
        ActionMode actionMode = this.f9835b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f9835b = null;
    }

    @Override // androidx.compose.ui.platform.e5
    public void showMenu(@NotNull z3.h hVar, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        this.f9836c.setRect(hVar);
        this.f9836c.setOnCopyRequested(function0);
        this.f9836c.setOnCutRequested(function03);
        this.f9836c.setOnPasteRequested(function02);
        this.f9836c.setOnSelectAllRequested(function04);
        ActionMode actionMode = this.f9835b;
        if (actionMode == null) {
            this.f9837d = TextToolbarStatus.Shown;
            this.f9835b = f5.INSTANCE.startActionMode(this.f9834a, new g4.a(this.f9836c), 1);
        } else if (actionMode != null) {
            actionMode.invalidate();
        }
    }
}
