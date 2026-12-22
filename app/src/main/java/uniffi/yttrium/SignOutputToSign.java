package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB%\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\u0010\u0007\u001a\u00060\u0003j\u0002`\b¢\u0006\u0002\u0010\tJ\r\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\r\u0010\u0016\u001a\u00060\u0003j\u0002`\bHÆ\u0003J/\u0010\u0017\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0003j\u0002`\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\u00060\u0003j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Luniffi/yttrium/SignOutputToSign;", "", "hash", "", "Luniffi/yttrium/B256;", "safeOp", "Luniffi/yttrium/SafeOp;", bf.a.DOMAIN_ATTR, "Luniffi/yttrium/Eip712Domain;", "(Ljava/lang/String;Luniffi/yttrium/SafeOp;Ljava/lang/String;)V", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "getHash", "setHash", "getSafeOp", "()Luniffi/yttrium/SafeOp;", "setSafeOp", "(Luniffi/yttrium/SafeOp;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SignOutputToSign {

    @NotNull
    private String domain;

    @NotNull
    private String hash;

    @NotNull
    private SafeOp safeOp;

    public SignOutputToSign(@NotNull String hash, @NotNull SafeOp safeOp, @NotNull String domain) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(safeOp, "safeOp");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.hash = hash;
        this.safeOp = safeOp;
        this.domain = domain;
    }

    public static /* synthetic */ SignOutputToSign copy$default(SignOutputToSign signOutputToSign, String str, SafeOp safeOp, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signOutputToSign.hash;
        }
        if ((i10 & 2) != 0) {
            safeOp = signOutputToSign.safeOp;
        }
        if ((i10 & 4) != 0) {
            str2 = signOutputToSign.domain;
        }
        return signOutputToSign.copy(str, safeOp, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHash() {
        return this.hash;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SafeOp getSafeOp() {
        return this.safeOp;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final SignOutputToSign copy(@NotNull String hash, @NotNull SafeOp safeOp, @NotNull String domain) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(safeOp, "safeOp");
        Intrinsics.checkNotNullParameter(domain, "domain");
        return new SignOutputToSign(hash, safeOp, domain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignOutputToSign)) {
            return false;
        }
        SignOutputToSign signOutputToSign = (SignOutputToSign) other;
        return Intrinsics.areEqual(this.hash, signOutputToSign.hash) && Intrinsics.areEqual(this.safeOp, signOutputToSign.safeOp) && Intrinsics.areEqual(this.domain, signOutputToSign.domain);
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final String getHash() {
        return this.hash;
    }

    @NotNull
    public final SafeOp getSafeOp() {
        return this.safeOp;
    }

    public int hashCode() {
        return (((this.hash.hashCode() * 31) + this.safeOp.hashCode()) * 31) + this.domain.hashCode();
    }

    public final void setDomain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domain = str;
    }

    public final void setHash(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hash = str;
    }

    public final void setSafeOp(@NotNull SafeOp safeOp) {
        Intrinsics.checkNotNullParameter(safeOp, "<set-?>");
        this.safeOp = safeOp;
    }

    @NotNull
    public String toString() {
        return "SignOutputToSign(hash=" + this.hash + ", safeOp=" + this.safeOp + ", domain=" + this.domain + ")";
    }
}
