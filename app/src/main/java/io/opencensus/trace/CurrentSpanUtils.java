package io.opencensus.trace;

import io.opencensus.common.Scope;
import io.opencensus.trace.unsafe.ContextHandleUtils;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
final class CurrentSpanUtils {

    public static final class CallableInSpan<V> implements Callable<V> {
        private final Callable<V> callable;
        private final boolean endSpan;
        private final Span span;

        @Override // java.util.concurrent.Callable
        public V call() throws Exception {
            ContextHandle contextHandleAttach = ContextHandleUtils.withValue(ContextHandleUtils.currentContext(), this.span).attach();
            try {
                try {
                    try {
                        V vCall = this.callable.call();
                        ContextHandleUtils.currentContext().detach(contextHandleAttach);
                        if (this.endSpan) {
                            this.span.end();
                        }
                        return vCall;
                    } catch (Throwable th2) {
                        CurrentSpanUtils.setErrorStatus(this.span, th2);
                        if (th2 instanceof Error) {
                            throw th2;
                        }
                        throw new RuntimeException("unexpected", th2);
                    }
                } catch (Exception e10) {
                    CurrentSpanUtils.setErrorStatus(this.span, e10);
                    throw e10;
                }
            } catch (Throwable th3) {
                ContextHandleUtils.currentContext().detach(contextHandleAttach);
                if (this.endSpan) {
                    this.span.end();
                }
                throw th3;
            }
        }

        private CallableInSpan(Span span, Callable<V> callable, boolean z10) {
            this.span = span;
            this.callable = callable;
            this.endSpan = z10;
        }
    }

    public static final class RunnableInSpan implements Runnable {
        private final boolean endSpan;
        private final Runnable runnable;
        private final Span span;

        @Override // java.lang.Runnable
        public void run() {
            ContextHandle contextHandleAttach = ContextHandleUtils.withValue(ContextHandleUtils.currentContext(), this.span).attach();
            try {
                this.runnable.run();
                ContextHandleUtils.currentContext().detach(contextHandleAttach);
                if (this.endSpan) {
                    this.span.end();
                }
            } catch (Throwable th2) {
                try {
                    CurrentSpanUtils.setErrorStatus(this.span, th2);
                    if (th2 instanceof RuntimeException) {
                        throw ((RuntimeException) th2);
                    }
                    if (!(th2 instanceof Error)) {
                        throw new RuntimeException("unexpected", th2);
                    }
                    throw ((Error) th2);
                } catch (Throwable th3) {
                    ContextHandleUtils.currentContext().detach(contextHandleAttach);
                    if (this.endSpan) {
                        this.span.end();
                    }
                    throw th3;
                }
            }
        }

        private RunnableInSpan(Span span, Runnable runnable, boolean z10) {
            this.span = span;
            this.runnable = runnable;
            this.endSpan = z10;
        }
    }

    public static final class ScopeInSpan implements Scope {
        private final boolean endSpan;
        private final ContextHandle origContext;
        private final Span span;

        @Override // io.opencensus.common.Scope, io.opencensus.common.NonThrowingCloseable, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ContextHandleUtils.currentContext().detach(this.origContext);
            if (this.endSpan) {
                this.span.end();
            }
        }

        private ScopeInSpan(Span span, boolean z10) {
            this.span = span;
            this.endSpan = z10;
            this.origContext = ContextHandleUtils.withValue(ContextHandleUtils.currentContext(), span).attach();
        }
    }

    private CurrentSpanUtils() {
    }

    public static Span getCurrentSpan() {
        return ContextHandleUtils.getValue(ContextHandleUtils.currentContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setErrorStatus(Span span, Throwable th2) {
        span.setStatus(Status.UNKNOWN.withDescription(th2.getMessage() == null ? th2.getClass().getSimpleName() : th2.getMessage()));
    }

    public static Scope withSpan(Span span, boolean z10) {
        return new ScopeInSpan(span, z10);
    }

    public static Runnable withSpan(Span span, boolean z10, Runnable runnable) {
        return new RunnableInSpan(span, runnable, z10);
    }

    public static <C> Callable<C> withSpan(Span span, boolean z10, Callable<C> callable) {
        return new CallableInSpan(span, callable, z10);
    }
}
