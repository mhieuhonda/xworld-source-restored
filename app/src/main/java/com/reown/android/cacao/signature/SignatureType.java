package com.reown.android.cacao.signature;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/reown/android/cacao/signature/SignatureType;", "Lcom/reown/android/cacao/signature/ISignatureType;", "", "header", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "EIP191", "EIP1271", "Companion", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SignatureType implements ISignatureType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SignatureType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String header;
    public static final SignatureType EIP191 = new SignatureType("EIP191", 0, "eip191");
    public static final SignatureType EIP1271 = new SignatureType("EIP1271", 1, "eip1271");

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/reown/android/cacao/signature/SignatureType$Companion;", "", "<init>", "()V", "headerOf", "Lcom/reown/android/cacao/signature/SignatureType;", "header", "", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SignatureType headerOf(@NotNull String header) throws Throwable {
            Intrinsics.checkNotNullParameter(header, "header");
            SignatureType signatureType = SignatureType.EIP191;
            if (Intrinsics.areEqual(header, signatureType.getHeader())) {
                return signatureType;
            }
            SignatureType signatureType2 = SignatureType.EIP1271;
            if (Intrinsics.areEqual(header, signatureType2.getHeader())) {
                return signatureType2;
            }
            throw new Throwable("Header not supported");
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SignatureType[] $values() {
        return new SignatureType[]{EIP191, EIP1271};
    }

    static {
        SignatureType[] signatureTypeArr$values = $values();
        $VALUES = signatureTypeArr$values;
        $ENTRIES = b.enumEntries(signatureTypeArr$values);
        INSTANCE = new Companion(null);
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
