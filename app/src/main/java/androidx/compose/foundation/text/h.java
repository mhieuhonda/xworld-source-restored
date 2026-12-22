package androidx.compose.foundation.text;

import androidx.compose.ui.platform.c5;
import androidx.compose.ui.text.input.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h implements i {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c5 f6076a;
    public androidx.compose.ui.focus.h focusManager;
    public j keyboardActions;

    public h(c5 c5Var) {
        this.f6076a = c5Var;
    }

    @Override // androidx.compose.foundation.text.i
    /* JADX INFO: renamed from: defaultKeyboardAction-KlQnJC8, reason: not valid java name */
    public void mo868defaultKeyboardActionKlQnJC8(int i10) {
        w.a aVar = androidx.compose.ui.text.input.w.Companion;
        if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3533getNexteUduSuo())) {
            getFocusManager().mo2224moveFocus3ESFkO8(androidx.compose.ui.focus.d.Companion.m2256getNextdhqQ8s());
            return;
        }
        if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3535getPreviouseUduSuo())) {
            getFocusManager().mo2224moveFocus3ESFkO8(androidx.compose.ui.focus.d.Companion.m2257getPreviousdhqQ8s());
            return;
        }
        if (!androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3531getDoneeUduSuo())) {
            if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3532getGoeUduSuo()) ? true : androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3536getSearcheUduSuo()) ? true : androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3537getSendeUduSuo()) ? true : androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3530getDefaulteUduSuo())) {
                return;
            }
            androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3534getNoneeUduSuo());
        } else {
            c5 c5Var = this.f6076a;
            if (c5Var != null) {
                c5Var.hide();
            }
        }
    }

    @NotNull
    public final androidx.compose.ui.focus.h getFocusManager() {
        androidx.compose.ui.focus.h hVar = this.focusManager;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("focusManager");
        return null;
    }

    @NotNull
    public final j getKeyboardActions() {
        j jVar = this.keyboardActions;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyboardActions");
        return null;
    }

    /* JADX INFO: renamed from: runAction-KlQnJC8, reason: not valid java name */
    public final void m869runActionKlQnJC8(int i10) {
        Function1<i, Unit> onSend;
        w.a aVar = androidx.compose.ui.text.input.w.Companion;
        Unit unit = null;
        if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3531getDoneeUduSuo())) {
            onSend = getKeyboardActions().getOnDone();
        } else if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3532getGoeUduSuo())) {
            onSend = getKeyboardActions().getOnGo();
        } else if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3533getNexteUduSuo())) {
            onSend = getKeyboardActions().getOnNext();
        } else if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3535getPreviouseUduSuo())) {
            onSend = getKeyboardActions().getOnPrevious();
        } else if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3536getSearcheUduSuo())) {
            onSend = getKeyboardActions().getOnSearch();
        } else if (androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3537getSendeUduSuo())) {
            onSend = getKeyboardActions().getOnSend();
        } else {
            if (!(androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3530getDefaulteUduSuo()) ? true : androidx.compose.ui.text.input.w.m3518equalsimpl0(i10, aVar.m3534getNoneeUduSuo()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            onSend = null;
        }
        if (onSend != null) {
            onSend.invoke(this);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            mo868defaultKeyboardActionKlQnJC8(i10);
        }
    }

    public final void setFocusManager(@NotNull androidx.compose.ui.focus.h hVar) {
        this.focusManager = hVar;
    }

    public final void setKeyboardActions(@NotNull j jVar) {
        this.keyboardActions = jVar;
    }
}
