package androidx.compose.foundation.gestures;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4991a = new LinkedHashMap();

    public final void at(Object obj, float f10) {
        this.f4991a.put(obj, Float.valueOf(f10));
    }

    @NotNull
    public final Map<Object, Float> getAnchors$foundation_release() {
        return this.f4991a;
    }
}
