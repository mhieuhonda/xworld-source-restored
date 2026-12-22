package ej;

import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    @NotNull
    BigInteger publicFromPrivate(@NotNull BigInteger bigInteger);

    BigInteger recover(int i10, @NotNull c cVar, byte[] bArr);

    @NotNull
    c sign(@NotNull byte[] bArr, @NotNull BigInteger bigInteger, boolean z10);
}
