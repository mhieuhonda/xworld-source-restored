package androidx.compose.ui.platform;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 extends z1 implements m.b {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f10088c;

    public final class a implements m.b {
        public a() {
        }

        @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
            return androidx.compose.ui.n.a(this, function1);
        }

        @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
            return androidx.compose.ui.n.b(this, function1);
        }

        @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
            return androidx.compose.ui.n.c(this, obj, function2);
        }

        @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
        public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
            return androidx.compose.ui.n.d(this, obj, function2);
        }

        @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
        @NotNull
        public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
            return androidx.compose.ui.l.a(this, mVar);
        }
    }

    public v1(@NotNull Function1<? super y1, Unit> function1) {
        super(function1);
        this.f10088c = new a();
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return androidx.compose.ui.n.a(this, function1);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return androidx.compose.ui.n.b(this, function1);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.d(this, obj, function2);
    }

    @NotNull
    public final a getEnd() {
        return this.f10088c;
    }

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }
}
