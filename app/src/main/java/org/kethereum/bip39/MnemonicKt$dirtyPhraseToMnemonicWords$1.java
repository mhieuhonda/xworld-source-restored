package org.kethereum.bip39;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "it", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class MnemonicKt$dirtyPhraseToMnemonicWords$1 extends Lambda implements Function1<String, String> {
    public static final MnemonicKt$dirtyPhraseToMnemonicWords$1 INSTANCE = new MnemonicKt$dirtyPhraseToMnemonicWords$1();

    public MnemonicKt$dirtyPhraseToMnemonicWords$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final String invoke(@NotNull String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return e0.trim(it).toString();
    }
}
