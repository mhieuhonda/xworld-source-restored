package tc;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f46039a;

    public a(@NotNull List<? extends v0> translators) {
        Intrinsics.checkNotNullParameter(translators, "translators");
        this.f46039a = translators;
    }

    @NotNull
    public final List<v0> getTranslators() {
        return this.f46039a;
    }
}
