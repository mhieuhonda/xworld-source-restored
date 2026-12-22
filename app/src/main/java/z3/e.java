package z3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    @NotNull
    public static final h toRect(@NotNull d dVar) {
        return new h(dVar.getLeft(), dVar.getTop(), dVar.getRight(), dVar.getBottom());
    }
}
