package com.vk.id.test;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/vk/id/test/d;", "invoke", "(Lcom/vk/id/test/d;)Lcom/vk/id/test/d;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class VKIDTestBuilder$overrideUuid$1 extends Lambda implements Function1<d, d> {
    final /* synthetic */ String $uuid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VKIDTestBuilder$overrideUuid$1(String str) {
        super(1);
        this.$uuid = str;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final d invoke(@NotNull d updateConfig) {
        Intrinsics.checkNotNullParameter(updateConfig, "$this$updateConfig");
        return d.copy$default(updateConfig, this.$uuid, null, false, null, false, false, false, WebSocketProtocol.PAYLOAD_SHORT, null);
    }
}
