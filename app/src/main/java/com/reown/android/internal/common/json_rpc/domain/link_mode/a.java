package com.reown.android.internal.common.json_rpc.domain.link_mode;

import com.reown.android.internal.common.JsonRpcResponse;
import com.reown.android.internal.common.model.EnvelopeType;
import com.reown.android.internal.common.model.Participants;
import com.reown.android.internal.common.model.type.JsonRpcClientSync;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ void a(LinkModeJsonRpcInteractorInterface linkModeJsonRpcInteractorInterface, JsonRpcClientSync jsonRpcClientSync, e eVar, String str, EnvelopeType envelopeType, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerRequest");
        }
        if ((i10 & 8) != 0) {
            envelopeType = EnvelopeType.ZERO;
        }
        linkModeJsonRpcInteractorInterface.triggerRequest(jsonRpcClientSync, eVar, str, envelopeType);
    }

    public static /* synthetic */ void b(LinkModeJsonRpcInteractorInterface linkModeJsonRpcInteractorInterface, e eVar, JsonRpcResponse jsonRpcResponse, String str, Participants participants, EnvelopeType envelopeType, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: triggerResponse");
        }
        if ((i10 & 8) != 0) {
            participants = null;
        }
        Participants participants2 = participants;
        if ((i10 & 16) != 0) {
            envelopeType = EnvelopeType.ZERO;
        }
        linkModeJsonRpcInteractorInterface.triggerResponse(eVar, jsonRpcResponse, str, participants2, envelopeType);
    }
}
