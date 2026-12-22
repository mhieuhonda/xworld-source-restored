package i9;

import io.ipfs.multibase.Base58;
import kotlin.collections.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    @NotNull
    public static final String extractSignature(@NotNull String transaction) {
        byte[] bArrDecode;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        try {
            bArrDecode = org.bouncycastle.util.encoders.a.decode(transaction);
        } catch (Exception unused) {
            bArrDecode = Base58.decode(transaction);
        }
        Intrinsics.checkNotNull(bArrDecode);
        if (bArrDecode.length == 0) {
            throw new IllegalArgumentException("Transaction buffer is empty");
        }
        if ((bArrDecode[0] & 255) <= 0 || bArrDecode.length < 65) {
            throw new IllegalArgumentException("No signatures found in transaction");
        }
        String strEncode = Base58.encode(p.copyOfRange(bArrDecode, 1, 65));
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }
}
