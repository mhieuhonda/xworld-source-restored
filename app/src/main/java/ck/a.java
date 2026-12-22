package ck;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.d;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;
import sj.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    public static /* synthetic */ sj.b defaultLogger$default(a aVar, Level level, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            level = Level.INFO;
        }
        return aVar.defaultLogger(level);
    }

    @NotNull
    public final oj.b defaultContext() {
        return oj.a.INSTANCE;
    }

    @NotNull
    public final LazyThreadSafetyMode defaultLazyMode() {
        return LazyThreadSafetyMode.SYNCHRONIZED;
    }

    @NotNull
    public final sj.b defaultLogger(@NotNull Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new c(level);
    }

    public final String getClassFullNameOrNull(@NotNull d kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return kClass.getQualifiedName();
    }

    @NotNull
    public final String getClassName(@NotNull d kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String name = tb.a.getJavaClass(kClass).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @NotNull
    public final String getStackTrace(@NotNull Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(e10);
        sb2.append(rj.b.ERROR_SEPARATOR);
        StackTraceElement[] stackTrace = e10.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (e0.contains$default((CharSequence) className, (CharSequence) "sun.reflect", false, 2, (Object) null)) {
                break;
            }
            arrayList.add(stackTraceElement);
        }
        sb2.append(p0.joinToString$default(arrayList, rj.b.ERROR_SEPARATOR, null, null, 0, null, null, 62, null));
        return sb2.toString();
    }

    @NotNull
    public final <K, V> Map<K, V> safeHashMap() {
        return new ConcurrentHashMap();
    }

    @NotNull
    public final <K> Set<K> safeSet() {
        Set<K> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        return setNewSetFromMap;
    }

    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public final <R> R m3901synchronized(@NotNull Object lock, @NotNull Function0<? extends R> block) {
        R rInvoke;
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (lock) {
            rInvoke = block.invoke();
        }
        return rInvoke;
    }
}
