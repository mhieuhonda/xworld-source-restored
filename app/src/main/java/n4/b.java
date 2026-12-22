package n4;

import java.util.List;
import java.util.Locale;
import kotlin.collections.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements j {
    public static final int $stable = 0;

    @Override // n4.j
    @NotNull
    public h getCurrent() {
        return new h((List<g>) e0.listOf(new g(new a(Locale.getDefault()))));
    }

    @Override // n4.j
    @NotNull
    public i parseLanguageTag(@NotNull String str) {
        return new a(Locale.forLanguageTag(str));
    }
}
