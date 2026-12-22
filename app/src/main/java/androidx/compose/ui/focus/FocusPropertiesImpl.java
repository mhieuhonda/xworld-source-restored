package androidx.compose.ui.focus;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FocusPropertiesImpl implements m {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8500a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FocusRequester f8501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FocusRequester f8502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FocusRequester f8503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FocusRequester f8504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FocusRequester f8505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FocusRequester f8506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FocusRequester f8507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FocusRequester f8508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function1 f8509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function1 f8510k;

    public FocusPropertiesImpl() {
        FocusRequester.a aVar = FocusRequester.Companion;
        this.f8501b = aVar.getDefault();
        this.f8502c = aVar.getDefault();
        this.f8503d = aVar.getDefault();
        this.f8504e = aVar.getDefault();
        this.f8505f = aVar.getDefault();
        this.f8506g = aVar.getDefault();
        this.f8507h = aVar.getDefault();
        this.f8508i = aVar.getDefault();
        this.f8509j = new Function1<d, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$enter$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ FocusRequester invoke(d dVar) {
                return m2227invoke3ESFkO8(dVar.m2249unboximpl());
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
            public final FocusRequester m2227invoke3ESFkO8(int i10) {
                return FocusRequester.Companion.getDefault();
            }
        };
        this.f8510k = new Function1<d, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$exit$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ FocusRequester invoke(d dVar) {
                return m2228invoke3ESFkO8(dVar.m2249unboximpl());
            }

            @NotNull
            /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
            public final FocusRequester m2228invoke3ESFkO8(int i10) {
                return FocusRequester.Companion.getDefault();
            }
        };
    }

    public static /* synthetic */ void getEnter$annotations() {
    }

    public static /* synthetic */ void getExit$annotations() {
    }

    @Override // androidx.compose.ui.focus.m
    public boolean getCanFocus() {
        return this.f8500a;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getDown() {
        return this.f8504e;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getEnd() {
        return this.f8508i;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public Function1<d, FocusRequester> getEnter() {
        return this.f8509j;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public Function1<d, FocusRequester> getExit() {
        return this.f8510k;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getLeft() {
        return this.f8505f;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getNext() {
        return this.f8501b;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getPrevious() {
        return this.f8502c;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getRight() {
        return this.f8506g;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getStart() {
        return this.f8507h;
    }

    @Override // androidx.compose.ui.focus.m
    @NotNull
    public FocusRequester getUp() {
        return this.f8503d;
    }

    @Override // androidx.compose.ui.focus.m
    public void setCanFocus(boolean z10) {
        this.f8500a = z10;
    }

    @Override // androidx.compose.ui.focus.m
    public void setDown(@NotNull FocusRequester focusRequester) {
        this.f8504e = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setEnd(@NotNull FocusRequester focusRequester) {
        this.f8508i = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setEnter(@NotNull Function1<? super d, FocusRequester> function1) {
        this.f8509j = function1;
    }

    @Override // androidx.compose.ui.focus.m
    public void setExit(@NotNull Function1<? super d, FocusRequester> function1) {
        this.f8510k = function1;
    }

    @Override // androidx.compose.ui.focus.m
    public void setLeft(@NotNull FocusRequester focusRequester) {
        this.f8505f = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setNext(@NotNull FocusRequester focusRequester) {
        this.f8501b = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setPrevious(@NotNull FocusRequester focusRequester) {
        this.f8502c = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setRight(@NotNull FocusRequester focusRequester) {
        this.f8506g = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setStart(@NotNull FocusRequester focusRequester) {
        this.f8507h = focusRequester;
    }

    @Override // androidx.compose.ui.focus.m
    public void setUp(@NotNull FocusRequester focusRequester) {
        this.f8503d = focusRequester;
    }
}
