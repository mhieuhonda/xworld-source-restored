package org.apache.http.impl;

import androidx.constraintlayout.core.motion.utils.x;
import com.google.api.client.http.HttpStatusCodes;
import com.google.mlkit.common.MlKitException;
import java.util.Locale;
import org.apache.http.u;

/* JADX INFO: loaded from: classes7.dex */
public class f implements u {
    public static final f INSTANCE = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[][] f34829a = {null, new String[3], new String[8], new String[8], new String[30], new String[8]};

    static {
        a(200, "OK");
        a(201, "Created");
        a(202, "Accepted");
        a(204, "No Content");
        a(301, "Moved Permanently");
        a(302, "Moved Temporarily");
        a(304, "Not Modified");
        a(400, "Bad Request");
        a(401, "Unauthorized");
        a(403, "Forbidden");
        a(HttpStatusCodes.STATUS_CODE_NOT_FOUND, "Not Found");
        a(429, "Too Many Requests");
        a(500, "Internal Server Error");
        a(x.d.TYPE_TRANSITION_EASING, "Not Implemented");
        a(502, "Bad Gateway");
        a(503, "Service Unavailable");
        a(100, "Continue");
        a(307, "Temporary Redirect");
        a(HttpStatusCodes.STATUS_CODE_METHOD_NOT_ALLOWED, "Method Not Allowed");
        a(HttpStatusCodes.STATUS_CODE_CONFLICT, "Conflict");
        a(412, "Precondition Failed");
        a(413, "Request Too Long");
        a(414, "Request-URI Too Long");
        a(415, "Unsupported Media Type");
        a(300, "Multiple Choices");
        a(303, "See Other");
        a(305, "Use Proxy");
        a(x.b.TYPE_VISIBILITY, "Payment Required");
        a(406, "Not Acceptable");
        a(407, "Proxy Authentication Required");
        a(408, "Request Timeout");
        a(101, "Switching Protocols");
        a(203, "Non Authoritative Information");
        a(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, "Reset Content");
        a(206, "Partial Content");
        a(x.d.TYPE_PERCENT_HEIGHT, "Gateway Timeout");
        a(x.d.TYPE_SIZE_PERCENT, "Http Version Not Supported");
        a(410, "Gone");
        a(411, "Length Required");
        a(416, "Requested Range Not Satisfiable");
        a(417, "Expectation Failed");
        a(102, "Processing");
        a(207, "Multi-Status");
        a(422, "Unprocessable Entity");
        a(419, "Insufficient Space On Resource");
        a(420, "Method Failure");
        a(x.b.TYPE_WAVE_PERIOD, "Locked");
        a(x.d.TYPE_PERCENT_Y, "Insufficient Storage");
        a(x.b.TYPE_WAVE_OFFSET, "Failed Dependency");
    }

    public static void a(int i10, String str) {
        int i11 = i10 / 100;
        f34829a[i11][i10 - (i11 * 100)] = str;
    }

    @Override // org.apache.http.u
    public String getReason(int i10, Locale locale) {
        jf.a.check(i10 >= 100 && i10 < 600, "Unknown category for status code " + i10);
        int i11 = i10 / 100;
        int i12 = i10 - (i11 * 100);
        String[] strArr = f34829a[i11];
        if (strArr.length > i12) {
            return strArr[i12];
        }
        return null;
    }
}
