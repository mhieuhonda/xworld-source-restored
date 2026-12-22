package com.reown.foundation.network;

import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import t8.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JM\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ]\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0004\u0012\u00020\f0\tH&¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u001a\b\u0002\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\n\u0012\u0004\u0012\u00020\f0\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\n\u0012\u0004\u0012\u00020\f0\tH&¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010#\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040 2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\n\u0012\u0004\u0012\u00020\f0\tH&¢\u0006\u0004\b#\u0010$JE\u0010'\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\n\u0012\u0004\u0012\u00020\f0\tH&¢\u0006\u0004\b'\u0010(R\u001c\u0010*\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068À\u0006\u0003"}, d2 = {"Lcom/reown/foundation/network/RelayInterface;", "", "Lq8/e;", "pairingTopic", "", "sessionProposal", "", "correlationId", "id", "Lkotlin/Function1;", "Lkotlin/Result;", "Lt8/a$a$b$a;", "", "onResult", "proposeSession", "(Lq8/e;Ljava/lang/String;JLjava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "sessionTopic", "sessionProposalResponse", "sessionSettlementRequest", "Lt8/a$a$a$a;", "approveSession", "(Lq8/e;Lq8/e;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lkotlin/jvm/functions/Function1;)V", PushMessagingService.KEY_TOPIC, "message", "Lt8/a$c;", "params", "Lt8/a$a$c$a;", "publish", "(Ljava/lang/String;Ljava/lang/String;Lt8/a$c;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "Lt8/a$a$d$a;", "subscribe", "(Ljava/lang/String;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "", "topics", "Lt8/b;", "batchSubscribe", "(Ljava/util/List;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "subscriptionId", "Lt8/a$a$f$a;", "unsubscribe", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "", "isLoggingEnabled", "()Z", "setLoggingEnabled", "(Z)V", "Lkotlinx/coroutines/flow/SharedFlow;", "Lt8/a$b;", "getEventsFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "eventsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lt8/a$a$e$a;", "getSubscriptionRequest", "()Lkotlinx/coroutines/flow/Flow;", "subscriptionRequest", "foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RelayInterface {
    void approveSession(@NotNull q8.e pairingTopic, @NotNull q8.e sessionTopic, @NotNull String sessionProposalResponse, @NotNull String sessionSettlementRequest, long correlationId, Long id2, @NotNull Function1<? super Result<a.AbstractC0666a.AbstractC0667a.C0668a>, Unit> onResult);

    void batchSubscribe(@NotNull List<String> topics, Long id2, @NotNull Function1<? super Result<t8.b>, Unit> onResult);

    @NotNull
    SharedFlow<a.b> getEventsFlow();

    @NotNull
    Flow<a.AbstractC0666a.e.C0672a> getSubscriptionRequest();

    boolean isLoggingEnabled();

    void proposeSession(@NotNull q8.e pairingTopic, @NotNull String sessionProposal, long correlationId, Long id2, @NotNull Function1<? super Result<a.AbstractC0666a.b.C0669a>, Unit> onResult);

    void publish(@NotNull String topic, @NotNull String message, @NotNull a.c params, Long id2, @NotNull Function1<? super Result<a.AbstractC0666a.c.C0670a>, Unit> onResult);

    void setLoggingEnabled(boolean z10);

    void subscribe(@NotNull String topic, Long id2, @NotNull Function1<? super Result<a.AbstractC0666a.d.C0671a>, Unit> onResult);

    void unsubscribe(@NotNull String topic, @NotNull String subscriptionId, Long id2, @NotNull Function1<? super Result<a.AbstractC0666a.f.C0675a>, Unit> onResult);
}
