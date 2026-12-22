package yb;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean contains(@NotNull e eVar, @NotNull T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value.compareTo(eVar.getStart()) >= 0 && value.compareTo(eVar.getEndInclusive()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean isEmpty(@NotNull e eVar) {
            return eVar.getStart().compareTo(eVar.getEndInclusive()) > 0;
        }
    }

    boolean contains(@NotNull Comparable<Object> comparable);

    @NotNull
    Comparable<Object> getEndInclusive();

    @NotNull
    Comparable<Object> getStart();

    boolean isEmpty();
}
