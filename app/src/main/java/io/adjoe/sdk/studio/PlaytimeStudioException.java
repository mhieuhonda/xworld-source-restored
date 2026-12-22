package io.adjoe.sdk.studio;

import io.adjoe.core.net.w1;
import io.adjoe.sdk.PlaytimeException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u001d\b\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B3\b\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeStudioException;", "Lio/adjoe/sdk/PlaytimeException;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "errorType", "Lio/adjoe/sdk/PlaytimeException$ErrorType;", "isRetryable", "", ru.ok.android.sdk.d.PARAM_CODE, "(Ljava/lang/String;Ljava/lang/Throwable;Lio/adjoe/sdk/PlaytimeException$ErrorType;ZLjava/lang/String;)V", "Errors", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeStudioException extends PlaytimeException {
    /* JADX WARN: Multi-variable type inference failed */
    public PlaytimeStudioException(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public PlaytimeStudioException(String str, Throwable th2) {
        super(str, th2, null, false, null, 28, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0004\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeStudioException$Errors;", "", "Lio/adjoe/sdk/a;", "Lio/adjoe/sdk/studio/PlaytimeStudioException;", "getThrowable", "()Lio/adjoe/sdk/studio/PlaytimeStudioException;", "", "cause", "(Ljava/lang/Throwable;)Lio/adjoe/sdk/studio/PlaytimeStudioException;", "", "message", "(Ljava/lang/String;)Lio/adjoe/sdk/studio/PlaytimeStudioException;", "Companion", "DISABLED_STUDIO_INTEGRATION", "FEATURE_NOT_SUPPORTED", "USAGE_TRACKING_NOT_GRANTED", "MISSING_USER_UUID", "CAMPAIGN_NOT_INSTALLED", "CAMPAIGN_ALREADY_INSTALLED", "MISSING_TOKEN", "MISSING_CAMPAIGN_UUID", "ENGAGED_CLICKS_NOT_ALLOWED", "VIEW_NOT_EXECUTED_WITHIN_30_MINUTES", "IMAGE_URL_IS_NOT_VALID", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Errors implements io.adjoe.sdk.a {
        public static final Errors CAMPAIGN_ALREADY_INSTALLED;
        public static final Errors CAMPAIGN_NOT_INSTALLED;
        public static final Errors DISABLED_STUDIO_INTEGRATION;
        public static final Errors ENGAGED_CLICKS_NOT_ALLOWED;
        public static final Errors FEATURE_NOT_SUPPORTED;
        public static final Errors IMAGE_URL_IS_NOT_VALID;
        public static final Errors MISSING_CAMPAIGN_UUID;
        public static final Errors MISSING_TOKEN;
        public static final Errors MISSING_USER_UUID;
        public static final Errors USAGE_TRACKING_NOT_GRANTED;
        public static final Errors VIEW_NOT_EXECUTED_WITHIN_30_MINUTES;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Errors[] f27987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ kotlin.enums.a f27988b;

        static {
            c cVar = new c();
            DISABLED_STUDIO_INTEGRATION = cVar;
            e eVar = new e();
            FEATURE_NOT_SUPPORTED = eVar;
            j jVar = new j();
            USAGE_TRACKING_NOT_GRANTED = jVar;
            i iVar = new i();
            MISSING_USER_UUID = iVar;
            b bVar = new b();
            CAMPAIGN_NOT_INSTALLED = bVar;
            a aVar = new a();
            CAMPAIGN_ALREADY_INSTALLED = aVar;
            h hVar = new h();
            MISSING_TOKEN = hVar;
            g gVar = new g();
            MISSING_CAMPAIGN_UUID = gVar;
            d dVar = new d();
            ENGAGED_CLICKS_NOT_ALLOWED = dVar;
            k kVar = new k();
            VIEW_NOT_EXECUTED_WITHIN_30_MINUTES = kVar;
            f fVar = new f();
            IMAGE_URL_IS_NOT_VALID = fVar;
            Errors[] errorsArr = {cVar, eVar, jVar, iVar, bVar, aVar, hVar, gVar, dVar, kVar, fVar};
            f27987a = errorsArr;
            f27988b = kotlin.enums.b.enumEntries(errorsArr);
            INSTANCE = new Companion(null);
        }

        public Errors(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return f27988b;
        }

        public static Errors valueOf(String str) {
            return (Errors) Enum.valueOf(Errors.class, str);
        }

        public static Errors[] values() {
            return (Errors[]) f27987a.clone();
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
        public PlaytimeStudioException m4896getThrowable() {
            Intrinsics.checkNotNullParameter(this, "<this>");
            Intrinsics.checkNotNullParameter("PlaytimeStudioException", "className");
            return new PlaytimeStudioException(w1.a(this, "PlaytimeStudioException", null), null, getErrorType(), isRetryable(), w1.a(this, "PlaytimeStudioException"));
        }

        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeStudioException m4898getThrowable(@NotNull Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new PlaytimeStudioException(w1.a(this, "PlaytimeStudioException", cause), cause, getErrorType(), isRetryable(), w1.a(this, "PlaytimeStudioException"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* JADX INFO: renamed from: getThrowable, reason: merged with bridge method [inline-methods] */
        public PlaytimeStudioException m4897getThrowable(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new PlaytimeStudioException(message, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ PlaytimeStudioException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaytimeStudioException(String str, Throwable th2, @NotNull PlaytimeException.ErrorType errorType, boolean z10, @NotNull String code) {
        super(str, th2, errorType, z10, code);
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(code, "code");
    }
}
