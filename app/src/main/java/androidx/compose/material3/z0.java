package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f7790a = new LinkedHashMap();

    public final void at(Object obj, float f10) {
        this.f7790a.put(obj, Float.valueOf(f10));
    }

    @NotNull
    public final Map<Object, Float> getAnchors$material3_release() {
        return this.f7790a;
    }
}
