package yb;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface l {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean contains(@NotNull l lVar, @NotNull T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value.compareTo(lVar.getStart()) >= 0 && value.compareTo(lVar.getEndExclusive()) < 0;
        }

        public static <T extends Comparable<? super T>> boolean isEmpty(@NotNull l lVar) {
            return lVar.getStart().compareTo(lVar.getEndExclusive()) >= 0;
        }
    }

    boolean contains(@NotNull Comparable<Object> comparable);

    @NotNull
    Comparable<Object> getEndExclusive();

    @NotNull
    Comparable<Object> getStart();

    boolean isEmpty();
}
