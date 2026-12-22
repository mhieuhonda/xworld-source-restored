package ra;

import java.util.Set;
import kotlin.collections.l1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final String PACKAGE_NAME = "org.mozilla.firefox";

    @NotNull
    public static final e INSTANCE = new e();

    @NotNull
    public static final String SIGNATURE_HASH = "2gCe6pR_AO_Q2Vu8Iep-4AsiKNnUHQxu0FaDHO_qa178GByKybdT_BuE8_dYk99G5Uvx_gdONXAOO2EaXidpVQ==";

    @NotNull
    public static final Set<String> SIGNATURE_SET = l1.setOf(SIGNATURE_HASH);

    @NotNull
    public static final h MINIMUM_VERSION_FOR_CUSTOM_TAB = h.Companion.parse("57");
    public static final int $stable = 8;

    @NotNull
    public final a customTab(@NotNull String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new a(PACKAGE_NAME, SIGNATURE_SET, version, true);
    }

    @NotNull
    public final a standaloneBrowser(@NotNull String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new a(PACKAGE_NAME, SIGNATURE_SET, version, false);
    }
}
