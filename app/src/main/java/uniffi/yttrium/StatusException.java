package uniffi.yttrium;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import uniffi.yttrium.RustBuffer;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00062\u00060\u0001j\u0002`\u0002:\u0006\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Luniffi/yttrium/StatusException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "DecodingJson", "DecodingText", "ErrorHandler", "Request", "RequestFailed", "RequestFailedText", "Luniffi/yttrium/StatusException$DecodingJson;", "Luniffi/yttrium/StatusException$DecodingText;", "Luniffi/yttrium/StatusException$Request;", "Luniffi/yttrium/StatusException$RequestFailed;", "Luniffi/yttrium/StatusException$RequestFailedText;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class StatusException extends Exception {

    /* JADX INFO: renamed from: ErrorHandler, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR!\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Luniffi/yttrium/StatusException$DecodingJson;", "Luniffi/yttrium/StatusException;", "Lkotlin/u;", "Luniffi/yttrium/StatusCode;", "v1", "", "Luniffi/yttrium/SerdeJsonError;", "v2", "v3", "<init>", "(SLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", o5.a.LATITUDE_SOUTH, "getV1-Mh2AYeg", "()S", "Ljava/lang/String;", "getV2", "()Ljava/lang/String;", "getV3", "getMessage", "message", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DecodingJson extends StatusException {
        private final short v1;

        @NotNull
        private final String v2;

        @NotNull
        private final String v3;

        public /* synthetic */ DecodingJson(short s10, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(s10, str, str2);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + u.m5168toStringimpl(this.v1) + ", v2=" + this.v2 + ", v3=" + this.v3;
        }

        /* JADX INFO: renamed from: getV1-Mh2AYeg, reason: not valid java name and from getter */
        public final short getV1() {
            return this.v1;
        }

        @NotNull
        public final String getV2() {
            return this.v2;
        }

        @NotNull
        public final String getV3() {
            return this.v3;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private DecodingJson(short s10, String v22, String v32) {
            super(null);
            Intrinsics.checkNotNullParameter(v22, "v2");
            Intrinsics.checkNotNullParameter(v32, "v3");
            this.v1 = s10;
            this.v2 = v22;
            this.v3 = v32;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tR!\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/StatusException$DecodingText;", "Luniffi/yttrium/StatusException;", "Lkotlin/u;", "Luniffi/yttrium/StatusCode;", "v1", "", "Luniffi/yttrium/ReqwestError;", "v2", "<init>", "(SLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", o5.a.LATITUDE_SOUTH, "getV1-Mh2AYeg", "()S", "Ljava/lang/String;", "getV2", "()Ljava/lang/String;", "getMessage", "message", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DecodingText extends StatusException {
        private final short v1;

        @NotNull
        private final String v2;

        public /* synthetic */ DecodingText(short s10, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(s10, str);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + u.m5168toStringimpl(this.v1) + ", v2=" + this.v2;
        }

        /* JADX INFO: renamed from: getV1-Mh2AYeg, reason: not valid java name and from getter */
        public final short getV1() {
            return this.v1;
        }

        @NotNull
        public final String getV2() {
            return this.v2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private DecodingText(short s10, String v22) {
            super(null);
            Intrinsics.checkNotNullParameter(v22, "v2");
            this.v1 = s10;
            this.v2 = v22;
        }
    }

    /* JADX INFO: renamed from: uniffi.yttrium.StatusException$ErrorHandler, reason: from kotlin metadata */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Luniffi/yttrium/StatusException$ErrorHandler;", "Luniffi/yttrium/UniffiRustCallStatusErrorHandler;", "Luniffi/yttrium/StatusException;", "()V", "lift", "error_buf", "Luniffi/yttrium/RustBuffer$ByValue;", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements UniffiRustCallStatusErrorHandler<StatusException> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // uniffi.yttrium.UniffiRustCallStatusErrorHandler
        @NotNull
        public StatusException lift(@NotNull RustBuffer.ByValue error_buf) {
            Intrinsics.checkNotNullParameter(error_buf, "error_buf");
            return (StatusException) FfiConverterTypeStatusError.INSTANCE.lift2(error_buf);
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Luniffi/yttrium/StatusException$Request;", "Luniffi/yttrium/StatusException;", "v1", "", "Luniffi/yttrium/ReqwestError;", "(Ljava/lang/String;)V", "message", "getMessage", "()Ljava/lang/String;", "getV1", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Request extends StatusException {

        @NotNull
        private final String v1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Request(@NotNull String v12) {
            super(null);
            Intrinsics.checkNotNullParameter(v12, "v1");
            this.v1 = v12;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + this.v1;
        }

        @NotNull
        public final String getV1() {
            return this.v1;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Luniffi/yttrium/StatusException$RequestFailed;", "Luniffi/yttrium/StatusException;", "Lkotlin/u;", "Luniffi/yttrium/StatusCode;", "v1", "", "v2", "<init>", "(SLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", o5.a.LATITUDE_SOUTH, "getV1-Mh2AYeg", "()S", "Ljava/lang/String;", "getV2", "()Ljava/lang/String;", "getMessage", "message", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class RequestFailed extends StatusException {
        private final short v1;

        @NotNull
        private final String v2;

        public /* synthetic */ RequestFailed(short s10, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(s10, str);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + u.m5168toStringimpl(this.v1) + ", v2=" + this.v2;
        }

        /* JADX INFO: renamed from: getV1-Mh2AYeg, reason: not valid java name and from getter */
        public final short getV1() {
            return this.v1;
        }

        @NotNull
        public final String getV2() {
            return this.v2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private RequestFailed(short s10, String v22) {
            super(null);
            Intrinsics.checkNotNullParameter(v22, "v2");
            this.v1 = s10;
            this.v2 = v22;
        }
    }

    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tR!\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/StatusException$RequestFailedText;", "Luniffi/yttrium/StatusException;", "Lkotlin/u;", "Luniffi/yttrium/StatusCode;", "v1", "", "Luniffi/yttrium/ReqwestError;", "v2", "<init>", "(SLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", o5.a.LATITUDE_SOUTH, "getV1-Mh2AYeg", "()S", "Ljava/lang/String;", "getV2", "()Ljava/lang/String;", "getMessage", "message", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class RequestFailedText extends StatusException {
        private final short v1;

        @NotNull
        private final String v2;

        public /* synthetic */ RequestFailedText(short s10, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(s10, str);
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return "v1=" + u.m5168toStringimpl(this.v1) + ", v2=" + this.v2;
        }

        /* JADX INFO: renamed from: getV1-Mh2AYeg, reason: not valid java name and from getter */
        public final short getV1() {
            return this.v1;
        }

        @NotNull
        public final String getV2() {
            return this.v2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private RequestFailedText(short s10, String v22) {
            super(null);
            Intrinsics.checkNotNullParameter(v22, "v2");
            this.v1 = s10;
            this.v2 = v22;
        }
    }

    public /* synthetic */ StatusException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StatusException() {
    }
}
