package ej;

import java.math.BigInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    @NotNull
    b add(@NotNull b bVar);

    @NotNull
    byte[] encoded(boolean z10);

    @NotNull
    BigInteger getX();

    @NotNull
    BigInteger getY();

    boolean isInfinity();

    @NotNull
    b mul(@NotNull BigInteger bigInteger);

    @NotNull
    b normalize();
}
