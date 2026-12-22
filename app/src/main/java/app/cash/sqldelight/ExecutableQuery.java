package app.cash.sqldelight;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v6.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ExecutableQuery {

    @NotNull
    private final Function1<v6.c, Object> mapper;

    /* JADX WARN: Multi-variable type inference failed */
    public ExecutableQuery(@NotNull Function1<? super v6.c, Object> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.mapper = mapper;
    }

    @NotNull
    public abstract <R> v6.b execute(@NotNull Function1<? super v6.c, ? extends v6.b> function1);

    @NotNull
    public final List<Object> executeAsList() {
        return (List) execute(new Function1<v6.c, v6.b>() { // from class: app.cash.sqldelight.ExecutableQuery.executeAsList.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final v6.b invoke(@NotNull v6.c cursor) {
                Intrinsics.checkNotNullParameter(cursor, "cursor");
                ArrayList arrayList = new ArrayList();
                while (((Boolean) cursor.next().getValue()).booleanValue()) {
                    arrayList.add(ExecutableQuery.this.getMapper().invoke(cursor));
                }
                return b.d.m6796boximpl(b.d.m6797constructorimpl(arrayList));
            }
        }).getValue();
    }

    @NotNull
    public final Object executeAsOne() {
        Object objExecuteAsOneOrNull = executeAsOneOrNull();
        if (objExecuteAsOneOrNull != null) {
            return objExecuteAsOneOrNull;
        }
        throw new NullPointerException("ResultSet returned null for " + this);
    }

    public final Object executeAsOneOrNull() {
        return execute(new Function1<v6.c, v6.b>() { // from class: app.cash.sqldelight.ExecutableQuery.executeAsOneOrNull.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final v6.b invoke(@NotNull v6.c cursor) {
                Intrinsics.checkNotNullParameter(cursor, "cursor");
                if (!((Boolean) cursor.next().getValue()).booleanValue()) {
                    return b.d.m6796boximpl(b.d.m6797constructorimpl(null));
                }
                Object objInvoke = ExecutableQuery.this.getMapper().invoke(cursor);
                boolean zBooleanValue = ((Boolean) cursor.next().getValue()).booleanValue();
                ExecutableQuery executableQuery = ExecutableQuery.this;
                if (!zBooleanValue) {
                    return b.d.m6796boximpl(b.d.m6797constructorimpl(objInvoke));
                }
                throw new IllegalStateException(("ResultSet returned more than 1 row for " + executableQuery).toString());
            }
        }).getValue();
    }

    @NotNull
    public final Function1<v6.c, Object> getMapper() {
        return this.mapper;
    }
}
