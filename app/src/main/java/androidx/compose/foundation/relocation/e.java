package androidx.compose.foundation.relocation;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    @NotNull
    public static final d BringIntoViewRequester() {
        return new BringIntoViewRequesterImpl();
    }

    @NotNull
    public static final m bringIntoViewRequester(@NotNull m mVar, @NotNull d dVar) {
        return mVar.then(new BringIntoViewRequesterElement(dVar));
    }
}
