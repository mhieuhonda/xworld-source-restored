package io.adjoe.sdk.custom;

import io.adjoe.core.net.w1;
import io.adjoe.sdk.PlaytimeException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\bB\u001d\b\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCustomException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Errors", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class PlaytimeCustomException extends Exception {
    /* JADX WARN: Multi-variable type inference failed */
    public PlaytimeCustomException(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public PlaytimeCustomException(String str, Throwable th2) {
        super(str, th2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0004\u0010\u000bj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCustomException$Errors;", "", "Lio/adjoe/sdk/a;", "Lio/adjoe/sdk/custom/PlaytimeCustomException;", "getThrowable", "()Lio/adjoe/sdk/custom/PlaytimeCustomException;", "", "cause", "(Ljava/lang/Throwable;)Lio/adjoe/sdk/custom/PlaytimeCustomException;", "", "message", "(Ljava/lang/String;)Lio/adjoe/sdk/custom/PlaytimeCustomException;", "Companion", "CUSTOM_INTEGRATION_NOT_ALLOWED", "REQUEST_PARTNER_APPS_NOT_IN_MAIN", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Errors implements io.adjoe.sdk.a {
        public static final Errors CUSTOM_INTEGRATION_NOT_ALLOWED;
        public static final Errors REQUEST_PARTNER_APPS_NOT_IN_MAIN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Errors[] f27719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ kotlin.enums.a f27720b;

        static {
            a aVar = new a();
            CUSTOM_INTEGRATION_NOT_ALLOWED = aVar;
            b bVar = new b();
            REQUEST_PARTNER_APPS_NOT_IN_MAIN = bVar;
            Errors[] errorsArr = {aVar, bVar};
            f27719a = errorsArr;
            f27720b = kotlin.enums.b.enumEntries(errorsArr);
            INSTANCE = new Companion(null);
        }

        public Errors(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return f27720b;
        }

        public static Errors valueOf(String str) {
            return (Errors) Enum.valueOf(Errors.class, str);
        }

        public static Errors[] values() {
            return (Errors[]) f27719a.clone();
        }

        @NotNull
        public PlaytimeException.ErrorType getErrorType() {
            return PlaytimeException.ErrorType.UNKNOWN;
        }

        @Override // io.adjoe.sdk.a
        public abstract /* synthetic */ String getMessage();

        @Override // io.adjoe.sdk.a
        public /* bridge */ /* synthetic */ int getOrdinal() {
            return ordinal();
        }

        public boolean isRetryable() {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeCustomException m4893getThrowable() {
            Intrinsics.checkNotNullParameter(this, "<this>");
            Intrinsics.checkNotNullParameter("PlaytimeCustomException", "className");
            return new PlaytimeCustomException(w1.a(this, "PlaytimeCustomException", null), null, 2, 0 == true ? 1 : 0);
        }

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeCustomException m4895getThrowable(@NotNull Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new PlaytimeCustomException(w1.a(this, "PlaytimeCustomException", cause), cause);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeCustomException m4894getThrowable(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new PlaytimeCustomException(message, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ PlaytimeCustomException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2);
    }
}
