package org.kethereum.crypto;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.kethereum.crypto.impl.kdf.PBKDF2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lorg/kethereum/crypto/impl/kdf/PBKDF2;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class CryptoAPI$pbkdf2$2 extends Lambda implements Function0<PBKDF2> {
    public static final CryptoAPI$pbkdf2$2 INSTANCE = new CryptoAPI$pbkdf2$2();

    public CryptoAPI$pbkdf2$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final PBKDF2 invoke() {
        return (PBKDF2) a.loadClass("kdf.PBKDF2Impl");
    }
}
