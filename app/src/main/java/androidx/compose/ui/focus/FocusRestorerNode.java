package androidx.compose.ui.focus;

import androidx.compose.ui.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FocusRestorerNode extends m.c implements o, t {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function0 f8516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Function1 f8517o = new Function1<d, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onExit$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ FocusRequester invoke(d dVar) {
            return m2230invoke3ESFkO8(dVar.m2249unboximpl());
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final FocusRequester m2230invoke3ESFkO8(int i10) {
            FocusRequesterModifierNodeKt.saveFocusedChild(this.this$0);
            return FocusRequester.Companion.getDefault();
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Function1 f8518p = new Function1<d, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusRestorerNode$onEnter$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ FocusRequester invoke(d dVar) {
            return m2229invoke3ESFkO8(dVar.m2249unboximpl());
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final FocusRequester m2229invoke3ESFkO8(int i10) {
            FocusRequester focusRequesterInvoke;
            if (FocusRequesterModifierNodeKt.restoreFocusedChild(this.this$0)) {
                return FocusRequester.Companion.getCancel();
            }
            Function0<FocusRequester> onRestoreFailed = this.this$0.getOnRestoreFailed();
            return (onRestoreFailed == null || (focusRequesterInvoke = onRestoreFailed.invoke()) == null) ? FocusRequester.Companion.getDefault() : focusRequesterInvoke;
        }
    };

    public FocusRestorerNode(Function0<FocusRequester> function0) {
        this.f8516n = function0;
    }

    @Override // androidx.compose.ui.focus.o
    public void applyFocusProperties(@NotNull m mVar) {
        mVar.setEnter(this.f8518p);
        mVar.setExit(this.f8517o);
    }

    public final Function0<FocusRequester> getOnRestoreFailed() {
        return this.f8516n;
    }

    public final void setOnRestoreFailed(Function0<FocusRequester> function0) {
        this.f8516n = function0;
    }
}
