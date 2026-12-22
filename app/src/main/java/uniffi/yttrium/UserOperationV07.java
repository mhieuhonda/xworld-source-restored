package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 M2\u00020\u0001:\u0001MBÑ\u0001\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006\u0012\u000e\u0010\u0007\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\b\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\n\u0012\n\u0010\u000b\u001a\u00060\u0003j\u0002`\n\u0012\n\u0010\f\u001a\u00060\u0003j\u0002`\u0006\u0012\n\u0010\r\u001a\u00060\u0003j\u0002`\u0006\u0012\n\u0010\u000e\u001a\u00060\u0003j\u0002`\u0006\u0012\n\u0010\u000f\u001a\u00060\u0003j\u0002`\u0006\u0012\n\u0010\u0010\u001a\u00060\u0003j\u0002`\u0006\u0012\u000e\u0010\u0011\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\b\u0012\u000e\u0010\u0012\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006\u0012\u000e\u0010\u0013\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006\u0012\u000e\u0010\u0014\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\n\u0012\n\u0010\u0015\u001a\u00060\u0003j\u0002`\n¢\u0006\u0002\u0010\u0016J\r\u00107\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\r\u00108\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\u0011\u00109\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\bHÆ\u0003J\u0011\u0010:\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006HÆ\u0003J\u0011\u0010;\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006HÆ\u0003J\u0011\u0010<\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\nHÆ\u0003J\r\u0010=\u001a\u00060\u0003j\u0002`\nHÆ\u0003J\r\u0010>\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\u0011\u0010?\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\bHÆ\u0003J\u0011\u0010@\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\nHÆ\u0003J\r\u0010A\u001a\u00060\u0003j\u0002`\nHÆ\u0003J\r\u0010B\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\r\u0010C\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\r\u0010D\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003J\r\u0010E\u001a\u00060\u0003j\u0002`\u0006HÆ\u0003Jó\u0001\u0010F\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\b2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\n2\f\b\u0002\u0010\u000b\u001a\u00060\u0003j\u0002`\n2\f\b\u0002\u0010\f\u001a\u00060\u0003j\u0002`\u00062\f\b\u0002\u0010\r\u001a\u00060\u0003j\u0002`\u00062\f\b\u0002\u0010\u000e\u001a\u00060\u0003j\u0002`\u00062\f\b\u0002\u0010\u000f\u001a\u00060\u0003j\u0002`\u00062\f\b\u0002\u0010\u0010\u001a\u00060\u0003j\u0002`\u00062\u0010\b\u0002\u0010\u0011\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00062\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00062\u0010\b\u0002\u0010\u0014\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\n2\f\b\u0002\u0010\u0015\u001a\u00060\u0003j\u0002`\nHÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u000b\u001a\u00060\u0003j\u0002`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\f\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0007\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\"\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001e\u0010\u000f\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001e\u0010\u0010\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001e\u0010\u0005\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\"\u0010\u0011\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\"\u0010\u0014\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\"\u0010\u0013\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\"\u0010\u0012\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010\u001aR\u001e\u0010\u000e\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u001e\u0010\u0015\u001a\u00060\u0003j\u0002`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0018\"\u0004\b4\u0010\u001aR\u001e\u0010\r\u001a\u00060\u0003j\u0002`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u0010\u001a¨\u0006N"}, d2 = {"Luniffi/yttrium/UserOperationV07;", "", "sender", "", "Luniffi/yttrium/AccountAddress;", "nonce", "Luniffi/yttrium/U256;", "factory", "Luniffi/yttrium/Address;", "factoryData", "Luniffi/yttrium/Bytes;", "callData", "callGasLimit", "verificationGasLimit", "preVerificationGas", "maxFeePerGas", "maxPriorityFeePerGas", "paymaster", "paymasterVerificationGasLimit", "paymasterPostOpGasLimit", "paymasterData", "signature", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallData", "()Ljava/lang/String;", "setCallData", "(Ljava/lang/String;)V", "getCallGasLimit", "setCallGasLimit", "getFactory", "setFactory", "getFactoryData", "setFactoryData", "getMaxFeePerGas", "setMaxFeePerGas", "getMaxPriorityFeePerGas", "setMaxPriorityFeePerGas", "getNonce", "setNonce", "getPaymaster", "setPaymaster", "getPaymasterData", "setPaymasterData", "getPaymasterPostOpGasLimit", "setPaymasterPostOpGasLimit", "getPaymasterVerificationGasLimit", "setPaymasterVerificationGasLimit", "getPreVerificationGas", "setPreVerificationGas", "getSender", "setSender", "getSignature", "setSignature", "getVerificationGasLimit", "setVerificationGasLimit", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UserOperationV07 {

    @NotNull
    private String callData;

    @NotNull
    private String callGasLimit;
    private String factory;
    private String factoryData;

    @NotNull
    private String maxFeePerGas;

    @NotNull
    private String maxPriorityFeePerGas;

    @NotNull
    private String nonce;
    private String paymaster;
    private String paymasterData;
    private String paymasterPostOpGasLimit;
    private String paymasterVerificationGasLimit;

    @NotNull
    private String preVerificationGas;

    @NotNull
    private String sender;

    @NotNull
    private String signature;

    @NotNull
    private String verificationGasLimit;

    public UserOperationV07(@NotNull String sender, @NotNull String nonce, String str, String str2, @NotNull String callData, @NotNull String callGasLimit, @NotNull String verificationGasLimit, @NotNull String preVerificationGas, @NotNull String maxFeePerGas, @NotNull String maxPriorityFeePerGas, String str3, String str4, String str5, String str6, @NotNull String signature) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(callData, "callData");
        Intrinsics.checkNotNullParameter(callGasLimit, "callGasLimit");
        Intrinsics.checkNotNullParameter(verificationGasLimit, "verificationGasLimit");
        Intrinsics.checkNotNullParameter(preVerificationGas, "preVerificationGas");
        Intrinsics.checkNotNullParameter(maxFeePerGas, "maxFeePerGas");
        Intrinsics.checkNotNullParameter(maxPriorityFeePerGas, "maxPriorityFeePerGas");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.sender = sender;
        this.nonce = nonce;
        this.factory = str;
        this.factoryData = str2;
        this.callData = callData;
        this.callGasLimit = callGasLimit;
        this.verificationGasLimit = verificationGasLimit;
        this.preVerificationGas = preVerificationGas;
        this.maxFeePerGas = maxFeePerGas;
        this.maxPriorityFeePerGas = maxPriorityFeePerGas;
        this.paymaster = str3;
        this.paymasterVerificationGasLimit = str4;
        this.paymasterPostOpGasLimit = str5;
        this.paymasterData = str6;
        this.signature = signature;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMaxPriorityFeePerGas() {
        return this.maxPriorityFeePerGas;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPaymaster() {
        return this.paymaster;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPaymasterVerificationGasLimit() {
        return this.paymasterVerificationGasLimit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPaymasterPostOpGasLimit() {
        return this.paymasterPostOpGasLimit;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPaymasterData() {
        return this.paymasterData;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFactory() {
        return this.factory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFactoryData() {
        return this.factoryData;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCallData() {
        return this.callData;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCallGasLimit() {
        return this.callGasLimit;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVerificationGasLimit() {
        return this.verificationGasLimit;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPreVerificationGas() {
        return this.preVerificationGas;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMaxFeePerGas() {
        return this.maxFeePerGas;
    }

    @NotNull
    public final UserOperationV07 copy(@NotNull String sender, @NotNull String nonce, String factory, String factoryData, @NotNull String callData, @NotNull String callGasLimit, @NotNull String verificationGasLimit, @NotNull String preVerificationGas, @NotNull String maxFeePerGas, @NotNull String maxPriorityFeePerGas, String paymaster, String paymasterVerificationGasLimit, String paymasterPostOpGasLimit, String paymasterData, @NotNull String signature) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(callData, "callData");
        Intrinsics.checkNotNullParameter(callGasLimit, "callGasLimit");
        Intrinsics.checkNotNullParameter(verificationGasLimit, "verificationGasLimit");
        Intrinsics.checkNotNullParameter(preVerificationGas, "preVerificationGas");
        Intrinsics.checkNotNullParameter(maxFeePerGas, "maxFeePerGas");
        Intrinsics.checkNotNullParameter(maxPriorityFeePerGas, "maxPriorityFeePerGas");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new UserOperationV07(sender, nonce, factory, factoryData, callData, callGasLimit, verificationGasLimit, preVerificationGas, maxFeePerGas, maxPriorityFeePerGas, paymaster, paymasterVerificationGasLimit, paymasterPostOpGasLimit, paymasterData, signature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserOperationV07)) {
            return false;
        }
        UserOperationV07 userOperationV07 = (UserOperationV07) other;
        return Intrinsics.areEqual(this.sender, userOperationV07.sender) && Intrinsics.areEqual(this.nonce, userOperationV07.nonce) && Intrinsics.areEqual(this.factory, userOperationV07.factory) && Intrinsics.areEqual(this.factoryData, userOperationV07.factoryData) && Intrinsics.areEqual(this.callData, userOperationV07.callData) && Intrinsics.areEqual(this.callGasLimit, userOperationV07.callGasLimit) && Intrinsics.areEqual(this.verificationGasLimit, userOperationV07.verificationGasLimit) && Intrinsics.areEqual(this.preVerificationGas, userOperationV07.preVerificationGas) && Intrinsics.areEqual(this.maxFeePerGas, userOperationV07.maxFeePerGas) && Intrinsics.areEqual(this.maxPriorityFeePerGas, userOperationV07.maxPriorityFeePerGas) && Intrinsics.areEqual(this.paymaster, userOperationV07.paymaster) && Intrinsics.areEqual(this.paymasterVerificationGasLimit, userOperationV07.paymasterVerificationGasLimit) && Intrinsics.areEqual(this.paymasterPostOpGasLimit, userOperationV07.paymasterPostOpGasLimit) && Intrinsics.areEqual(this.paymasterData, userOperationV07.paymasterData) && Intrinsics.areEqual(this.signature, userOperationV07.signature);
    }

    @NotNull
    public final String getCallData() {
        return this.callData;
    }

    @NotNull
    public final String getCallGasLimit() {
        return this.callGasLimit;
    }

    public final String getFactory() {
        return this.factory;
    }

    public final String getFactoryData() {
        return this.factoryData;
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

    public final String getPaymaster() {
        return this.paymaster;
    }

    public final String getPaymasterData() {
        return this.paymasterData;
    }

    public final String getPaymasterPostOpGasLimit() {
        return this.paymasterPostOpGasLimit;
    }

    public final String getPaymasterVerificationGasLimit() {
        return this.paymasterVerificationGasLimit;
    }

    @NotNull
    public final String getPreVerificationGas() {
        return this.preVerificationGas;
    }

    @NotNull
    public final String getSender() {
        return this.sender;
    }

    @NotNull
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    public final String getVerificationGasLimit() {
        return this.verificationGasLimit;
    }

    public int hashCode() {
        int iHashCode = ((this.sender.hashCode() * 31) + this.nonce.hashCode()) * 31;
        String str = this.factory;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.factoryData;
        int iHashCode3 = (((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.callData.hashCode()) * 31) + this.callGasLimit.hashCode()) * 31) + this.verificationGasLimit.hashCode()) * 31) + this.preVerificationGas.hashCode()) * 31) + this.maxFeePerGas.hashCode()) * 31) + this.maxPriorityFeePerGas.hashCode()) * 31;
        String str3 = this.paymaster;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymasterVerificationGasLimit;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.paymasterPostOpGasLimit;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymasterData;
        return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.signature.hashCode();
    }

    public final void setCallData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callData = str;
    }

    public final void setCallGasLimit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callGasLimit = str;
    }

    public final void setFactory(String str) {
        this.factory = str;
    }

    public final void setFactoryData(String str) {
        this.factoryData = str;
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

    public final void setPaymaster(String str) {
        this.paymaster = str;
    }

    public final void setPaymasterData(String str) {
        this.paymasterData = str;
    }

    public final void setPaymasterPostOpGasLimit(String str) {
        this.paymasterPostOpGasLimit = str;
    }

    public final void setPaymasterVerificationGasLimit(String str) {
        this.paymasterVerificationGasLimit = str;
    }

    public final void setPreVerificationGas(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preVerificationGas = str;
    }

    public final void setSender(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sender = str;
    }

    public final void setSignature(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.signature = str;
    }

    public final void setVerificationGasLimit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verificationGasLimit = str;
    }

    @NotNull
    public String toString() {
        return "UserOperationV07(sender=" + this.sender + ", nonce=" + this.nonce + ", factory=" + this.factory + ", factoryData=" + this.factoryData + ", callData=" + this.callData + ", callGasLimit=" + this.callGasLimit + ", verificationGasLimit=" + this.verificationGasLimit + ", preVerificationGas=" + this.preVerificationGas + ", maxFeePerGas=" + this.maxFeePerGas + ", maxPriorityFeePerGas=" + this.maxPriorityFeePerGas + ", paymaster=" + this.paymaster + ", paymasterVerificationGasLimit=" + this.paymasterVerificationGasLimit + ", paymasterPostOpGasLimit=" + this.paymasterPostOpGasLimit + ", paymasterData=" + this.paymasterData + ", signature=" + this.signature + ")";
    }
}
