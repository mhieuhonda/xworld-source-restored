package io.adjoe.sdk;

import io.adjoe.core.net.w1;
import io.adjoe.sdk.PlaytimeException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\rB\u001d\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B3\b\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"Lio/adjoe/sdk/PlaytimeNotInitializedException;", "Lio/adjoe/sdk/PlaytimeException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "errorType", "Lio/adjoe/sdk/PlaytimeException$ErrorType;", "isRetryable", "", ru.ok.android.sdk.d.PARAM_CODE, "(Ljava/lang/String;Ljava/lang/Throwable;Lio/adjoe/sdk/PlaytimeException$ErrorType;ZLjava/lang/String;)V", "Errors", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class PlaytimeNotInitializedException extends PlaytimeException {
    /* JADX WARN: Multi-variable type inference failed */
    public PlaytimeNotInitializedException(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public PlaytimeNotInitializedException(String str, Throwable th2) {
        super(str, th2, null, false, null, 28, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0004\u0010\u000bj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/sdk/PlaytimeNotInitializedException$Errors;", "", "Lio/adjoe/sdk/a;", "Lio/adjoe/sdk/PlaytimeNotInitializedException;", "getThrowable", "()Lio/adjoe/sdk/PlaytimeNotInitializedException;", "", "cause", "(Ljava/lang/Throwable;)Lio/adjoe/sdk/PlaytimeNotInitializedException;", "", "message", "(Ljava/lang/String;)Lio/adjoe/sdk/PlaytimeNotInitializedException;", "Companion", "SDK_NOT_INITIALIZED", "SDK_NOT_FOUND_IN_MANIFEST", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Errors implements a {
        public static final Errors SDK_NOT_FOUND_IN_MANIFEST;
        public static final Errors SDK_NOT_INITIALIZED;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Errors[] f27633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ kotlin.enums.a f27634b;

        static {
            u uVar = new u();
            SDK_NOT_INITIALIZED = uVar;
            t tVar = new t();
            SDK_NOT_FOUND_IN_MANIFEST = tVar;
            Errors[] errorsArr = {uVar, tVar};
            f27633a = errorsArr;
            f27634b = kotlin.enums.b.enumEntries(errorsArr);
            INSTANCE = new Companion(null);
        }

        public Errors(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return f27634b;
        }

        public static Errors valueOf(String str) {
            return (Errors) Enum.valueOf(Errors.class, str);
        }

        public static Errors[] values() {
            return (Errors[]) f27633a.clone();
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

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeNotInitializedException m4890getThrowable() {
            Intrinsics.checkNotNullParameter(this, "<this>");
            Intrinsics.checkNotNullParameter("PlaytimeNotInitializedException", "className");
            return new PlaytimeNotInitializedException(w1.a(this, "PlaytimeNotInitializedException", null), null, getErrorType(), isRetryable(), w1.a(this, "PlaytimeNotInitializedException"));
        }

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeNotInitializedException m4892getThrowable(@NotNull Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new PlaytimeNotInitializedException(w1.a(this, "PlaytimeNotInitializedException", cause), cause, getErrorType(), isRetryable(), w1.a(this, "PlaytimeNotInitializedException"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeNotInitializedException m4891getThrowable(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new PlaytimeNotInitializedException(message, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ PlaytimeNotInitializedException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaytimeNotInitializedException(String str, Throwable th2, @NotNull PlaytimeException.ErrorType errorType, boolean z10, @NotNull String code) {
        super(str, th2, errorType, z10, code);
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(code, "code");
    }
}
