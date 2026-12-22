package ra;

import java.util.Set;
import kotlin.collections.l1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ra.i;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements ra.b {

    @NotNull
    public static final j CHROME_BROWSER;

    @NotNull
    public static final j CHROME_CUSTOM_TAB;

    @NotNull
    public static final j FIREFOX_BROWSER;

    @NotNull
    public static final j FIREFOX_CUSTOM_TAB;

    @NotNull
    public static final j SAMSUNG_BROWSER;

    @NotNull
    public static final j SAMSUNG_CUSTOM_TAB;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ra.b f45183e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f45185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f45187d;

    @NotNull
    public static final b Companion = new b(null);
    public static final int $stable = 8;

    public static final class a implements ra.b {
        @Override // ra.b
        public boolean matches(@NotNull ra.a descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return true;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ra.b getANY_BROWSER() {
            return j.f45183e;
        }

        public b() {
        }
    }

    static {
        Set<String> set = d.SIGNATURE_SET;
        i.a aVar = i.Companion;
        CHROME_CUSTOM_TAB = new j(d.PACKAGE_NAME, set, true, aVar.atLeast(d.MINIMUM_VERSION_FOR_CUSTOM_TAB));
        i iVar = i.ANY_VERSION;
        CHROME_BROWSER = new j(d.PACKAGE_NAME, set, false, iVar);
        Set<String> set2 = e.SIGNATURE_SET;
        FIREFOX_CUSTOM_TAB = new j(e.PACKAGE_NAME, set2, true, aVar.atLeast(e.MINIMUM_VERSION_FOR_CUSTOM_TAB));
        FIREFOX_BROWSER = new j(e.PACKAGE_NAME, set2, false, iVar);
        Set<String> set3 = f.SIGNATURE_SET;
        SAMSUNG_BROWSER = new j(f.PACKAGE_NAME, set3, false, iVar);
        f45183e = new a();
        SAMSUNG_CUSTOM_TAB = new j(f.PACKAGE_NAME, set3, true, aVar.atLeast(f.MINIMUM_VERSION_FOR_CUSTOM_TAB));
    }

    public j(@NotNull String mPackageName, @NotNull Set<String> mSignatureHashes, boolean z10, @NotNull i mVersionRange) {
        Intrinsics.checkNotNullParameter(mPackageName, "mPackageName");
        Intrinsics.checkNotNullParameter(mSignatureHashes, "mSignatureHashes");
        Intrinsics.checkNotNullParameter(mVersionRange, "mVersionRange");
        this.f45184a = mPackageName;
        this.f45185b = mSignatureHashes;
        this.f45186c = z10;
        this.f45187d = mVersionRange;
    }

    @Override // ra.b
    public boolean matches(@NotNull ra.a descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return Intrinsics.areEqual(this.f45184a, descriptor.getPackageName()) && this.f45186c == descriptor.getUseCustomTab() && this.f45187d.matches(descriptor.getVersion()) && Intrinsics.areEqual(this.f45185b, descriptor.getSignatureHashes());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(@NotNull String packageName, @NotNull String signatureHash, boolean z10, @NotNull i versionRange) {
        this(packageName, (Set<String>) l1.setOf(signatureHash), z10, versionRange);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(signatureHash, "signatureHash");
        Intrinsics.checkNotNullParameter(versionRange, "versionRange");
    }
}
