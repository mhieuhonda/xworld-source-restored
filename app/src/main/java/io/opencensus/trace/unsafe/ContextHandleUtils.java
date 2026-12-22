package io.opencensus.trace.unsafe;

import io.grpc.Context;
import io.opencensus.internal.Provider;
import io.opencensus.trace.ContextHandle;
import io.opencensus.trace.ContextManager;
import io.opencensus.trace.Span;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class ContextHandleUtils {
    private static final Logger LOGGER = Logger.getLogger(ContextHandleUtils.class.getName());
    private static final ContextManager CONTEXT_MANAGER = loadContextManager(ContextManager.class.getClassLoader());

    private ContextHandleUtils() {
    }

    public static ContextHandle currentContext() {
        return CONTEXT_MANAGER.currentContext();
    }

    public static Span getValue(ContextHandle contextHandle) {
        return CONTEXT_MANAGER.getValue(contextHandle);
    }

    private static ContextManager loadContextManager(ClassLoader classLoader) {
        try {
            return (ContextManager) Provider.createInstance(Class.forName("io.opentelemetry.opencensusshim.OpenTelemetryContextManager", true, classLoader), ContextManager.class);
        } catch (ClassNotFoundException e10) {
            LOGGER.log(Level.FINE, "Couldn't load full implementation for OpenTelemetry context manager, now loading original implementation.", (Throwable) e10);
            return new ContextManagerImpl();
        }
    }

    public static Context tryExtractGrpcContext(ContextHandle contextHandle) {
        if (contextHandle instanceof ContextHandleImpl) {
            return ((ContextHandleImpl) contextHandle).getContext();
        }
        return null;
    }

    public static ContextHandle withValue(ContextHandle contextHandle, Span span) {
        return CONTEXT_MANAGER.withValue(contextHandle, span);
    }
}
