package org.komputing.kbip44;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.e0;
import kotlin.text.y;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lorg/komputing/kbip44/a;", "<anonymous>", "(Ljava/lang/String;)Lorg/komputing/kbip44/a;"}, k = 3, mv = {1, 5, 1})
final class BIP44$1$1 extends Lambda implements Function1<String, a> {
    final /* synthetic */ String $path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BIP44$1$1(String str) {
        super(1);
        this.$path = str;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final a invoke(@NotNull String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zEndsWith$default = z.endsWith$default(it, "'", false, 2, null);
        Integer intOrNull = y.toIntOrNull(e0.removeSuffix(it, (CharSequence) "'"));
        if (intOrNull != null) {
            return new a(zEndsWith$default, intOrNull.intValue());
        }
        throw new IllegalArgumentException("not a number '" + it + "' in path " + this.$path);
    }
}
