package androidx.credentials.provider;

import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.credentials.provider.utils.p1;
import androidx.credentials.provider.utils.q1;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class CallingAppInfo {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SigningInfo f12974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12975c;

    public static final class SignatureVerifierApi28 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SigningInfo f12976a;

        public SignatureVerifierApi28(@NotNull SigningInfo signingInfo) {
            Intrinsics.checkNotNullParameter(signingInfo, "signingInfo");
            this.f12976a = signingInfo;
        }

        public final Set a(Signature[] signatureArr) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Signature signature : signatureArr) {
                byte[] digest = MessageDigest.getInstance(org.bouncycastle.pqc.crypto.xmss.n.SHA_256).digest(signature.toByteArray());
                Intrinsics.checkNotNullExpressionValue(digest, "digest");
                linkedHashSet.add(kotlin.collections.z.joinToString$default(digest, (CharSequence) ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: androidx.credentials.provider.CallingAppInfo$SignatureVerifierApi28$convertToFingerprints$1
                    @NotNull
                    public final CharSequence invoke(byte b10) {
                        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                        return str;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Byte b10) {
                        return invoke(b10.byteValue());
                    }
                }, 30, (Object) null));
            }
            return linkedHashSet;
        }

        public final Set b() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (this.f12976a.hasMultipleSigners() && this.f12976a.getApkContentsSigners() != null) {
                Signature[] apkContentsSigners = this.f12976a.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "signingInfo.apkContentsSigners");
                linkedHashSet.addAll(a(apkContentsSigners));
                return linkedHashSet;
            }
            if (this.f12976a.getSigningCertificateHistory() != null) {
                Signature signature = this.f12976a.getSigningCertificateHistory()[0];
                Intrinsics.checkNotNullExpressionValue(signature, "signingInfo.signingCertificateHistory[0]");
                linkedHashSet.addAll(a(new Signature[]{signature}));
            }
            return linkedHashSet;
        }

        public final boolean verifySignatureFingerprints(@NotNull Set<String> candidateSigFingerprints) {
            Intrinsics.checkNotNullParameter(candidateSigFingerprints, "candidateSigFingerprints");
            Set setB = b();
            return this.f12976a.hasMultipleSigners() ? candidateSigFingerprints.containsAll(setB) : !kotlin.collections.p0.intersect(candidateSigFingerprints, setB).isEmpty();
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallingAppInfo(@NotNull String packageName, @NotNull SigningInfo signingInfo) {
        this(packageName, signingInfo, null, 4, null);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(signingInfo, "signingInfo");
    }

    public final boolean a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p1 p1Var = (p1) it.next();
            if (Intrinsics.areEqual(p1Var.getPackageName(), this.f12973a)) {
                return b(p1Var.getFingerprints());
            }
        }
        return false;
    }

    public final boolean b(Set set) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new SignatureVerifierApi28(this.f12974b).verifySignatureFingerprints(set);
        }
        return false;
    }

    public final String getOrigin() {
        return this.f12975c;
    }

    @NotNull
    public final String getPackageName() {
        return this.f12973a;
    }

    @NotNull
    public final SigningInfo getSigningInfo() {
        return this.f12974b;
    }

    public final boolean isOriginPopulated() {
        return this.f12975c != null;
    }

    public CallingAppInfo(@NotNull String packageName, @NotNull SigningInfo signingInfo, String str) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(signingInfo, "signingInfo");
        this.f12973a = packageName;
        this.f12974b = signingInfo;
        this.f12975c = str;
        if (packageName.length() <= 0) {
            throw new IllegalArgumentException("packageName must not be empty");
        }
    }

    public final String getOrigin(@NotNull String privilegedAllowlist) {
        Intrinsics.checkNotNullParameter(privilegedAllowlist, "privilegedAllowlist");
        if (!q1.Companion.isValidJSON(privilegedAllowlist)) {
            throw new IllegalArgumentException("privilegedAllowlist must not be empty, and must be a valid JSON");
        }
        String str = this.f12975c;
        if (str == null) {
            return str;
        }
        try {
            if (a(p1.Companion.extractPrivilegedApps$credentials_release(new JSONObject(privilegedAllowlist)))) {
                return this.f12975c;
            }
            throw new IllegalStateException("Origin is not being returned as the calling app did notmatch the privileged allowlist");
        } catch (JSONException unused) {
            throw new IllegalArgumentException("privilegedAllowlist must be formatted properly");
        }
    }

    public /* synthetic */ CallingAppInfo(String str, SigningInfo signingInfo, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, signingInfo, (i10 & 4) != 0 ? null : str2);
    }
}
