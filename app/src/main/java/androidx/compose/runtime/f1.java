package androidx.compose.runtime;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface f1 extends CoroutineContext.Element {

    @NotNull
    public static final b Key = b.f8044a;

    public static final class a {
        public static <R> R fold(@NotNull f1 f1Var, R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.a.fold(f1Var, r10, function2);
        }

        public static <E extends CoroutineContext.Element> E get(@NotNull f1 f1Var, @NotNull CoroutineContext.b bVar) {
            return (E) CoroutineContext.Element.a.get(f1Var, bVar);
        }

        @Deprecated
        @NotNull
        public static CoroutineContext.b getKey(@NotNull f1 f1Var) {
            return e1.a(f1Var);
        }

        @NotNull
        public static CoroutineContext minusKey(@NotNull f1 f1Var, @NotNull CoroutineContext.b bVar) {
            return CoroutineContext.Element.a.minusKey(f1Var, bVar);
        }

        @NotNull
        public static CoroutineContext plus(@NotNull f1 f1Var, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.a.plus(f1Var, coroutineContext);
        }
    }

    public static final class b implements CoroutineContext.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f8044a = new b();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    /* synthetic */ Object fold(Object obj, @NotNull Function2 function2);

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    /* synthetic */ CoroutineContext.Element get(@NotNull CoroutineContext.b bVar);

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    CoroutineContext.b getKey();

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext minusKey(@NotNull CoroutineContext.b bVar);

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext plus(@NotNull CoroutineContext coroutineContext);

    <R> Object withFrameNanos(@NotNull Function1<? super Long, ? extends R> function1, @NotNull kotlin.coroutines.e<? super R> eVar);
}
