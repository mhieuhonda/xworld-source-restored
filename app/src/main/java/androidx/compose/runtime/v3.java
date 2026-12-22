package androidx.compose.runtime;

import android.os.Trace;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v3 {
    public static final int $stable = 0;

    @NotNull
    public static final v3 INSTANCE = new v3();

    public final Object beginSection(@NotNull String str) {
        Trace.beginSection(str);
        return null;
    }

    public final void endSection(Object obj) {
        Trace.endSection();
    }
}
