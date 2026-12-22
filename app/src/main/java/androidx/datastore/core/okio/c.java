package androidx.datastore.core.okio;

import androidx.datastore.core.n;
import androidx.datastore.core.o;
import kotlin.jvm.internal.Intrinsics;
import okio.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    @NotNull
    public static final n createSingleProcessCoordinator(@NotNull f path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return o.createSingleProcessCoordinator(path.normalized().toString());
    }
}
