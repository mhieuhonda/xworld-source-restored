package com.reown.foundation.network.data.service;

import com.reown.foundation.network.model.Acknowledgement;
import com.reown.foundation.network.model.RelayDTO;
import fa.m;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import oa.a;
import oa.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H'¢\u0006\u0004\b\f\u0010\u0005J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H'¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0002H'¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H'¢\u0006\u0004\b\u0015\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0016H'¢\u0006\u0004\b\u0007\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002H'¢\u0006\u0004\b\u0019\u0010\u0005J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0002H'¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0002H'¢\u0006\u0004\b \u0010\u0005J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002H'¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010$\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020#H'¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002H'¢\u0006\u0004\b'\u0010\u0005J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0002H'¢\u0006\u0004\b)\u0010\u0005J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0002H'¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020,H'¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u00100\u001a\u00020/H'¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0002H'¢\u0006\u0004\b3\u0010\u0005J\u0015\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002H'¢\u0006\u0004\b5\u0010\u0005¨\u00066À\u0006\u0003"}, d2 = {"Lcom/reown/foundation/network/data/service/RelayService;", "", "Lkotlinx/coroutines/flow/Flow;", "Lfa/m$a;", "observeWebSocketEvent", "()Lkotlinx/coroutines/flow/Flow;", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request;", "publishRequest", "", "proposeSessionRequest", "(Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Request;)V", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result$Acknowledgement;", "observeProposeSessionAcknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$ProposeSession$Result$JsonRpcError;", "observeProposeSessionError", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request;", "approveSessionRequest", "(Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Request;)V", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result$Acknowledgement;", "observeApproveSessionAcknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$ApproveSession$Result$JsonRpcError;", "observeApproveSessionError", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Request;", "(Lcom/reown/foundation/network/model/RelayDTO$Publish$Request;)V", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Result$Acknowledgement;", "observePublishAcknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$Publish$Result$JsonRpcError;", "observePublishError", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request;", "subscribeRequest", "(Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Request;)V", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result$Acknowledgement;", "observeSubscribeAcknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$Subscribe$Result$JsonRpcError;", "observeSubscribeError", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request;", "batchSubscribeRequest", "(Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Request;)V", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result$Acknowledgement;", "observeBatchSubscribeAcknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$BatchSubscribe$Result$JsonRpcError;", "observeBatchSubscribeError", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Request;", "observeSubscriptionRequest", "Lcom/reown/foundation/network/model/RelayDTO$Subscription$Result$Acknowledgement;", "publishSubscriptionAcknowledgement", "(Lcom/reown/foundation/network/model/RelayDTO$Subscription$Result$Acknowledgement;)V", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request;", "unsubscribeRequest", "(Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Request;)V", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result$Acknowledgement;", "observeUnsubscribeAcknowledgement", "Lcom/reown/foundation/network/model/RelayDTO$Unsubscribe$Result$JsonRpcError;", "observeUnsubscribeError", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RelayService {
    @b
    void approveSessionRequest(@NotNull RelayDTO.ApproveSession.Request publishRequest);

    @b
    void batchSubscribeRequest(@NotNull RelayDTO.BatchSubscribe.Request subscribeRequest);

    @a
    @NotNull
    Flow<RelayDTO.ApproveSession.Result.Acknowledgement> observeApproveSessionAcknowledgement();

    @a
    @NotNull
    Flow<RelayDTO.ApproveSession.Result.JsonRpcError> observeApproveSessionError();

    @a
    @NotNull
    Flow<RelayDTO.BatchSubscribe.Result.Acknowledgement> observeBatchSubscribeAcknowledgement();

    @a
    @NotNull
    Flow<RelayDTO.BatchSubscribe.Result.JsonRpcError> observeBatchSubscribeError();

    @a
    @NotNull
    Flow<RelayDTO.ProposeSession.Result.Acknowledgement> observeProposeSessionAcknowledgement();

    @a
    @NotNull
    Flow<RelayDTO.ProposeSession.Result.JsonRpcError> observeProposeSessionError();

    @a
    @NotNull
    Flow<RelayDTO.Publish.Result.Acknowledgement> observePublishAcknowledgement();

    @a
    @NotNull
    Flow<RelayDTO.Publish.Result.JsonRpcError> observePublishError();

    @a
    @NotNull
    Flow<RelayDTO.Subscribe.Result.Acknowledgement> observeSubscribeAcknowledgement();

    @a
    @NotNull
    Flow<RelayDTO.Subscribe.Result.JsonRpcError> observeSubscribeError();

    @a
    @NotNull
    Flow<RelayDTO.Subscription.Request> observeSubscriptionRequest();

    @a
    @NotNull
    Flow<RelayDTO.Unsubscribe.Result.Acknowledgement> observeUnsubscribeAcknowledgement();

    @a
    @NotNull
    Flow<RelayDTO.Unsubscribe.Result.JsonRpcError> observeUnsubscribeError();

    @a
    @NotNull
    Flow<m.a> observeWebSocketEvent();

    @b
    void proposeSessionRequest(@NotNull RelayDTO.ProposeSession.Request publishRequest);

    @b
    void publishRequest(@NotNull RelayDTO.Publish.Request publishRequest);

    @b
    void publishSubscriptionAcknowledgement(@NotNull Acknowledgement publishRequest);

    @b
    void subscribeRequest(@NotNull RelayDTO.Subscribe.Request subscribeRequest);

    @b
    void unsubscribeRequest(@NotNull RelayDTO.Unsubscribe.Request unsubscribeRequest);
}
