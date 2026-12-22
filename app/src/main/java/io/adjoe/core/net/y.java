package io.adjoe.core.net;

import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile y f26737b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f26738a;

    public y(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f26738a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t10, Throwable th2) {
        String value;
        ThreadGroup threadGroup;
        Intrinsics.checkNotNullParameter("uncaught-exception", "category");
        u4 u4Var = new u4("uncaught-exception");
        u4Var.f26604e = "Uncaught exception in thread " + t10.getName();
        long id2 = t10.getId();
        Intrinsics.checkNotNullParameter("ThreadID", "name");
        u4Var.f26601b.put("ThreadID", Long.valueOf(id2));
        String value2 = t10.getName();
        Intrinsics.checkNotNullParameter("ThreadName", "name");
        Intrinsics.checkNotNullParameter(value2, "value");
        u4Var.f26601b.put("ThreadName", value2);
        Intrinsics.checkNotNullParameter(t10, "t");
        try {
            threadGroup = t10.getThreadGroup();
        } catch (Exception unused) {
        }
        if (threadGroup != null) {
            value = threadGroup.getName();
            Intrinsics.checkNotNullExpressionValue(value, "getName(...)");
        } else {
            value = "";
        }
        Intrinsics.checkNotNullParameter("ThreadGroup", "name");
        Intrinsics.checkNotNullParameter(value, "value");
        u4Var.f26601b.put("ThreadGroup", value);
        int priority = t10.getPriority();
        Intrinsics.checkNotNullParameter("ThreadPriority", "name");
        u4Var.f26601b.put("ThreadPriority", Integer.valueOf(priority));
        String value3 = t10.getState().name();
        Intrinsics.checkNotNullParameter("ThreadState", "name");
        Intrinsics.checkNotNullParameter(value3, "value");
        u4Var.f26601b.put("ThreadState", value3);
        o6 o6Var = o6.f26380a;
        Intrinsics.checkNotNull(o6Var);
        u4Var.f26603d = o6Var;
        if (th2 != null) {
            u4Var.f26605f = th2;
        }
        u4Var.a();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f26738a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t10, th2);
        }
    }
}
