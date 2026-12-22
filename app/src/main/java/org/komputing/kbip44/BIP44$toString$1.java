package org.komputing.kbip44;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/komputing/kbip44/a;", "it", "", "<anonymous>", "(Lorg/komputing/kbip44/a;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 5, 1})
final class BIP44$toString$1 extends Lambda implements Function1<a, CharSequence> {
    public static final BIP44$toString$1 INSTANCE = new BIP44$toString$1();

    public BIP44$toString$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final CharSequence invoke(@NotNull a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getHardened()) {
            return String.valueOf(it.getNumber());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(it.getNumber());
        sb2.append('\'');
        return sb2.toString();
    }
}
