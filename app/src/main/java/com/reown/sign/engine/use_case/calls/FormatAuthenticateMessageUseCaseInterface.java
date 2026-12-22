package com.reown.sign.engine.use_case.calls;

import com.facebook.AuthenticationTokenClaims;
import com.reown.sign.engine.model.EngineDO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/reown/sign/engine/use_case/calls/FormatAuthenticateMessageUseCaseInterface;", "", "Lcom/reown/sign/engine/model/EngineDO$h;", "payloadParams", "", AuthenticationTokenClaims.JSON_KEY_ISS, "formatMessage", "(Lcom/reown/sign/engine/model/EngineDO$h;Ljava/lang/String;Lkotlin/coroutines/e;)Ljava/lang/Object;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FormatAuthenticateMessageUseCaseInterface {
    Object formatMessage(@NotNull EngineDO.h hVar, @NotNull String str, @NotNull kotlin.coroutines.e<? super String> eVar) throws Exception;
}
