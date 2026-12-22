package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class PinnedScrollBehavior implements g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TopAppBarState f7041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f7042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.f f7044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.animation.core.v f7045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.input.nestedscroll.b f7046f;

    public static final class a implements androidx.compose.ui.input.nestedscroll.b {
        public a() {
        }

        @Override // androidx.compose.ui.input.nestedscroll.b
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
        public /* bridge */ /* synthetic */ Object mo439onPostFlingRZ2iAVY(long j10, long j11, @NotNull kotlin.coroutines.e eVar) {
            return androidx.compose.ui.input.nestedscroll.a.a(this, j10, j11, eVar);
        }

        @Override // androidx.compose.ui.input.nestedscroll.b
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
        public long mo440onPostScrollDzOQY0M(long j10, long j11, int i10) {
            if (!PinnedScrollBehavior.this.getCanScroll().invoke().booleanValue()) {
                return z3.f.Companion.m6863getZeroF1C5BW0();
            }
            if (z3.f.m6848getYimpl(j10) != 0.0f || z3.f.m6848getYimpl(j11) <= 0.0f) {
                TopAppBarState state = PinnedScrollBehavior.this.getState();
                state.setContentOffset(state.getContentOffset() + z3.f.m6848getYimpl(j10));
            } else {
                PinnedScrollBehavior.this.getState().setContentOffset(0.0f);
            }
            return z3.f.Companion.m6863getZeroF1C5BW0();
        }

        @Override // androidx.compose.ui.input.nestedscroll.b
        /* JADX INFO: renamed from: onPreFling-QWom1Mo */
        public /* bridge */ /* synthetic */ Object mo441onPreFlingQWom1Mo(long j10, @NotNull kotlin.coroutines.e eVar) {
            return androidx.compose.ui.input.nestedscroll.a.c(this, j10, eVar);
        }

        @Override // androidx.compose.ui.input.nestedscroll.b
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
        public /* bridge */ /* synthetic */ long mo442onPreScrollOzD1aCk(long j10, int i10) {
            return androidx.compose.ui.input.nestedscroll.a.d(this, j10, i10);
        }
    }

    public PinnedScrollBehavior(@NotNull TopAppBarState topAppBarState, @NotNull Function0<Boolean> function0) {
        this.f7041a = topAppBarState;
        this.f7042b = function0;
        this.f7043c = true;
        this.f7046f = new a();
    }

    @NotNull
    public final Function0<Boolean> getCanScroll() {
        return this.f7042b;
    }

    @Override // androidx.compose.material3.g4
    public androidx.compose.animation.core.v getFlingAnimationSpec() {
        return this.f7045e;
    }

    @Override // androidx.compose.material3.g4
    @NotNull
    public androidx.compose.ui.input.nestedscroll.b getNestedScrollConnection() {
        return this.f7046f;
    }

    @Override // androidx.compose.material3.g4
    public androidx.compose.animation.core.f getSnapAnimationSpec() {
        return this.f7044d;
    }

    @Override // androidx.compose.material3.g4
    @NotNull
    public TopAppBarState getState() {
        return this.f7041a;
    }

    @Override // androidx.compose.material3.g4
    public boolean isPinned() {
        return this.f7043c;
    }

    public void setNestedScrollConnection(@NotNull androidx.compose.ui.input.nestedscroll.b bVar) {
        this.f7046f = bVar;
    }

    public /* synthetic */ PinnedScrollBehavior(TopAppBarState topAppBarState, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(topAppBarState, (i10 & 2) != 0 ? new Function0<Boolean>() { // from class: androidx.compose.material3.PinnedScrollBehavior.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        } : function0);
    }
}
