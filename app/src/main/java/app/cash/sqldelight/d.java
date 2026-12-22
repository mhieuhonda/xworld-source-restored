package app.cash.sqldelight;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    @NotNull
    public static final <RowType> c Query(int i10, @NotNull String[] queryKeys, @NotNull v6.d driver, @NotNull String query, @NotNull Function1<? super v6.c, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return Query(i10, queryKeys, driver, "unknown", "unknown", query, mapper);
    }

    @NotNull
    public static final <RowType> c Query(int i10, @NotNull String[] queryKeys, @NotNull v6.d driver, @NotNull String fileName, @NotNull String label, @NotNull String query, @NotNull Function1<? super v6.c, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new f(i10, queryKeys, driver, fileName, label, query, mapper);
    }

    @NotNull
    public static final <RowType> ExecutableQuery Query(int i10, @NotNull v6.d driver, @NotNull String query, @NotNull Function1<? super v6.c, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return Query(i10, driver, "unknown", "unknown", query, mapper);
    }

    @NotNull
    public static final <RowType> ExecutableQuery Query(int i10, @NotNull v6.d driver, @NotNull String fileName, @NotNull String label, @NotNull String query, @NotNull Function1<? super v6.c, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new e(i10, driver, fileName, label, query, mapper);
    }
}
