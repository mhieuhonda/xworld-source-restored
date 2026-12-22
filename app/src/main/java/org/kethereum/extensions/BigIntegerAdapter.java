package org.kethereum.extensions;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.web3j.abi.datatypes.v;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0007¨\u0006\t"}, d2 = {"Lorg/kethereum/extensions/BigIntegerAdapter;", "", "()V", "fromJson", "Ljava/math/BigInteger;", v.TYPE_NAME, "", "toJson", "bigInteger", "extensions_kotlin"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BigIntegerAdapter {
    @FromJson
    @NotNull
    public final BigInteger fromJson(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return new BigInteger(string);
    }

    @ToJson
    @NotNull
    public final String toJson(@NotNull BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "bigInteger");
        String string = bigInteger.toString();
        Intrinsics.checkNotNullExpressionValue(string, "bigInteger.toString()");
        return string;
    }
}
