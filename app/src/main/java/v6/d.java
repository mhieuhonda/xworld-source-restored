package v6;

import app.cash.sqldelight.c;
import app.cash.sqldelight.k;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface d extends Closeable {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b execute$default(d dVar, Integer num, String str, int i10, Function1 function1, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 8) != 0) {
                function1 = null;
            }
            return dVar.execute(num, str, i10, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b executeQuery$default(d dVar, Integer num, String str, Function1 function1, int i10, Function1 function12, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeQuery");
            }
            if ((i11 & 16) != 0) {
                function12 = null;
            }
            return dVar.executeQuery(num, str, function1, i10, function12);
        }
    }

    void addListener(@NotNull String[] strArr, @NotNull c.a aVar);

    k.a currentTransaction();

    @NotNull
    b execute(Integer num, @NotNull String str, int i10, Function1<? super e, Unit> function1);

    @NotNull
    <R> b executeQuery(Integer num, @NotNull String str, @NotNull Function1<? super c, ? extends b> function1, int i10, Function1<? super e, Unit> function12);

    @NotNull
    b newTransaction();

    void notifyListeners(@NotNull String... strArr);

    void removeListener(@NotNull String[] strArr, @NotNull c.a aVar);
}
