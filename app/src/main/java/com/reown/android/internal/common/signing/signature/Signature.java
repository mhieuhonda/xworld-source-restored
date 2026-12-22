package com.reown.android.internal.common.signing.signature;

import com.reown.android.internal.common.signing.cacao.UtilsKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l0;
import m8.a;
import org.jetbrains.annotations.NotNull;
import org.web3j.abi.datatypes.v;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/reown/android/internal/common/signing/signature/Signature;", "", "v", "", "r", "s", "<init>", "([B[B[B)V", "getV", "()[B", "getR", "getS", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "", "Companion", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Signature {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final byte[] r;

    @NotNull
    private final byte[] s;

    @NotNull
    private final byte[] v;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/reown/android/internal/common/signing/signature/Signature$Companion;", "", "<init>", "()V", "fromString", "Lcom/reown/android/internal/common/signing/signature/Signature;", v.TYPE_NAME, "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSignature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Signature.kt\ncom/reown/android/internal/common/signing/signature/Signature$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Signature fromString(@NotNull String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            String strGuaranteeNoHexPrefix = UtilsKt.guaranteeNoHexPrefix(string);
            if (l0.chunked(strGuaranteeNoHexPrefix, 64).size() != 3) {
                throw new IllegalStateException("Check failed.");
            }
            List<String> listChunked = l0.chunked(strGuaranteeNoHexPrefix, 64);
            String str = listChunked.get(0);
            String str2 = listChunked.get(1);
            int iA = a.a(listChunked.get(2), 16);
            if (iA < 27) {
                iA += 27;
            }
            String hexString = Integer.toHexString(iA);
            Intrinsics.checkNotNull(hexString);
            return new Signature(v9.a.hexToBytes(hexString), v9.a.hexToBytes(str), v9.a.hexToBytes(str2));
        }

        private Companion() {
        }
    }

    public Signature(@NotNull byte[] v10, @NotNull byte[] r10, @NotNull byte[] s10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(r10, "r");
        Intrinsics.checkNotNullParameter(s10, "s");
        this.v = v10;
        this.r = r10;
        this.s = s10;
    }

    public static /* synthetic */ Signature copy$default(Signature signature, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bArr = signature.v;
        }
        if ((i10 & 2) != 0) {
            bArr2 = signature.r;
        }
        if ((i10 & 4) != 0) {
            bArr3 = signature.s;
        }
        return signature.copy(bArr, bArr2, bArr3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getV() {
        return this.v;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getR() {
        return this.r;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getS() {
        return this.s;
    }

    @NotNull
    public final Signature copy(@NotNull byte[] v10, @NotNull byte[] r10, @NotNull byte[] s10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(r10, "r");
        Intrinsics.checkNotNullParameter(s10, "s");
        return new Signature(v10, r10, s10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(Signature.class, other.getClass()) || !(other instanceof Signature)) {
            return false;
        }
        Signature signature = (Signature) other;
        return (Arrays.equals(this.v, signature.v) && Arrays.equals(this.r, signature.r) && !Arrays.equals(this.s, signature.s)) ? false : true;
    }

    @NotNull
    public final byte[] getR() {
        return this.r;
    }

    @NotNull
    public final byte[] getS() {
        return this.s;
    }

    @NotNull
    public final byte[] getV() {
        return this.v;
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.v) * 31) + Arrays.hashCode(this.r)) * 31) + Arrays.hashCode(this.s);
    }

    @NotNull
    public String toString() {
        return "Signature(v=" + Arrays.toString(this.v) + ", r=" + Arrays.toString(this.r) + ", s=" + Arrays.toString(this.s) + ")";
    }
}
