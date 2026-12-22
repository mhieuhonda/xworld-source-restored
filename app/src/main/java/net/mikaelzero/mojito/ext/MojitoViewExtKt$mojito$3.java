package net.mikaelzero.mojito.ext;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.mikaelzero.mojito.MojitoBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lnet/mikaelzero/mojito/MojitoBuilder;"}, k = 3, mv = {1, 5, 1}, xi = 48)
final class MojitoViewExtKt$mojito$3 extends Lambda implements Function1<MojitoBuilder, Unit> {
    public static final MojitoViewExtKt$mojito$3 INSTANCE = new MojitoViewExtKt$mojito$3();

    public MojitoViewExtKt$mojito$3() {
        super(1);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull MojitoBuilder mojitoBuilder) {
        Intrinsics.checkNotNullParameter(mojitoBuilder, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MojitoBuilder mojitoBuilder) {
        invoke2(mojitoBuilder);
        return Unit.INSTANCE;
    }
}
