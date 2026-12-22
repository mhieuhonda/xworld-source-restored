package androidx.compose.ui;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface p extends CoroutineContext.Element {

    @NotNull
    public static final b Key = b.f9702a;

    public static final class a {
        public static <R> R fold(@NotNull p pVar, R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.a.fold(pVar, r10, function2);
        }

        public static <E extends CoroutineContext.Element> E get(@NotNull p pVar, @NotNull CoroutineContext.b bVar) {
            return (E) CoroutineContext.Element.a.get(pVar, bVar);
        }

        @NotNull
        public static CoroutineContext minusKey(@NotNull p pVar, @NotNull CoroutineContext.b bVar) {
            return CoroutineContext.Element.a.minusKey(pVar, bVar);
        }

        @NotNull
        public static CoroutineContext plus(@NotNull p pVar, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.a.plus(pVar, coroutineContext);
        }
    }

    public static final class b implements CoroutineContext.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f9702a = new b();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    /* synthetic */ Object fold(Object obj, @NotNull Function2 function2);

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    /* synthetic */ CoroutineContext.Element get(@NotNull CoroutineContext.b bVar);

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    CoroutineContext.b getKey();

    float getScaleFactor();

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext minusKey(@NotNull CoroutineContext.b bVar);

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    /* synthetic */ CoroutineContext plus(@NotNull CoroutineContext coroutineContext);
}
