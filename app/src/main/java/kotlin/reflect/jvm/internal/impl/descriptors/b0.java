package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30790a;

    public b0(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f30790a = name;
    }

    @NotNull
    public String toString() {
        return this.f30790a;
    }
}
