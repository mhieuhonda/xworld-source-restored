package androidx.compose.ui.graphics;

import android.graphics.Path;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final c5 Path() {
        return new v0(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public static final Path asAndroidPath(@NotNull c5 c5Var) {
        if (c5Var instanceof v0) {
            return ((v0) c5Var).getInternalPath();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @NotNull
    public static final c5 asComposePath(@NotNull Path path) {
        return new v0(path);
    }
}
