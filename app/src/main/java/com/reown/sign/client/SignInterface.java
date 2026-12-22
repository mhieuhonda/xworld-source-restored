package com.reown.sign.client;

import com.facebook.internal.ServerProtocol;
import com.reown.android.push.notifications.PushMessagingService;
import com.reown.sign.client.Sign$Listeners;
import com.reown.sign.client.Sign$Model;
import com.reown.sign.client.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002efJ;\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H'¢\u0006\u0004\b\u0014\u0010\u0016J?\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b\u0014\u0010\u0019JK\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b\u001b\u0010\u001dJ+\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00152\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b\u001f\u0010 JA\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b#\u0010$JA\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b'\u0010(J?\u0010*\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020)2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b*\u0010+J?\u0010-\u001a\u00020\u00052\u0006\u0010&\u001a\u00020,2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00152\u0006\u00100\u001a\u00020/H&¢\u0006\u0004\b1\u00102JA\u00104\u001a\u00020\u00052\u0006\u00104\u001a\u0002032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b4\u00106JA\u00109\u001a\u00020\u00052\u0006\u00108\u001a\u0002072\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b9\u0010:JA\u0010<\u001a\u00020\u00052\u0006\u0010<\u001a\u00020;2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b<\u0010=JA\u0010?\u001a\u00020\u00052\u0006\u0010?\u001a\u00020>2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b?\u0010@JA\u0010B\u001a\u00020\u00052\u0006\u0010B\u001a\u00020A2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\bB\u0010CJ#\u0010E\u001a\u00020\u00052\u0006\u0010E\u001a\u00020D2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010FH&¢\u0006\u0004\bE\u0010HJA\u0010J\u001a\u00020\u00052\u0006\u0010J\u001a\u00020I2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\bJ\u0010KJ?\u0010O\u001a\u00020\u00052\u0006\u0010M\u001a\u00020L2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\bO\u0010PJ\u0015\u0010S\u001a\b\u0012\u0004\u0012\u00020R0QH&¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010R2\u0006\u0010U\u001a\u00020\u0015H&¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0Q2\u0006\u0010U\u001a\u00020\u0015H&¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0QH&¢\u0006\u0004\b\\\u0010TJ\u0019\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010^\u001a\u00020]H&¢\u0006\u0004\b`\u0010aJ\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00020b0QH&¢\u0006\u0004\bc\u0010TJ\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020_0QH&¢\u0006\u0004\bd\u0010T¨\u0006gÀ\u0006\u0003"}, d2 = {"Lcom/reown/sign/client/SignInterface;", "", "Lcom/reown/sign/client/a$k;", "init", "Lkotlin/Function0;", "", "onSuccess", "Lkotlin/Function1;", "Lcom/reown/sign/client/Sign$Model$d;", "onError", "initialize", "(Lcom/reown/sign/client/a$k;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/SignInterface$WalletDelegate;", "delegate", "setWalletDelegate", "(Lcom/reown/sign/client/SignInterface$WalletDelegate;)V", "Lcom/reown/sign/client/SignInterface$DappDelegate;", "setDappDelegate", "(Lcom/reown/sign/client/SignInterface$DappDelegate;)V", "Lcom/reown/sign/client/a$d;", "connect", "", "(Lcom/reown/sign/client/a$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$e;", "connectParams", "(Lcom/reown/sign/client/a$e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$c;", "authenticate", "walletAppLink", "(Lcom/reown/sign/client/a$c;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "urlWithEnvelope", "dispatchEnvelope", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$a;", "approve", "approveSession", "(Lcom/reown/sign/client/a$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$m;", "reject", "rejectSession", "(Lcom/reown/sign/client/a$m;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$b;", "approveAuthenticate", "(Lcom/reown/sign/client/a$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$n;", "rejectAuthenticate", "(Lcom/reown/sign/client/a$n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$j;", "formatMessage", "formatAuthMessage", "(Lcom/reown/sign/client/a$j;)Ljava/lang/String;", "Lcom/reown/sign/client/a$o;", "request", "Lcom/reown/sign/client/Sign$Model$p;", "(Lcom/reown/sign/client/a$o;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$p;", "response", "respond", "(Lcom/reown/sign/client/a$p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$q;", "update", "(Lcom/reown/sign/client/a$q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$i;", "extend", "(Lcom/reown/sign/client/a$i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$h;", "emit", "(Lcom/reown/sign/client/a$h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$l;", "ping", "Lcom/reown/sign/client/Sign$Listeners$SessionPing;", "sessionPing", "(Lcom/reown/sign/client/a$l;Lcom/reown/sign/client/Sign$Listeners$SessionPing;)V", "Lcom/reown/sign/client/a$g;", "disconnect", "(Lcom/reown/sign/client/a$g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/reown/sign/client/a$f;", "params", "Lcom/reown/sign/client/Sign$Model$i;", "decryptMessage", "(Lcom/reown/sign/client/a$f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/reown/sign/client/Sign$Model$q;", "getListOfActiveSessions", "()Ljava/util/List;", PushMessagingService.KEY_TOPIC, "getActiveSessionByTopic", "(Ljava/lang/String;)Lcom/reown/sign/client/Sign$Model$q;", "Lcom/reown/sign/client/Sign$Model$v;", "getPendingSessionRequests", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/reown/sign/client/Sign$Model$u;", "getSessionProposals", "", "id", "Lcom/reown/sign/client/Sign$Model$a0;", "getVerifyContext", "(J)Lcom/reown/sign/client/Sign$Model$a0;", "Lcom/reown/sign/client/Sign$Model$r;", "getPendingAuthenticateRequests", "getListOfVerifyContexts", "WalletDelegate", "DappDelegate", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SignInterface {

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-H&¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u000201H&¢\u0006\u0004\b3\u00104¨\u00065À\u0006\u0003"}, d2 = {"Lcom/reown/sign/client/SignInterface$DappDelegate;", "", "Lcom/reown/sign/client/Sign$Model$a;", "approvedSession", "", "onSessionApproved", "(Lcom/reown/sign/client/Sign$Model$a;)V", "Lcom/reown/sign/client/Sign$Model$o;", "rejectedSession", "onSessionRejected", "(Lcom/reown/sign/client/Sign$Model$o;)V", "Lcom/reown/sign/client/Sign$Model$z;", "updatedSession", "onSessionUpdate", "(Lcom/reown/sign/client/Sign$Model$z;)V", "Lcom/reown/sign/client/Sign$Model$t;", "sessionEvent", "onSessionEvent", "(Lcom/reown/sign/client/Sign$Model$t;)V", "Lcom/reown/sign/client/Sign$Model$e;", "(Lcom/reown/sign/client/Sign$Model$e;)V", "Lcom/reown/sign/client/Sign$Model$q;", "session", "onSessionExtend", "(Lcom/reown/sign/client/Sign$Model$q;)V", "Lcom/reown/sign/client/Sign$Model$c;", "deletedSession", "onSessionDelete", "(Lcom/reown/sign/client/Sign$Model$c;)V", "Lcom/reown/sign/client/Sign$Model$w;", "response", "onSessionRequestResponse", "(Lcom/reown/sign/client/Sign$Model$w;)V", "Lcom/reown/sign/client/Sign$Model$s;", "sessionAuthenticateResponse", "onSessionAuthenticateResponse", "(Lcom/reown/sign/client/Sign$Model$s;)V", "Lcom/reown/sign/client/Sign$Model$f;", "proposal", "onProposalExpired", "(Lcom/reown/sign/client/Sign$Model$f;)V", "Lcom/reown/sign/client/Sign$Model$g;", "request", "onRequestExpired", "(Lcom/reown/sign/client/Sign$Model$g;)V", "Lcom/reown/sign/client/Sign$Model$b;", ServerProtocol.DIALOG_PARAM_STATE, "onConnectionStateChange", "(Lcom/reown/sign/client/Sign$Model$b;)V", "Lcom/reown/sign/client/Sign$Model$d;", "error", "onError", "(Lcom/reown/sign/client/Sign$Model$d;)V", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DappDelegate {
        void onConnectionStateChange(@NotNull Sign$Model.b state);

        void onError(@NotNull Sign$Model.d error);

        void onProposalExpired(@NotNull Sign$Model.f proposal);

        void onRequestExpired(@NotNull Sign$Model.g request);

        void onSessionApproved(@NotNull Sign$Model.a approvedSession);

        void onSessionAuthenticateResponse(@NotNull Sign$Model.s sessionAuthenticateResponse);

        void onSessionDelete(@NotNull Sign$Model.c deletedSession);

        void onSessionEvent(@NotNull Sign$Model.e sessionEvent);

        void onSessionEvent(@NotNull Sign$Model.t sessionEvent);

        void onSessionExtend(@NotNull Sign$Model.q session);

        void onSessionRejected(@NotNull Sign$Model.o rejectedSession);

        void onSessionRequestResponse(@NotNull Sign$Model.w response);

        void onSessionUpdate(@NotNull Sign$Model.z updatedSession);
    }

    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,R(\u00101\u001a\u0016\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062À\u0006\u0003"}, d2 = {"Lcom/reown/sign/client/SignInterface$WalletDelegate;", "", "Lcom/reown/sign/client/Sign$Model$u;", "sessionProposal", "Lcom/reown/sign/client/Sign$Model$a0;", "verifyContext", "", "onSessionProposal", "(Lcom/reown/sign/client/Sign$Model$u;Lcom/reown/sign/client/Sign$Model$a0;)V", "Lcom/reown/sign/client/Sign$Model$v;", "sessionRequest", "onSessionRequest", "(Lcom/reown/sign/client/Sign$Model$v;Lcom/reown/sign/client/Sign$Model$a0;)V", "Lcom/reown/sign/client/Sign$Model$c;", "deletedSession", "onSessionDelete", "(Lcom/reown/sign/client/Sign$Model$c;)V", "Lcom/reown/sign/client/Sign$Model$q;", "session", "onSessionExtend", "(Lcom/reown/sign/client/Sign$Model$q;)V", "Lcom/reown/sign/client/Sign$Model$y;", "settleSessionResponse", "onSessionSettleResponse", "(Lcom/reown/sign/client/Sign$Model$y;)V", "Lcom/reown/sign/client/Sign$Model$x;", "sessionUpdateResponse", "onSessionUpdateResponse", "(Lcom/reown/sign/client/Sign$Model$x;)V", "Lcom/reown/sign/client/Sign$Model$f;", "proposal", "onProposalExpired", "(Lcom/reown/sign/client/Sign$Model$f;)V", "Lcom/reown/sign/client/Sign$Model$g;", "request", "onRequestExpired", "(Lcom/reown/sign/client/Sign$Model$g;)V", "Lcom/reown/sign/client/Sign$Model$b;", ServerProtocol.DIALOG_PARAM_STATE, "onConnectionStateChange", "(Lcom/reown/sign/client/Sign$Model$b;)V", "Lcom/reown/sign/client/Sign$Model$d;", "error", "onError", "(Lcom/reown/sign/client/Sign$Model$d;)V", "Lkotlin/Function2;", "Lcom/reown/sign/client/Sign$Model$r;", "getOnSessionAuthenticate", "()Lkotlin/jvm/functions/Function2;", "onSessionAuthenticate", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WalletDelegate {
        Function2<Sign$Model.r, Sign$Model.a0, Unit> getOnSessionAuthenticate();

        void onConnectionStateChange(@NotNull Sign$Model.b state);

        void onError(@NotNull Sign$Model.d error);

        void onProposalExpired(@NotNull Sign$Model.f proposal);

        void onRequestExpired(@NotNull Sign$Model.g request);

        void onSessionDelete(@NotNull Sign$Model.c deletedSession);

        void onSessionExtend(@NotNull Sign$Model.q session);

        void onSessionProposal(@NotNull Sign$Model.u sessionProposal, @NotNull Sign$Model.a0 verifyContext);

        void onSessionRequest(@NotNull Sign$Model.v sessionRequest, @NotNull Sign$Model.a0 verifyContext);

        void onSessionSettleResponse(@NotNull Sign$Model.y settleSessionResponse);

        void onSessionUpdateResponse(@NotNull Sign$Model.x sessionUpdateResponse);
    }

    void approveAuthenticate(@NotNull a.b approve, @NotNull Function1<? super a.b, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void approveSession(@NotNull a.C0323a approve, @NotNull Function1<? super a.C0323a, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void authenticate(@NotNull a.c authenticate, String walletAppLink, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void connect(@NotNull a.d connect, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void connect(@NotNull a.e connectParams, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void decryptMessage(@NotNull a.f params, @NotNull Function1<? super Sign$Model.i, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void disconnect(@NotNull a.g disconnect, @NotNull Function1<? super a.g, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void dispatchEnvelope(@NotNull String urlWithEnvelope, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void emit(@NotNull a.h emit, @NotNull Function1<? super a.h, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void extend(@NotNull a.i extend, @NotNull Function1<? super a.i, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    @NotNull
    String formatAuthMessage(@NotNull a.j formatMessage);

    Sign$Model.q getActiveSessionByTopic(@NotNull String topic);

    @NotNull
    List<Sign$Model.q> getListOfActiveSessions();

    @NotNull
    List<Sign$Model.a0> getListOfVerifyContexts();

    @NotNull
    List<Sign$Model.r> getPendingAuthenticateRequests();

    @NotNull
    List<Sign$Model.v> getPendingSessionRequests(@NotNull String topic);

    @NotNull
    List<Sign$Model.u> getSessionProposals();

    Sign$Model.a0 getVerifyContext(long id2);

    void initialize(@NotNull a.k init, @NotNull Function0<Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void ping(@NotNull a.l ping, Sign$Listeners.SessionPing sessionPing);

    void rejectAuthenticate(@NotNull a.n reject, @NotNull Function1<? super a.n, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void rejectSession(@NotNull a.m reject, @NotNull Function1<? super a.m, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void request(@NotNull a.o request, @NotNull Function1<? super Sign$Model.p, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void respond(@NotNull a.p response, @NotNull Function1<? super a.p, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);

    void setDappDelegate(@NotNull DappDelegate delegate);

    void setWalletDelegate(@NotNull WalletDelegate delegate);

    void update(@NotNull a.q update, @NotNull Function1<? super a.q, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError);
}
