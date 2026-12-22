package androidx.compose.ui.node;

import androidx.compose.ui.focus.FocusProperties$CC;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements androidx.compose.ui.focus.m {

    @NotNull
    public static final b INSTANCE = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f9605a;

    @Override // androidx.compose.ui.focus.m
    public boolean getCanFocus() {
        Boolean bool = f9605a;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("canFocus is read before it is written");
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getDown() {
        return FocusProperties$CC.a(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getEnd() {
        return FocusProperties$CC.b(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ Function1 getEnter() {
        return FocusProperties$CC.c(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ Function1 getExit() {
        return FocusProperties$CC.d(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getLeft() {
        return FocusProperties$CC.e(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getNext() {
        return FocusProperties$CC.f(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getPrevious() {
        return FocusProperties$CC.g(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getRight() {
        return FocusProperties$CC.h(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getStart() {
        return FocusProperties$CC.i(this);
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public /* bridge */ /* synthetic */ FocusRequester getUp() {
        return FocusProperties$CC.j(this);
    }

    public final boolean isCanFocusSet() {
        return f9605a != null;
    }

    public final void reset() {
        f9605a = null;
    }

    @Override // androidx.compose.ui.focus.m
    public void setCanFocus(boolean z10) {
        f9605a = Boolean.valueOf(z10);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setDown(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.k(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setEnd(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.l(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setEnter(@NotNull Function1 function1) {
        FocusProperties$CC.m(this, function1);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setExit(@NotNull Function1 function1) {
        FocusProperties$CC.n(this, function1);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setLeft(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.o(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setNext(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.p(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setPrevious(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.q(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setRight(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.r(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setStart(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.s(this, focusRequester);
    }

    @Override // androidx.compose.ui.focus.m
    public /* bridge */ /* synthetic */ void setUp(@NotNull FocusRequester focusRequester) {
        FocusProperties$CC.t(this, focusRequester);
    }
}
