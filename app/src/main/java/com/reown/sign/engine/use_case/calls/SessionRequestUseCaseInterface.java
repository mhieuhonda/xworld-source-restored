package com.reown.sign.engine.use_case.calls;

import com.reown.android.internal.common.model.SDKError;
import com.reown.android.internal.common.model.type.EngineEvent;
import com.reown.sign.engine.model.EngineDO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J@\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004H¦@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/reown/sign/engine/use_case/calls/SessionRequestUseCaseInterface;", "", "Lcom/reown/sign/engine/model/EngineDO$i;", "request", "Lkotlin/Function1;", "", "", "onSuccess", "", "onFailure", "sessionRequest", "(Lcom/reown/sign/engine/model/EngineDO$i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/e;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/reown/android/internal/common/model/SDKError;", "getErrors", "()Lkotlinx/coroutines/flow/SharedFlow;", "errors", "Lcom/reown/android/internal/common/model/type/EngineEvent;", "getRequestEvents", "requestEvents", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SessionRequestUseCaseInterface {
    @NotNull
    SharedFlow<SDKError> getErrors();

    @NotNull
    SharedFlow<EngineEvent> getRequestEvents();

    Object sessionRequest(@NotNull EngineDO.i iVar, @NotNull Function1<? super Long, Unit> function1, @NotNull Function1<? super Throwable, Unit> function12, @NotNull kotlin.coroutines.e<? super Unit> eVar);
}
