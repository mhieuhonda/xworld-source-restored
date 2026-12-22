package kotlin;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f30261a;

    static {
        Result.Companion companion = Result.INSTANCE;
        f30261a = Result.m4919constructorimpl(kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED());
    }

    public static final <T, R> R invoke(@NotNull a aVar, T t10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return (R) new d(aVar.getBlock$kotlin_stdlib(), t10).runCallLoop();
    }
}
