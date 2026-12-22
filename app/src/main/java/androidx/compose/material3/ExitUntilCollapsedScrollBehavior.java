package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ExitUntilCollapsedScrollBehavior implements g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TopAppBarState f6925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.f f6926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.v f6927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f6928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.input.nestedscroll.b f6930f;

    public ExitUntilCollapsedScrollBehavior(@NotNull TopAppBarState topAppBarState, androidx.compose.animation.core.f fVar, androidx.compose.animation.core.v vVar, @NotNull Function0<Boolean> function0) {
        this.f6925a = topAppBarState;
        this.f6926b = fVar;
        this.f6927c = vVar;
        this.f6928d = function0;
        this.f6930f = new ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1(this);
    }

    @NotNull
    public final Function0<Boolean> getCanScroll() {
        return this.f6928d;
    }

    @Override // androidx.compose.material3.g4
    public androidx.compose.animation.core.v getFlingAnimationSpec() {
        return this.f6927c;
    }

    @Override // androidx.compose.material3.g4
    @NotNull
    public androidx.compose.ui.input.nestedscroll.b getNestedScrollConnection() {
        return this.f6930f;
    }

    @Override // androidx.compose.material3.g4
    public androidx.compose.animation.core.f getSnapAnimationSpec() {
        return this.f6926b;
    }

    @Override // androidx.compose.material3.g4
    @NotNull
    public TopAppBarState getState() {
        return this.f6925a;
    }

    @Override // androidx.compose.material3.g4
    public boolean isPinned() {
        return this.f6929e;
    }

    public void setNestedScrollConnection(@NotNull androidx.compose.ui.input.nestedscroll.b bVar) {
        this.f6930f = bVar;
    }

    public /* synthetic */ ExitUntilCollapsedScrollBehavior(TopAppBarState topAppBarState, androidx.compose.animation.core.f fVar, androidx.compose.animation.core.v vVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(topAppBarState, fVar, vVar, (i10 & 8) != 0 ? new Function0<Boolean>() { // from class: androidx.compose.material3.ExitUntilCollapsedScrollBehavior.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        } : function0);
    }
}
