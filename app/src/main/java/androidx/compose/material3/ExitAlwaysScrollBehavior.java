package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ExitAlwaysScrollBehavior implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BottomAppBarState f6918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.f f6919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.v f6920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f6921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.input.nestedscroll.b f6923f;

    public ExitAlwaysScrollBehavior(@NotNull BottomAppBarState bottomAppBarState, androidx.compose.animation.core.f fVar, androidx.compose.animation.core.v vVar, @NotNull Function0<Boolean> function0) {
        this.f6918a = bottomAppBarState;
        this.f6919b = fVar;
        this.f6920c = vVar;
        this.f6921d = function0;
        this.f6923f = new ExitAlwaysScrollBehavior$nestedScrollConnection$1(this);
    }

    @NotNull
    public final Function0<Boolean> getCanScroll() {
        return this.f6921d;
    }

    @Override // androidx.compose.material3.r
    public androidx.compose.animation.core.v getFlingAnimationSpec() {
        return this.f6920c;
    }

    @Override // androidx.compose.material3.r
    @NotNull
    public androidx.compose.ui.input.nestedscroll.b getNestedScrollConnection() {
        return this.f6923f;
    }

    @Override // androidx.compose.material3.r
    public androidx.compose.animation.core.f getSnapAnimationSpec() {
        return this.f6919b;
    }

    @Override // androidx.compose.material3.r
    @NotNull
    public BottomAppBarState getState() {
        return this.f6918a;
    }

    @Override // androidx.compose.material3.r
    public boolean isPinned() {
        return this.f6922e;
    }

    public void setNestedScrollConnection(@NotNull androidx.compose.ui.input.nestedscroll.b bVar) {
        this.f6923f = bVar;
    }

    public /* synthetic */ ExitAlwaysScrollBehavior(BottomAppBarState bottomAppBarState, androidx.compose.animation.core.f fVar, androidx.compose.animation.core.v vVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bottomAppBarState, fVar, vVar, (i10 & 8) != 0 ? new Function0<Boolean>() { // from class: androidx.compose.material3.ExitAlwaysScrollBehavior.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        } : function0);
    }
}
