package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements c0 {
    public static final int $stable = 0;

    @NotNull
    private final AtomicInt readerKind = new AtomicInt(0);

    @Override // androidx.compose.runtime.snapshots.c0
    @NotNull
    public abstract /* synthetic */ e0 getFirstStateRecord();

    /* JADX INFO: renamed from: isReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final boolean m2180isReadInh_f27i8$runtime_release(int i10) {
        return (i10 & f.m2183constructorimpl(this.readerKind.get())) != 0;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public /* bridge */ /* synthetic */ e0 mergeRecords(@NotNull e0 e0Var, @NotNull e0 e0Var2, @NotNull e0 e0Var3) {
        return b0.a(this, e0Var, e0Var2, e0Var3);
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public abstract /* synthetic */ void prependStateRecord(@NotNull e0 e0Var);

    /* JADX INFO: renamed from: recordReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final void m2181recordReadInh_f27i8$runtime_release(int i10) {
        int iM2183constructorimpl;
        do {
            iM2183constructorimpl = f.m2183constructorimpl(this.readerKind.get());
            if ((iM2183constructorimpl & i10) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(iM2183constructorimpl, f.m2183constructorimpl(iM2183constructorimpl | i10)));
    }
}
