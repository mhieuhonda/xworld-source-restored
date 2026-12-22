package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 F2\u00020\u0001:\u0001FB¡\u0001\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\u0003j\u0002`\b\u0012\n\u0010\t\u001a\u00060\u0003j\u0002`\b\u0012\n\u0010\n\u001a\u00060\u0003j\u0002`\u000b\u0012\n\u0010\f\u001a\u00060\u0003j\u0002`\u000b\u0012\n\u0010\r\u001a\u00060\u0003j\u0002`\u0006\u0012\n\u0010\u000e\u001a\u00060\u0003j\u0002`\u000b\u0012\n\u0010\u000f\u001a\u00060\u0003j\u0002`\u000b\u0012\n\u0010\u0010\u001a\u00060\u0003j\u0002`\b\u0012\n\u0010\u0011\u001a\u00060\u0003j\u0002`\u0012\u0012\n\u0010\u0013\u001a\u00060\u0003j\u0002`\u0012\u0012\n\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0015J\r\u00102\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u00103\u001a\u00060\u0003j\u0002`\bHÆ\u0003J\r\u00104\u001a\u00060\u0003j\u0002`\u0012HÆ\u0003J\r\u00105\u001a\u00060\u0003j\u0002`\u0012HÆ\u0003J\r\u00106\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u00107\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\r\u00108\u001a\u00060\u0003j\u0002`\bHÆ\u0003J\r\u00109\u001a\u00060\u0003j\u0002`\bHÆ\u0003J\r\u0010:\u001a\u00060\u0003j\u0002`\u000bHÆ\u0003J\r\u0010;\u001a\u00060\u0003j\u0002`\u000bHÆ\u0003J\r\u0010<\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\r\u0010=\u001a\u00060\u0003j\u0002`\u000bHÆ\u0003J\r\u0010>\u001a\u00060\u0003j\u0002`\u000bHÆ\u0003J¿\u0001\u0010?\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0003j\u0002`\b2\f\b\u0002\u0010\t\u001a\u00060\u0003j\u0002`\b2\f\b\u0002\u0010\n\u001a\u00060\u0003j\u0002`\u000b2\f\b\u0002\u0010\f\u001a\u00060\u0003j\u0002`\u000b2\f\b\u0002\u0010\r\u001a\u00060\u0003j\u0002`\u00062\f\b\u0002\u0010\u000e\u001a\u00060\u0003j\u0002`\u000b2\f\b\u0002\u0010\u000f\u001a\u00060\u0003j\u0002`\u000b2\f\b\u0002\u0010\u0010\u001a\u00060\u0003j\u0002`\b2\f\b\u0002\u0010\u0011\u001a\u00060\u0003j\u0002`\u00122\f\b\u0002\u0010\u0013\u001a\u00060\u0003j\u0002`\u00122\f\b\u0002\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\t\u001a\u00060\u0003j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\f\u001a\u00060\u0003j\u0002`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001e\u0010\u0014\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001e\u0010\u0007\u001a\u00060\u0003j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001e\u0010\u000f\u001a\u00060\u0003j\u0002`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001e\u0010\u000e\u001a\u00060\u0003j\u0002`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001e\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001e\u0010\u0010\u001a\u00060\u0003j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001e\u0010\r\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R\u001e\u0010\u0011\u001a\u00060\u0003j\u0002`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R\u001e\u0010\u0013\u001a\u00060\u0003j\u0002`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R\u001e\u0010\n\u001a\u00060\u0003j\u0002`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019¨\u0006G"}, d2 = {"Luniffi/yttrium/SafeOp;", "", "safe", "", "Luniffi/yttrium/Address;", "nonce", "Luniffi/yttrium/U256;", "initCode", "Luniffi/yttrium/Bytes;", "callData", "verificationGasLimit", "Luniffi/yttrium/U128Primitive;", "callGasLimit", "preVerificationGas", "maxPriorityFeePerGas", "maxFeePerGas", "paymasterAndData", "validAfter", "Luniffi/yttrium/U48;", "validUntil", "entryPoint", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallData", "()Ljava/lang/String;", "setCallData", "(Ljava/lang/String;)V", "getCallGasLimit", "setCallGasLimit", "getEntryPoint", "setEntryPoint", "getInitCode", "setInitCode", "getMaxFeePerGas", "setMaxFeePerGas", "getMaxPriorityFeePerGas", "setMaxPriorityFeePerGas", "getNonce", "setNonce", "getPaymasterAndData", "setPaymasterAndData", "getPreVerificationGas", "setPreVerificationGas", "getSafe", "setSafe", "getValidAfter", "setValidAfter", "getValidUntil", "setValidUntil", "getVerificationGasLimit", "setVerificationGasLimit", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SafeOp {

    @NotNull
    private String callData;

    @NotNull
    private String callGasLimit;

    @NotNull
    private String entryPoint;

    @NotNull
    private String initCode;

    @NotNull
    private String maxFeePerGas;

    @NotNull
    private String maxPriorityFeePerGas;

    @NotNull
    private String nonce;

    @NotNull
    private String paymasterAndData;

    @NotNull
    private String preVerificationGas;

    @NotNull
    private String safe;

    @NotNull
    private String validAfter;

    @NotNull
    private String validUntil;

    @NotNull
    private String verificationGasLimit;

    public SafeOp(@NotNull String safe, @NotNull String nonce, @NotNull String initCode, @NotNull String callData, @NotNull String verificationGasLimit, @NotNull String callGasLimit, @NotNull String preVerificationGas, @NotNull String maxPriorityFeePerGas, @NotNull String maxFeePerGas, @NotNull String paymasterAndData, @NotNull String validAfter, @NotNull String validUntil, @NotNull String entryPoint) {
        Intrinsics.checkNotNullParameter(safe, "safe");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(initCode, "initCode");
        Intrinsics.checkNotNullParameter(callData, "callData");
        Intrinsics.checkNotNullParameter(verificationGasLimit, "verificationGasLimit");
        Intrinsics.checkNotNullParameter(callGasLimit, "callGasLimit");
        Intrinsics.checkNotNullParameter(preVerificationGas, "preVerificationGas");
        Intrinsics.checkNotNullParameter(maxPriorityFeePerGas, "maxPriorityFeePerGas");
        Intrinsics.checkNotNullParameter(maxFeePerGas, "maxFeePerGas");
        Intrinsics.checkNotNullParameter(paymasterAndData, "paymasterAndData");
        Intrinsics.checkNotNullParameter(validAfter, "validAfter");
        Intrinsics.checkNotNullParameter(validUntil, "validUntil");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        this.safe = safe;
        this.nonce = nonce;
        this.initCode = initCode;
        this.callData = callData;
        this.verificationGasLimit = verificationGasLimit;
        this.callGasLimit = callGasLimit;
        this.preVerificationGas = preVerificationGas;
        this.maxPriorityFeePerGas = maxPriorityFeePerGas;
        this.maxFeePerGas = maxFeePerGas;
        this.paymasterAndData = paymasterAndData;
        this.validAfter = validAfter;
        this.validUntil = validUntil;
        this.entryPoint = entryPoint;
    }

    public static /* synthetic */ SafeOp copy$default(SafeOp safeOp, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = safeOp.safe;
        }
        return safeOp.copy(str, (i10 & 2) != 0 ? safeOp.nonce : str2, (i10 & 4) != 0 ? safeOp.initCode : str3, (i10 & 8) != 0 ? safeOp.callData : str4, (i10 & 16) != 0 ? safeOp.verificationGasLimit : str5, (i10 & 32) != 0 ? safeOp.callGasLimit : str6, (i10 & 64) != 0 ? safeOp.preVerificationGas : str7, (i10 & 128) != 0 ? safeOp.maxPriorityFeePerGas : str8, (i10 & 256) != 0 ? safeOp.maxFeePerGas : str9, (i10 & 512) != 0 ? safeOp.paymasterAndData : str10, (i10 & 1024) != 0 ? safeOp.validAfter : str11, (i10 & 2048) != 0 ? safeOp.validUntil : str12, (i10 & 4096) != 0 ? safeOp.entryPoint : str13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSafe() {
        return this.safe;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPaymasterAndData() {
        return this.paymasterAndData;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getValidAfter() {
        return this.validAfter;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidUntil() {
        return this.validUntil;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInitCode() {
        return this.initCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCallData() {
        return this.callData;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVerificationGasLimit() {
        return this.verificationGasLimit;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCallGasLimit() {
        return this.callGasLimit;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPreVerificationGas() {
        return this.preVerificationGas;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    @NotNull
    public final SafeOp copy(@NotNull String safe, @NotNull String nonce, @NotNull String initCode, @NotNull String callData, @NotNull String verificationGasLimit, @NotNull String callGasLimit, @NotNull String preVerificationGas, @NotNull String maxPriorityFeePerGas, @NotNull String maxFeePerGas, @NotNull String paymasterAndData, @NotNull String validAfter, @NotNull String validUntil, @NotNull String entryPoint) {
        Intrinsics.checkNotNullParameter(safe, "safe");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(initCode, "initCode");
        Intrinsics.checkNotNullParameter(callData, "callData");
        Intrinsics.checkNotNullParameter(verificationGasLimit, "verificationGasLimit");
        Intrinsics.checkNotNullParameter(callGasLimit, "callGasLimit");
        Intrinsics.checkNotNullParameter(preVerificationGas, "preVerificationGas");
        Intrinsics.checkNotNullParameter(maxPriorityFeePerGas, "maxPriorityFeePerGas");
        Intrinsics.checkNotNullParameter(maxFeePerGas, "maxFeePerGas");
        Intrinsics.checkNotNullParameter(paymasterAndData, "paymasterAndData");
        Intrinsics.checkNotNullParameter(validAfter, "validAfter");
        Intrinsics.checkNotNullParameter(validUntil, "validUntil");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        return new SafeOp(safe, nonce, initCode, callData, verificationGasLimit, callGasLimit, preVerificationGas, maxPriorityFeePerGas, maxFeePerGas, paymasterAndData, validAfter, validUntil, entryPoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafeOp)) {
            return false;
        }
        SafeOp safeOp = (SafeOp) other;
        return Intrinsics.areEqual(this.safe, safeOp.safe) && Intrinsics.areEqual(this.nonce, safeOp.nonce) && Intrinsics.areEqual(this.initCode, safeOp.initCode) && Intrinsics.areEqual(this.callData, safeOp.callData) && Intrinsics.areEqual(this.verificationGasLimit, safeOp.verificationGasLimit) && Intrinsics.areEqual(this.callGasLimit, safeOp.callGasLimit) && Intrinsics.areEqual(this.preVerificationGas, safeOp.preVerificationGas) && Intrinsics.areEqual(this.maxPriorityFeePerGas, safeOp.maxPriorityFeePerGas) && Intrinsics.areEqual(this.maxFeePerGas, safeOp.maxFeePerGas) && Intrinsics.areEqual(this.paymasterAndData, safeOp.paymasterAndData) && Intrinsics.areEqual(this.validAfter, safeOp.validAfter) && Intrinsics.areEqual(this.validUntil, safeOp.validUntil) && Intrinsics.areEqual(this.entryPoint, safeOp.entryPoint);
    }

    @NotNull
    public final String getCallData() {
        return this.callData;
    }

    @NotNull
    public final String getCallGasLimit() {
        return this.callGasLimit;
    }

    @NotNull
    public final String getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    public final String getInitCode() {
        return this.initCode;
    }

    @NotNull
    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    @NotNull
    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final String getPaymasterAndData() {
        return this.paymasterAndData;
    }

    @NotNull
    public final String getPreVerificationGas() {
        return this.preVerificationGas;
    }

    @NotNull
    public final String getSafe() {
        return this.safe;
    }

    @NotNull
    public final String getValidAfter() {
        return this.validAfter;
    }

    @NotNull
    public final String getValidUntil() {
        return this.validUntil;
    }

    @NotNull
    public final String getVerificationGasLimit() {
        return this.verificationGasLimit;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.safe.hashCode() * 31) + this.nonce.hashCode()) * 31) + this.initCode.hashCode()) * 31) + this.callData.hashCode()) * 31) + this.verificationGasLimit.hashCode()) * 31) + this.callGasLimit.hashCode()) * 31) + this.preVerificationGas.hashCode()) * 31) + this.maxPriorityFeePerGas.hashCode()) * 31) + this.maxFeePerGas.hashCode()) * 31) + this.paymasterAndData.hashCode()) * 31) + this.validAfter.hashCode()) * 31) + this.validUntil.hashCode()) * 31) + this.entryPoint.hashCode();
    }

    public final void setCallData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callData = str;
    }

    public final void setCallGasLimit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callGasLimit = str;
    }

    public final void setEntryPoint(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entryPoint = str;
    }

    public final void setInitCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.initCode = str;
    }

    public final void setMaxFeePerGas(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxFeePerGas = str;
    }

    public final void setMaxPriorityFeePerGas(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxPriorityFeePerGas = str;
    }

    public final void setNonce(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nonce = str;
    }

    public final void setPaymasterAndData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paymasterAndData = str;
    }

    public final void setPreVerificationGas(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preVerificationGas = str;
    }

    public final void setSafe(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.safe = str;
    }

    public final void setValidAfter(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validAfter = str;
    }

    public final void setValidUntil(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validUntil = str;
    }

    public final void setVerificationGasLimit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verificationGasLimit = str;
    }

    @NotNull
    public String toString() {
        return "SafeOp(safe=" + this.safe + ", nonce=" + this.nonce + ", initCode=" + this.initCode + ", callData=" + this.callData + ", verificationGasLimit=" + this.verificationGasLimit + ", callGasLimit=" + this.callGasLimit + ", preVerificationGas=" + this.preVerificationGas + ", maxPriorityFeePerGas=" + this.maxPriorityFeePerGas + ", maxFeePerGas=" + this.maxFeePerGas + ", paymasterAndData=" + this.paymasterAndData + ", validAfter=" + this.validAfter + ", validUntil=" + this.validUntil + ", entryPoint=" + this.entryPoint + ")";
    }
}
