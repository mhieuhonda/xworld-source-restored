package io.opencensus.contrib.http.util;

import io.opencensus.trace.propagation.TextFormat;

/* JADX INFO: loaded from: classes6.dex */
public class HttpPropagationUtil {
    private HttpPropagationUtil() {
    }

    public static TextFormat getCloudTraceFormat() {
        return new CloudTraceFormat();
    }
}
