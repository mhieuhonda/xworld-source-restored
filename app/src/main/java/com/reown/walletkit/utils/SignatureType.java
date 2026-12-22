package com.reown.walletkit.utils;

import com.reown.android.cacao.signature.ISignatureType;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/reown/walletkit/utils/SignatureType;", "Lcom/reown/android/cacao/signature/ISignatureType;", "", "header", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "EIP191", "EIP1271", "walletkit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SignatureType implements ISignatureType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SignatureType[] $VALUES;

    @NotNull
    private final String header;
    public static final SignatureType EIP191 = new SignatureType("EIP191", 0, "eip191");
    public static final SignatureType EIP1271 = new SignatureType("EIP1271", 1, "eip1271");

    private static final /* synthetic */ SignatureType[] $values() {
        return new SignatureType[]{EIP191, EIP1271};
    }

    static {
        SignatureType[] signatureTypeArr$values = $values();
        $VALUES = signatureTypeArr$values;
        $ENTRIES = b.enumEntries(signatureTypeArr$values);
    }

    private SignatureType(String str, int i10, String str2) {
        this.header = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static SignatureType valueOf(String str) {
        return (SignatureType) Enum.valueOf(SignatureType.class, str);
    }

    public static SignatureType[] values() {
        return (SignatureType[]) $VALUES.clone();
    }

    @Override // com.reown.android.cacao.signature.ISignatureType
    @NotNull
    public String getHeader() {
        return this.header;
    }
}
