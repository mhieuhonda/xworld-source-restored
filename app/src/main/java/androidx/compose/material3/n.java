package androidx.compose.material3;

import androidx.compose.foundation.MutatorMutex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final int $stable = 0;
    public static final long TooltipDuration = 1500;

    @NotNull
    public static final n INSTANCE = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MutatorMutex f7603a = new MutatorMutex();

    @NotNull
    public final MutatorMutex getGlobalMutatorMutex() {
        return f7603a;
    }
}
