package ra;

import java.util.Set;
import kotlin.collections.l1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final String PACKAGE_NAME = "com.sec.android.app.sbrowser";

    @NotNull
    public static final f INSTANCE = new f();

    @NotNull
    public static final String SIGNATURE_HASH = "ABi2fbt8vkzj7SJ8aD5jc4xJFTDFntdkMrYXL3itsvqY1QIw-dZozdop5rgKNxjbrQAd5nntAGpgh9w84O1Xgg==";

    @NotNull
    public static final Set<String> SIGNATURE_SET = l1.setOf(SIGNATURE_HASH);

    @NotNull
    public static final h MINIMUM_VERSION_FOR_CUSTOM_TAB = h.Companion.parse("4.0");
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
