package androidx.compose.foundation.text2.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    @NotNull
    public static final g then(@NotNull g gVar, @NotNull g gVar2) {
        return new d(gVar, gVar2);
    }

    public static final g thenOrNull(g gVar, g gVar2) {
        return gVar == null ? gVar2 : gVar2 == null ? gVar : then(gVar, gVar2);
    }
}
