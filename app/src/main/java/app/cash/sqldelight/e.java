package app.cash.sqldelight;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends ExecutableQuery {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v6.d f15994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15997e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i10, @NotNull v6.d driver, @NotNull String fileName, @NotNull String label, @NotNull String query, @NotNull Function1<? super v6.c, Object> mapper) {
        super(mapper);
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f15993a = i10;
        this.f15994b = driver;
        this.f15995c = fileName;
        this.f15996d = label;
        this.f15997e = query;
    }

    @Override // app.cash.sqldelight.ExecutableQuery
    @NotNull
    public <R> v6.b execute(@NotNull Function1<? super v6.c, ? extends v6.b> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return this.f15994b.executeQuery(Integer.valueOf(this.f15993a), this.f15997e, mapper, 0, null);
    }

    @NotNull
    public String toString() {
        return this.f15995c + kotlinx.serialization.json.internal.b.COLON + this.f15996d;
    }
}
