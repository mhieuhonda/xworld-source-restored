package ej;

import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    @NotNull
    b createPoint(@NotNull BigInteger bigInteger, @NotNull BigInteger bigInteger2);

    @NotNull
    b decodePoint(@NotNull byte[] bArr);

    @NotNull
    b getG();

    @NotNull
    BigInteger getN();
}
