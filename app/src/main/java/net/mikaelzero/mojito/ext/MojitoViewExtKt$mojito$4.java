package net.mikaelzero.mojito.ext;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.mikaelzero.mojito.MojitoBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lnet/mikaelzero/mojito/MojitoBuilder;"}, k = 3, mv = {1, 5, 1}, xi = 48)
final class MojitoViewExtKt$mojito$4 extends Lambda implements Function1<MojitoBuilder, Unit> {
    final /* synthetic */ Function1<MojitoBuilder, Unit> $builder;
    final /* synthetic */ View $this_mojito;
    final /* synthetic */ String $url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MojitoViewExtKt$mojito$4(Function1<? super MojitoBuilder, Unit> function1, String str, View view) {
        super(1);
        this.$builder = function1;
        this.$url = str;
        this.$this_mojito = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MojitoBuilder mojitoBuilder) {
        invoke2(mojitoBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull MojitoBuilder start) {
        Intrinsics.checkNotNullParameter(start, "$this$start");
        Function1<MojitoBuilder, Unit> function1 = this.$builder;
        String str = this.$url;
        View view = this.$this_mojito;
        start.urls(str);
        start.views(view);
        function1.invoke(start);
    }
}
