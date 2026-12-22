package com.reown.sign.json_rpc.domain;

import com.reown.android.push.notifications.PushMessagingService;
import com.reown.sign.engine.model.EngineDO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/reown/sign/json_rpc/domain/GetPendingSessionRequestByTopicUseCaseInterface;", "", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "Lcom/reown/sign/engine/model/EngineDO$u;", "getPendingSessionRequests", "(Lq8/e;Lkotlin/coroutines/e;)Ljava/lang/Object;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GetPendingSessionRequestByTopicUseCaseInterface {
    Object getPendingSessionRequests(@NotNull e eVar, @NotNull kotlin.coroutines.e<? super List<EngineDO.u>> eVar2);
}
