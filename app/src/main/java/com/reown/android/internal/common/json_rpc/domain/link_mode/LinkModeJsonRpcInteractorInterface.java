package com.reown.android.internal.common.json_rpc.domain.link_mode;

import com.reown.android.internal.common.JsonRpcResponse;
import com.reown.android.internal.common.model.EnvelopeType;
import com.reown.android.internal.common.model.Participants;
import com.reown.android.internal.common.model.type.JsonRpcClientSync;
import com.reown.android.internal.common.model.type.JsonRpcInteractorInterface;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/reown/android/internal/common/json_rpc/domain/link_mode/LinkModeJsonRpcInteractorInterface;", "Lcom/reown/android/internal/common/model/type/JsonRpcInteractorInterface;", "Lcom/reown/android/internal/common/model/type/JsonRpcClientSync;", "payload", "Lq8/e;", PushMessagingService.KEY_TOPIC, "", "appLink", "Lcom/reown/android/internal/common/model/EnvelopeType;", "envelopeType", "", "triggerRequest", "(Lcom/reown/android/internal/common/model/type/JsonRpcClientSync;Lq8/e;Ljava/lang/String;Lcom/reown/android/internal/common/model/EnvelopeType;)V", "Lcom/reown/android/internal/common/JsonRpcResponse;", "response", "Lcom/reown/android/internal/common/model/Participants;", "participants", "triggerResponse", "(Lq8/e;Lcom/reown/android/internal/common/JsonRpcResponse;Ljava/lang/String;Lcom/reown/android/internal/common/model/Participants;Lcom/reown/android/internal/common/model/EnvelopeType;)V", "url", "dispatchEnvelope", "(Ljava/lang/String;)V", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LinkModeJsonRpcInteractorInterface extends JsonRpcInteractorInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void dispatchEnvelope(@NotNull String url);

    void triggerRequest(@NotNull JsonRpcClientSync<?> payload, @NotNull e topic, @NotNull String appLink, @NotNull EnvelopeType envelopeType);

    void triggerResponse(@NotNull e topic, @NotNull JsonRpcResponse response, @NotNull String appLink, Participants participants, @NotNull EnvelopeType envelopeType);
}
