package io.adjoe.utils;

import he.e;
import java.lang.Thread;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00124\u0010\n\u001a0\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b0\u0004j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005`\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/adjoe/utils/UncaughtExceptionHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "", "packageName", "Lkotlin/Function1;", "Lkotlin/Pair;", "Ljava/lang/Thread;", "", "", "Lio/adjoe/utils/Action;", "onError", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "register", "()V", "unregister", "t", "e", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUncaughtExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UncaughtExceptionHandler.kt\nio/adjoe/utils/UncaughtExceptionHandler\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n12474#2,2:80\n13309#2,2:83\n1#3:82\n*S KotlinDebug\n*F\n+ 1 UncaughtExceptionHandler.kt\nio/adjoe/utils/UncaughtExceptionHandler\n*L\n72#1:80,2\n75#1:83,2\n*E\n"})
public final class UncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f28035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Thread.UncaughtExceptionHandler f28036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f28037d;

    public UncaughtExceptionHandler(@NotNull String packageName, @NotNull Function1<? super Pair<? extends Thread, ? extends Throwable>, Unit> onError) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.f28034a = packageName;
        this.f28035b = onError;
    }

    public final boolean a(Throwable th2) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        m mVar = new m();
        mVar.add(th2);
        while (true) {
            if (mVar.isEmpty()) {
                return false;
            }
            Throwable th3 = (Throwable) mVar.removeFirst();
            if (setNewSetFromMap.add(th3)) {
                StackTraceElement[] stackTrace = th3.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    Intrinsics.checkNotNull(stackTraceElement);
                    if (Intrinsics.areEqual(stackTraceElement.getClassName(), this.f28034a)) {
                        return true;
                    }
                    String className = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                    if (z.startsWith$default(className, this.f28034a + e.EXTENSION_SEPARATOR, false, 2, null)) {
                        return true;
                    }
                }
                Throwable cause = th3.getCause();
                if (cause != null) {
                    mVar.add(cause);
                }
                Throwable[] suppressed = th3.getSuppressed();
                Intrinsics.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
                for (Throwable th4 : suppressed) {
                    Intrinsics.checkNotNull(th4);
                    mVar.add(th4);
                }
            }
        }
    }

    public final void register() {
        if (this.f28037d) {
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == this) {
            this.f28037d = true;
            return;
        }
        this.f28036c = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f28037d = true;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread t10, @NotNull Throwable e10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(e10, "e");
        try {
            if (a(e10)) {
                try {
                    this.f28035b.invoke(kotlin.m.to(t10, e10));
                } catch (Throwable unused) {
                }
            }
        } finally {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f28036c;
            if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
                uncaughtExceptionHandler.uncaughtException(t10, e10);
            }
        }
    }

    public final void unregister() {
        if (this.f28037d) {
            if (Thread.getDefaultUncaughtExceptionHandler() == this) {
                Thread.setDefaultUncaughtExceptionHandler(this.f28036c);
            }
            this.f28036c = null;
            this.f28037d = false;
        }
    }
}
