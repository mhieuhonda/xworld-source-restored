package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static final int $stable = 0;

    public static final class a implements i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f8089a;

        public a(Function0<Unit> function0) {
            this.f8089a = function0;
        }

        @Override // androidx.compose.runtime.i0
        public void dispose() {
            this.f8089a.invoke();
        }
    }

    @NotNull
    public final i0 onDispose(@NotNull Function0<Unit> function0) {
        return new a(function0);
    }
}
