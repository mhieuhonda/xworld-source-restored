package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B'\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u000b\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\u00060\u0002j\u0002`\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u0010\u001a\u00020\u0007HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0013\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\f\b\u0002\u0010\u0006\u001a\u00060\u0002j\u0002`\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR&\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR&\u0010\u0006\u001a\u00060\u0002j\u0002`\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001fR(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006'"}, d2 = {"Luniffi/yttrium/FfiAuthorization;", "", "", "Luniffi/yttrium/U256;", "chainId", "Luniffi/yttrium/Address;", "address", "Lkotlin/r;", "nonce", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3-s-VKNKU", "()J", "component3", "copy-aPcrCvc", "(Ljava/lang/String;Ljava/lang/String;J)Luniffi/yttrium/FfiAuthorization;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChainId", "setChainId", "(Ljava/lang/String;)V", "getAddress", "setAddress", "J", "getNonce-s-VKNKU", "setNonce-VKZWuLQ", "(J)V", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FfiAuthorization {

    @NotNull
    private String address;

    @NotNull
    private String chainId;
    private long nonce;

    public /* synthetic */ FfiAuthorization(String str, String str2, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j10);
    }

    /* JADX INFO: renamed from: copy-aPcrCvc$default, reason: not valid java name */
    public static /* synthetic */ FfiAuthorization m6633copyaPcrCvc$default(FfiAuthorization ffiAuthorization, String str, String str2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ffiAuthorization.chainId;
        }
        if ((i10 & 2) != 0) {
            str2 = ffiAuthorization.address;
        }
        if ((i10 & 4) != 0) {
            j10 = ffiAuthorization.nonce;
        }
        return ffiAuthorization.m6635copyaPcrCvc(str, str2, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChainId() {
        return this.chainId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3-s-VKNKU, reason: not valid java name and from getter */
    public final long getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-aPcrCvc, reason: not valid java name */
    public final FfiAuthorization m6635copyaPcrCvc(@NotNull String chainId, @NotNull String address, long nonce) {
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(address, "address");
        return new FfiAuthorization(chainId, address, nonce, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FfiAuthorization)) {
            return false;
        }
        FfiAuthorization ffiAuthorization = (FfiAuthorization) other;
        return Intrinsics.areEqual(this.chainId, ffiAuthorization.chainId) && Intrinsics.areEqual(this.address, ffiAuthorization.address) && this.nonce == ffiAuthorization.nonce;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getChainId() {
        return this.chainId;
    }

    /* JADX INFO: renamed from: getNonce-s-VKNKU, reason: not valid java name */
    public final long m6636getNoncesVKNKU() {
        return this.nonce;
    }

    public int hashCode() {
        return (((this.chainId.hashCode() * 31) + this.address.hashCode()) * 31) + r.m5000hashCodeimpl(this.nonce);
    }

    public final void setAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.address = str;
    }

    public final void setChainId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chainId = str;
    }

    /* JADX INFO: renamed from: setNonce-VKZWuLQ, reason: not valid java name */
    public final void m6637setNonceVKZWuLQ(long j10) {
        this.nonce = j10;
    }

    @NotNull
    public String toString() {
        return "FfiAuthorization(chainId=" + this.chainId + ", address=" + this.address + ", nonce=" + r.m5001toStringimpl(this.nonce) + ")";
    }

    private FfiAuthorization(String chainId, String address, long j10) {
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(address, "address");
        this.chainId = chainId;
        this.address = address;
        this.nonce = j10;
    }
}
