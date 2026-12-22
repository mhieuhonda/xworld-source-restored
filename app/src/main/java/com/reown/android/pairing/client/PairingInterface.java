package com.reown.android.pairing.client;

import com.facebook.share.internal.ShareConstants;
import com.reown.android.Core;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u001dJ\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H&J(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\t\u001a\u00020\nH&J<\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u00072\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H&J&\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\n2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H'J&\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00102\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H'J\u001c\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H'J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/pairing/client/PairingInterface;", "", "initialize", "", "create", "Lcom/reown/android/Core$Model$Pairing;", "onError", "Lkotlin/Function1;", "Lcom/reown/android/Core$Model$Error;", "methods", "", "pair", "Lcom/reown/android/Core$Params$Pair;", "onSuccess", "disconnect", PushMessagingService.KEY_TOPIC, "Lcom/reown/android/Core$Params$Disconnect;", "ping", "Lcom/reown/android/Core$Params$Ping;", "pairingPing", "Lcom/reown/android/Core$Listeners$PairingPing;", "getPairings", "", "validatePairingUri", "", ShareConstants.MEDIA_URI, "setDelegate", "delegate", "Lcom/reown/android/pairing/client/PairingInterface$Delegate;", "Delegate", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PairingInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0017J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/reown/android/pairing/client/PairingInterface$Delegate;", "", "onPairingDelete", "", "deletedPairing", "Lcom/reown/android/Core$Model$DeletedPairing;", "onPairingExpired", "expiredPairing", "Lcom/reown/android/Core$Model$ExpiredPairing;", "onPairingState", "pairingState", "Lcom/reown/android/Core$Model$PairingState;", "android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Delegate {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onPairingDelete(@NotNull Delegate delegate, @NotNull Core.Model.DeletedPairing deletedPairing) {
                Intrinsics.checkNotNullParameter(deletedPairing, "deletedPairing");
                h.a(delegate, deletedPairing);
            }

            @Deprecated
            public static void onPairingExpired(@NotNull Delegate delegate, @NotNull Core.Model.ExpiredPairing expiredPairing) {
                Intrinsics.checkNotNullParameter(expiredPairing, "expiredPairing");
                h.b(delegate, expiredPairing);
            }

            @Deprecated
            public static void onPairingState(@NotNull Delegate delegate, @NotNull Core.Model.PairingState pairingState) {
                Intrinsics.checkNotNullParameter(pairingState, "pairingState");
                h.c(delegate, pairingState);
            }
        }

        void onPairingDelete(@NotNull Core.Model.DeletedPairing deletedPairing);

        void onPairingExpired(@NotNull Core.Model.ExpiredPairing expiredPairing);

        void onPairingState(@NotNull Core.Model.PairingState pairingState);
    }

    Core.Model.Pairing create(@NotNull Function1<? super Core.Model.Error, Unit> onError);

    Core.Model.Pairing create(@NotNull Function1<? super Core.Model.Error, Unit> onError, @NotNull String methods);

    void disconnect(@NotNull Core.Params.Disconnect disconnect, @NotNull Function1<? super Core.Model.Error, Unit> onError);

    void disconnect(@NotNull String topic, @NotNull Function1<? super Core.Model.Error, Unit> onError);

    @NotNull
    List<Core.Model.Pairing> getPairings();

    void initialize();

    void pair(@NotNull Core.Params.Pair pair, @NotNull Function1<? super Core.Params.Pair, Unit> onSuccess, @NotNull Function1<? super Core.Model.Error, Unit> onError);

    void ping(@NotNull Core.Params.Ping ping, Core.Listeners.PairingPing pairingPing);

    void setDelegate(@NotNull Delegate delegate);

    boolean validatePairingUri(@NotNull String uri);
}
