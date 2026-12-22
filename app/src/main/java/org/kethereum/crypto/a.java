package org.kethereum.crypto;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final <T> T loadClass(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            return (T) Class.forName(Intrinsics.stringPlus("org.kethereum.crypto.impl.", name)).newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("There is not implementation found for " + name + " - you need to either depend on crypto_impl_spongycastle or crypto_impl_bouncycastle");
        }
    }
}
