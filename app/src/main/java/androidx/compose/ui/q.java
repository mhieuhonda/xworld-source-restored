package androidx.compose.ui;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    @NotNull
    public static final m zIndex(@NotNull m mVar, float f10) {
        return mVar.then(new ZIndexElement(f10));
    }
}
