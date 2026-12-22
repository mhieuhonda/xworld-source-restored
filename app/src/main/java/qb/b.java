package qb;

import kotlin.g;
import org.jetbrains.annotations.NotNull;
import sb.d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    @NotNull
    public static final a IMPLEMENTATIONS = new d();

    public static final boolean apiVersionIsAtLeast(int i10, int i11, int i12) {
        return g.CURRENT.isAtLeast(i10, i11, i12);
    }
}
