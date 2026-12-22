package io.adjoe.johttp;

import io.adjoe.johttp.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "B", "", "Lio/adjoe/johttp/Request$PostBuilder;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 176)
public final class Request$Companion$postJson$2 extends Lambda implements Function1<Request.PostBuilder, Unit> {
    final /* synthetic */ Function1<Request.PostBuilder, Unit> $block;
    final /* synthetic */ B $body;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Request$Companion$postJson$2(Function1<? super Request.PostBuilder, Unit> function1, B b10) {
        super(1);
        this.$block = function1;
        this.$body = b10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Request.PostBuilder postBuilder) {
        invoke2(postBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Request.PostBuilder post) {
        Intrinsics.checkNotNullParameter(post, "$this$post");
        Intrinsics.needClassReification();
        final B b10 = this.$body;
        post.body(new Function1<Request.BodyBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$postJson$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Request.BodyBuilder bodyBuilder) {
                invoke2(bodyBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Request.BodyBuilder body) {
                Intrinsics.checkNotNullParameter(body, "$this$body");
                B b11 = b10;
                Intrinsics.reifiedOperationMarker(4, "B");
                body.json(b11, Object.class);
            }
        });
        this.$block.invoke(post);
    }
}
