package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7620b;

    /* JADX WARN: Illegal instructions before constructor call */
    public o1() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    @Override // androidx.compose.material3.q
    public void dismiss() {
    }

    @Override // androidx.compose.material3.q
    public boolean isPersistent() {
        return this.f7620b;
    }

    @Override // androidx.compose.material3.q
    public boolean isVisible() {
        return this.f7619a;
    }

    @Override // androidx.compose.material3.q
    public void onDispose() {
    }

    @Override // androidx.compose.material3.q
    public Object show(@NotNull MutatePriority mutatePriority, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        return Unit.INSTANCE;
    }

    public o1(boolean z10, boolean z11) {
        this.f7619a = z10;
        this.f7620b = z11;
    }

    public /* synthetic */ o1(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11);
    }
}
