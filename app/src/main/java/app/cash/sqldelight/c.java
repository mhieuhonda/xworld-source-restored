package app.cash.sqldelight;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends ExecutableQuery {

    public interface a {
        void queryResultsChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Function1<? super v6.c, Object> mapper) {
        super(mapper);
        Intrinsics.checkNotNullParameter(mapper, "mapper");
    }

    public abstract void addListener(@NotNull a aVar);

    public abstract void removeListener(@NotNull a aVar);
}
