package io.adjoe.johttp;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lio/adjoe/johttp/ResponseInterceptor;", "", "intercept", "Lio/adjoe/johttp/RawResponse;", "request", "Lio/adjoe/johttp/Request;", "response", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ResponseInterceptor {
    RawResponse intercept(Request request, RawResponse response);
}
