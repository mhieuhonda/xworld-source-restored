package ra;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ta.a f45172e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f45174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f45176d;

    @NotNull
    public static final C0644a Companion = new C0644a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: ra.a$a, reason: collision with other inner class name */
    public static final class C0644a {
        public /* synthetic */ C0644a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String generateSignatureHash(@NotNull Signature signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            try {
                String strEncodeToString = Base64.encodeToString(MessageDigest.getInstance(n.SHA_512).digest(signature.toByteArray()), 10);
                Intrinsics.checkNotNull(strEncodeToString);
                return strEncodeToString;
            } catch (NoSuchAlgorithmException e10) {
                a.f45172e.error("Can't generate signature hash", e10);
                throw new IllegalStateException("Platform does not supportSHA-512 hashing");
            }
        }

        @NotNull
        public final Set<String> generateSignatureHashes(@NotNull Signature[] signatures) {
            Intrinsics.checkNotNullParameter(signatures, "signatures");
            HashSet hashSet = new HashSet();
            for (Signature signature : signatures) {
                hashSet.add(generateSignatureHash(signature));
            }
            return hashSet;
        }

        public C0644a() {
        }
    }

    static {
        com.vk.id.internal.log.d dVar = com.vk.id.internal.log.d.INSTANCE;
        String simpleName = C0644a.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f45172e = dVar.createLoggerForTag$vkid_release(simpleName);
    }

    public a(@NotNull String packageName, @NotNull Set<String> signatureHashes, @NotNull String version, boolean z10) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(signatureHashes, "signatureHashes");
        Intrinsics.checkNotNullParameter(version, "version");
        this.f45173a = packageName;
        this.f45174b = signatureHashes;
        this.f45175c = version;
        this.f45176d = z10;
    }

    @NotNull
    public final a changeUseCustomTab(boolean z10) {
        return new a(this.f45173a, this.f45174b, this.f45175c, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f45173a, aVar.f45173a) && Intrinsics.areEqual(this.f45175c, aVar.f45175c) && this.f45176d == aVar.f45176d && Intrinsics.areEqual(this.f45174b, aVar.f45174b)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getPackageName() {
        return this.f45173a;
    }

    @NotNull
    public final Set<String> getSignatureHashes() {
        return this.f45174b;
    }

    public final boolean getUseCustomTab() {
        return this.f45176d;
    }

    @NotNull
    public final String getVersion() {
        return this.f45175c;
    }

    public int hashCode() {
        int iHashCode = (((this.f45173a.hashCode() * 92821) + this.f45175c.hashCode()) * 92821) + (this.f45176d ? 1 : 0);
        Iterator it = this.f45174b.iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 92821) + ((String) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(@NotNull PackageInfo packageInfo, boolean z10) {
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        String packageName = packageInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        C0644a c0644a = Companion;
        Signature[] signatures = packageInfo.signatures;
        Intrinsics.checkNotNullExpressionValue(signatures, "signatures");
        Set<String> setGenerateSignatureHashes = c0644a.generateSignatureHashes(signatures);
        String versionName = packageInfo.versionName;
        Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
        this(packageName, setGenerateSignatureHashes, versionName, z10);
    }
}
