package com.reown.sign.client;

import com.reown.sign.client.Sign$Listeners;
import com.reown.sign.client.Sign$Model;
import com.reown.sign.client.SignInterface;
import com.reown.sign.client.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SignClient implements SignInterface {

    @NotNull
    public static final SignClient INSTANCE = new SignClient();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SignProtocol f20561a = SignProtocol.Companion.getInstance();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/reown/sign/client/SignClient$DappDelegate;", "Lcom/reown/sign/client/SignInterface$DappDelegate;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DappDelegate extends SignInterface.DappDelegate {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/reown/sign/client/SignClient$WalletDelegate;", "Lcom/reown/sign/client/SignInterface$WalletDelegate;", "sign_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface WalletDelegate extends SignInterface.WalletDelegate {
    }

    @Override // com.reown.sign.client.SignInterface
    public void approveAuthenticate(@NotNull a.b approve, @NotNull Function1<? super a.b, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(approve, "approve");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.approveAuthenticate(approve, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void approveSession(@NotNull a.C0323a approve, @NotNull Function1<? super a.C0323a, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(approve, "approve");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.approveSession(approve, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void authenticate(@NotNull a.c authenticate, String str, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(authenticate, "authenticate");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.authenticate(authenticate, str, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void connect(@NotNull a.d connect, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(connect, "connect");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.connect(connect, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void decryptMessage(@NotNull a.f params, @NotNull Function1<? super Sign$Model.i, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.decryptMessage(params, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void disconnect(@NotNull a.g disconnect, @NotNull Function1<? super a.g, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(disconnect, "disconnect");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.disconnect(disconnect, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void dispatchEnvelope(@NotNull String urlWithEnvelope, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(urlWithEnvelope, "urlWithEnvelope");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.dispatchEnvelope(urlWithEnvelope, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void emit(@NotNull a.h emit, @NotNull Function1<? super a.h, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.emit(emit, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void extend(@NotNull a.i extend, @NotNull Function1<? super a.i, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(extend, "extend");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.extend(extend, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    @NotNull
    public String formatAuthMessage(@NotNull a.j formatMessage) {
        Intrinsics.checkNotNullParameter(formatMessage, "formatMessage");
        return this.f20561a.formatAuthMessage(formatMessage);
    }

    @Override // com.reown.sign.client.SignInterface
    public Sign$Model.q getActiveSessionByTopic(@NotNull String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        return this.f20561a.getActiveSessionByTopic(topic);
    }

    @Override // com.reown.sign.client.SignInterface
    @NotNull
    public List<Sign$Model.q> getListOfActiveSessions() {
        return this.f20561a.getListOfActiveSessions();
    }

    @Override // com.reown.sign.client.SignInterface
    @NotNull
    public List<Sign$Model.a0> getListOfVerifyContexts() {
        return this.f20561a.getListOfVerifyContexts();
    }

    @Override // com.reown.sign.client.SignInterface
    @NotNull
    public List<Sign$Model.r> getPendingAuthenticateRequests() {
        return this.f20561a.getPendingAuthenticateRequests();
    }

    @Override // com.reown.sign.client.SignInterface
    @NotNull
    public List<Sign$Model.v> getPendingSessionRequests(@NotNull String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        return this.f20561a.getPendingSessionRequests(topic);
    }

    @Override // com.reown.sign.client.SignInterface
    @NotNull
    public List<Sign$Model.u> getSessionProposals() {
        return this.f20561a.getSessionProposals();
    }

    @Override // com.reown.sign.client.SignInterface
    public Sign$Model.a0 getVerifyContext(long j10) {
        return this.f20561a.getVerifyContext(j10);
    }

    @Override // com.reown.sign.client.SignInterface
    public void initialize(@NotNull a.k init, @NotNull Function0<Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(init, "init");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.initialize(init, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void ping(@NotNull a.l ping, Sign$Listeners.SessionPing sessionPing) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        this.f20561a.ping(ping, sessionPing);
    }

    @Override // com.reown.sign.client.SignInterface
    public void rejectAuthenticate(@NotNull a.n reject, @NotNull Function1<? super a.n, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(reject, "reject");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.rejectAuthenticate(reject, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void rejectSession(@NotNull a.m reject, @NotNull Function1<? super a.m, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(reject, "reject");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.rejectSession(reject, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void request(@NotNull a.o request, @NotNull Function1<? super Sign$Model.p, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.request(request, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void respond(@NotNull a.p response, @NotNull Function1<? super a.p, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.respond(response, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void setDappDelegate(@NotNull SignInterface.DappDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f20561a.setDappDelegate(delegate);
    }

    @Override // com.reown.sign.client.SignInterface
    public void setWalletDelegate(@NotNull SignInterface.WalletDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f20561a.setWalletDelegate(delegate);
    }

    @Override // com.reown.sign.client.SignInterface
    public void update(@NotNull a.q update, @NotNull Function1<? super a.q, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.update(update, onSuccess, onError);
    }

    @Override // com.reown.sign.client.SignInterface
    public void connect(@NotNull a.e connectParams, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super Sign$Model.d, Unit> onError) {
        Intrinsics.checkNotNullParameter(connectParams, "connectParams");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f20561a.connect(connectParams, onSuccess, onError);
    }
}
