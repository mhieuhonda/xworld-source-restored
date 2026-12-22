package io.opencensus.trace;

/* JADX INFO: loaded from: classes6.dex */
public interface ContextManager {
    ContextHandle currentContext();

    Span getValue(ContextHandle contextHandle);

    ContextHandle withValue(ContextHandle contextHandle, Span span);
}
