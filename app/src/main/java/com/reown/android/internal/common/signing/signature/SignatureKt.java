package com.reown.android.internal.common.signing.signature;

import com.reown.android.cacao.signature.SignatureType;
import com.reown.android.internal.common.model.ProjectId;
import com.reown.android.internal.common.signing.eip6492.EIP6492Verifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.web3j.crypto.g;
import v9.a;
import w9.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00012\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lorg/web3j/crypto/g$a;", "Lcom/reown/android/internal/common/signing/signature/Signature;", "toSignature", "(Lorg/web3j/crypto/g$a;)Lcom/reown/android/internal/common/signing/signature/Signature;", "", "toHexSignature", "(Lcom/reown/android/internal/common/signing/signature/Signature;)Ljava/lang/String;", "toSignatureData", "(Lcom/reown/android/internal/common/signing/signature/Signature;)Lorg/web3j/crypto/g$a;", "originalMessage", "address", "chainId", "type", "Lcom/reown/android/internal/common/model/ProjectId;", "projectId", "", "verify", "(Lcom/reown/android/internal/common/signing/signature/Signature;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/reown/android/internal/common/model/ProjectId;)Z", "android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class SignatureKt {
    @NotNull
    public static final String toHexSignature(@NotNull Signature signature) {
        Intrinsics.checkNotNullParameter(signature, "<this>");
        return e.getHexPrefix(StringCompanionObject.INSTANCE) + a.bytesToHex(signature.getR()) + a.bytesToHex(signature.getS()) + a.bytesToHex(signature.getV());
    }

    public static final /* synthetic */ Signature toSignature(g.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        byte[] v10 = aVar.getV();
        Intrinsics.checkNotNullExpressionValue(v10, "getV(...)");
        byte[] r10 = aVar.getR();
        Intrinsics.checkNotNullExpressionValue(r10, "getR(...)");
        byte[] s10 = aVar.getS();
        Intrinsics.checkNotNullExpressionValue(s10, "getS(...)");
        return new Signature(v10, r10, s10);
    }

    public static final /* synthetic */ g.a toSignatureData(Signature signature) {
        Intrinsics.checkNotNullParameter(signature, "<this>");
        return new g.a(signature.getV(), signature.getR(), signature.getS());
    }

    public static final /* synthetic */ boolean verify(Signature signature, String originalMessage, String address, String chainId, String type, ProjectId projectId) {
        Intrinsics.checkNotNullParameter(signature, "<this>");
        Intrinsics.checkNotNullParameter(originalMessage, "originalMessage");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(chainId, "chainId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        EIP6492Verifier eIP6492Verifier = EIP6492Verifier.INSTANCE;
        eIP6492Verifier.init(chainId, projectId.getValue());
        if (Intrinsics.areEqual(type, SignatureType.EIP191.getHeader())) {
            return eIP6492Verifier.verify6492(originalMessage, address, toHexSignature(signature));
        }
        if (Intrinsics.areEqual(type, SignatureType.EIP1271.getHeader())) {
            return eIP6492Verifier.verify6492(originalMessage, address, toHexSignature(signature));
        }
        throw new RuntimeException("Invalid signature type");
    }
}
