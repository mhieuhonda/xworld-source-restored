package app.cash.sqldelight;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f15962a;

    public b(@NotNull Enum<Object>[] enumValues) {
        Intrinsics.checkNotNullParameter(enumValues, "enumValues");
        this.f15962a = enumValues;
    }

    @Override // app.cash.sqldelight.a
    @NotNull
    public Enum<Object> decode(@NotNull String databaseValue) {
        Intrinsics.checkNotNullParameter(databaseValue, "databaseValue");
        for (Enum<Object> r32 : this.f15962a) {
            if (Intrinsics.areEqual(r32.name(), databaseValue)) {
                return r32;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @Override // app.cash.sqldelight.a
    @NotNull
    public String encode(@NotNull Enum<Object> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.name();
    }
}
