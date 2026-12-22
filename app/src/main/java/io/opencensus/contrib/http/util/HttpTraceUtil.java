package io.opencensus.contrib.http.util;

import androidx.constraintlayout.core.motion.utils.x;
import com.google.api.client.http.HttpStatusCodes;
import io.opencensus.trace.Status;

/* JADX INFO: loaded from: classes6.dex */
public final class HttpTraceUtil {
    private static final Status STATUS_100;
    private static final Status STATUS_101;
    private static final Status STATUS_402;
    private static final Status STATUS_405;
    private static final Status STATUS_406;
    private static final Status STATUS_407;
    private static final Status STATUS_408;
    private static final Status STATUS_409;
    private static final Status STATUS_410;
    private static final Status STATUS_411;
    private static final Status STATUS_412;
    private static final Status STATUS_413;
    private static final Status STATUS_414;
    private static final Status STATUS_415;
    private static final Status STATUS_416;
    private static final Status STATUS_417;
    private static final Status STATUS_500;
    private static final Status STATUS_502;
    private static final Status STATUS_505;

    static {
        Status status = Status.UNKNOWN;
        STATUS_100 = status.withDescription("Continue");
        STATUS_101 = status.withDescription("Switching Protocols");
        STATUS_402 = status.withDescription("Payment Required");
        STATUS_405 = status.withDescription("Method Not Allowed");
        STATUS_406 = status.withDescription("Not Acceptable");
        STATUS_407 = status.withDescription("Proxy Authentication Required");
        STATUS_408 = status.withDescription("Request Time-out");
        STATUS_409 = status.withDescription("Conflict");
        STATUS_410 = status.withDescription("Gone");
        STATUS_411 = status.withDescription("Length Required");
        STATUS_412 = status.withDescription("Precondition Failed");
        STATUS_413 = status.withDescription("Request Entity Too Large");
        STATUS_414 = status.withDescription("Request-URI Too Large");
        STATUS_415 = status.withDescription("Unsupported Media Type");
        STATUS_416 = status.withDescription("Requested range not satisfiable");
        STATUS_417 = status.withDescription("Expectation Failed");
        STATUS_500 = status.withDescription("Internal Server Error");
        STATUS_502 = status.withDescription("Bad Gateway");
        STATUS_505 = status.withDescription("HTTP Version not supported");
    }

    private HttpTraceUtil() {
    }

    public static final Status parseResponseStatus(int i10, Throwable th2) {
        String message;
        if (th2 != null) {
            message = th2.getMessage();
            if (message == null) {
                message = th2.getClass().getSimpleName();
            }
        } else {
            message = null;
        }
        if (i10 == 0) {
            return Status.UNKNOWN.withDescription(message);
        }
        if (i10 >= 200 && i10 < 400) {
            return Status.OK;
        }
        if (i10 == 100) {
            return STATUS_100;
        }
        if (i10 == 101) {
            return STATUS_101;
        }
        if (i10 == 429) {
            return Status.RESOURCE_EXHAUSTED.withDescription(message);
        }
        switch (i10) {
            case 400:
                return Status.INVALID_ARGUMENT.withDescription(message);
            case 401:
                return Status.UNAUTHENTICATED.withDescription(message);
            case x.b.TYPE_VISIBILITY /* 402 */:
                return STATUS_402;
            case 403:
                return Status.PERMISSION_DENIED.withDescription(message);
            case HttpStatusCodes.STATUS_CODE_NOT_FOUND /* 404 */:
                return Status.NOT_FOUND.withDescription(message);
            case HttpStatusCodes.STATUS_CODE_METHOD_NOT_ALLOWED /* 405 */:
                return STATUS_405;
            case 406:
                return STATUS_406;
            case 407:
                return STATUS_407;
            case 408:
                return STATUS_408;
            case HttpStatusCodes.STATUS_CODE_CONFLICT /* 409 */:
                return STATUS_409;
            case 410:
                return STATUS_410;
            case 411:
                return STATUS_411;
            case 412:
                return STATUS_412;
            case 413:
                return STATUS_413;
            case 414:
                return STATUS_414;
            case 415:
                return STATUS_415;
            case 416:
                return STATUS_416;
            case 417:
                return STATUS_417;
            default:
                switch (i10) {
                    case 500:
                        return STATUS_500;
                    case x.d.TYPE_TRANSITION_EASING /* 501 */:
                        return Status.UNIMPLEMENTED.withDescription(message);
                    case 502:
                        return STATUS_502;
                    case 503:
                        return Status.UNAVAILABLE.withDescription(message);
                    case x.d.TYPE_PERCENT_HEIGHT /* 504 */:
                        return Status.DEADLINE_EXCEEDED.withDescription(message);
                    case x.d.TYPE_SIZE_PERCENT /* 505 */:
                        return STATUS_505;
                    default:
                        return Status.UNKNOWN.withDescription(message);
                }
        }
    }
}
