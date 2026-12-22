package ra;

import java.util.Set;
import kotlin.collections.l1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final String PACKAGE_NAME = "com.android.chrome";

    @NotNull
    public static final d INSTANCE = new d();

    @NotNull
    public static final String SIGNATURE = "7fmduHKTdHHrlMvldlEqAIlSfii1tl35bxj1OXN5Ve8c4lU6URVu4xtSHc3BVZxS6WWJnxMDhIfQN0N0K2NDJg==";

    @NotNull
    public static final Set<String> SIGNATURE_SET = l1.setOf(SIGNATURE);

    @NotNull
    public static final h MINIMUM_VERSION_FOR_CUSTOM_TAB = h.Companion.parse("45");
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
