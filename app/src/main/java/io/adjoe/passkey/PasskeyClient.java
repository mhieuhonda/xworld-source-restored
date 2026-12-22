package io.adjoe.passkey;

import android.app.Activity;
import android.content.Context;
import androidx.credentials.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.foundation.C1113f;
import io.adjoe.foundation.G;
import io.adjoe.foundation.Z;
import io.adjoe.johttp.JoHttp;
import io.adjoe.logger.JoeLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J|\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\fj\b\u0012\u0004\u0012\u00020\u0010`\u000eH&J\u0094\u0001\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00030\fj\b\u0012\u0004\u0012\u00020\u0014`\u000e2$\u0010\u000b\u001a \u0012\b\u0012\u00060\u0007j\u0002`\u0015\u0012\u0004\u0012\u00020\u00030\fj\f\u0012\b\u0012\u00060\u0007j\u0002`\u0015`\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\fj\b\u0012\u0004\u0012\u00020\u0010`\u000eH&¨\u0006\u0017"}, d2 = {"Lio/adjoe/passkey/PasskeyClient;", "", FirebaseAnalytics.Event.LOGIN, "", "activity", "Landroid/app/Activity;", "sdkHash", "", "userId", "advertiserUserId", "externalUserId", "onSuccess", "Lkotlin/Function1;", "Lio/adjoe/passkey/LoginFinish;", "Lio/adjoe/utils/Action;", "onFailure", "Lio/adjoe/passkey/PasskeyException;", "register", "rewardsConnectId", "onPasskeyCreated", "Lio/adjoe/passkey/PasskeyData;", "Lio/adjoe/Message;", "Companion", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface PasskeyClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f27328a;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/adjoe/passkey/PasskeyClient$Companion;", "", "Landroid/content/Context;", "context", "Lio/adjoe/executor/JoExecutorScope;", "executorScope", "Lio/adjoe/johttp/JoHttp;", "joHttp", "Lio/adjoe/logger/JoeLogger;", "logger", "Lio/adjoe/passkey/PasskeyClient;", "create", "(Landroid/content/Context;Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/johttp/JoHttp;Lio/adjoe/logger/JoeLogger;)Lio/adjoe/passkey/PasskeyClient;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f27328a = new Companion();

        @NotNull
        public final PasskeyClient create(@NotNull Context context, @NotNull JoExecutorScope executorScope, @NotNull JoHttp joHttp, JoeLogger logger) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(executorScope, "executorScope");
            Intrinsics.checkNotNullParameter(joHttp, "joHttp");
            return new Z(executorScope, new G(joHttp, logger), new C1113f(l.Companion.create(context)), logger);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void login$default(PasskeyClient passkeyClient, Activity activity, String str, String str2, String str3, String str4, Function1 function1, Function1 function12, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            passkeyClient.login(activity, str, str2, str3, str4, function1, function12);
        }

        public static /* synthetic */ void register$default(PasskeyClient passkeyClient, Activity activity, String str, String str2, String str3, Function1 function1, Function1 function12, Function1 function13, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            passkeyClient.register(activity, str, str2, str3, function1, function12, function13);
        }
    }

    void login(@NotNull Activity activity, String sdkHash, String userId, String advertiserUserId, String externalUserId, @NotNull Function1<? super LoginFinish, Unit> onSuccess, @NotNull Function1<? super PasskeyException, Unit> onFailure);

    void register(@NotNull Activity activity, String userId, String externalUserId, String rewardsConnectId, @NotNull Function1<? super PasskeyData, Unit> onPasskeyCreated, @NotNull Function1<? super String, Unit> onSuccess, @NotNull Function1<? super PasskeyException, Unit> onFailure);
}
