package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f31333a;

    public k(@NotNull Map<Integer, d> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f31333a = map;
    }

    @NotNull
    public final Map<Integer, d> getMap() {
        return this.f31333a;
    }
}
