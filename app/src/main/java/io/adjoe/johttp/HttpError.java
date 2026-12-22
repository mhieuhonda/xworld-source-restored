package io.adjoe.johttp;

import com.facebook.internal.AnalyticsEvents;
import com.reown.android.push.notifications.PushMessagingService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0006\b\t\n\u000b\f\rB\u001b\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lio/adjoe/johttp/HttpError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED, "Http", "Network", "Parse", "Timeout", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, "Lio/adjoe/johttp/HttpError$Cancelled;", "Lio/adjoe/johttp/HttpError$Http;", "Lio/adjoe/johttp/HttpError$Network;", "Lio/adjoe/johttp/HttpError$Parse;", "Lio/adjoe/johttp/HttpError$Timeout;", "Lio/adjoe/johttp/HttpError$Unknown;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class HttpError extends Exception {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/HttpError$Cancelled;", "Lio/adjoe/johttp/HttpError;", "cause", "", "(Ljava/lang/Throwable;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Cancelled extends HttpError {
        /* JADX WARN: Multi-variable type inference failed */
        public Cancelled() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Cancelled(Throwable th2) {
            super(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED, th2, null);
        }

        public /* synthetic */ Cancelled(Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : th2);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/adjoe/johttp/HttpError$Http;", "Lio/adjoe/johttp/HttpError;", ru.ok.android.sdk.d.PARAM_CODE, "", PushMessagingService.KEY_BODY, "", "(ILjava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getCode", "()I", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Http extends HttpError {
        private final String body;
        private final int code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Http(int i10, String body) {
            super("HTTP " + i10 + ": " + body, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(body, "body");
            this.code = i10;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final int getCode() {
            return this.code;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/HttpError$Network;", "Lio/adjoe/johttp/HttpError;", "cause", "", "(Ljava/lang/Throwable;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Network extends HttpError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Network(Throwable cause) {
            super("Network error", cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/HttpError$Parse;", "Lio/adjoe/johttp/HttpError;", "cause", "", "(Ljava/lang/Throwable;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Parse extends HttpError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Parse(Throwable cause) {
            super("Parse error", cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/HttpError$Timeout;", "Lio/adjoe/johttp/HttpError;", "cause", "", "(Ljava/lang/Throwable;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Timeout extends HttpError {
        /* JADX WARN: Multi-variable type inference failed */
        public Timeout() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Timeout(Throwable th2) {
            super("Timeout", th2, null);
        }

        public /* synthetic */ Timeout(Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : th2);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/adjoe/johttp/HttpError$Unknown;", "Lio/adjoe/johttp/HttpError;", "cause", "", "(Ljava/lang/Throwable;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Unknown extends HttpError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(Throwable cause) {
            super("Unknown error", cause, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    public /* synthetic */ HttpError(String str, Throwable th2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th2);
    }

    private HttpError(String str, Throwable th2) {
        super(str, th2);
    }

    public /* synthetic */ HttpError(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2, null);
    }
}
