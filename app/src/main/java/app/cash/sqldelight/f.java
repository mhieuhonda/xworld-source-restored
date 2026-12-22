package app.cash.sqldelight;

import app.cash.sqldelight.c;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f15999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v6.d f16000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16003f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i10, @NotNull String[] queryKeys, @NotNull v6.d driver, @NotNull String fileName, @NotNull String label, @NotNull String query, @NotNull Function1<? super v6.c, Object> mapper) {
        super(mapper);
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f15998a = i10;
        this.f15999b = queryKeys;
        this.f16000c = driver;
        this.f16001d = fileName;
        this.f16002e = label;
        this.f16003f = query;
    }

    @Override // app.cash.sqldelight.c
    public void addListener(@NotNull c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        v6.d dVar = this.f16000c;
        String[] strArr = this.f15999b;
        dVar.addListener((String[]) Arrays.copyOf(strArr, strArr.length), listener);
    }

    @Override // app.cash.sqldelight.ExecutableQuery
    @NotNull
    public <R> v6.b execute(@NotNull Function1<? super v6.c, ? extends v6.b> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return this.f16000c.executeQuery(Integer.valueOf(this.f15998a), this.f16003f, mapper, 0, null);
    }

    @Override // app.cash.sqldelight.c
    public void removeListener(@NotNull c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        v6.d dVar = this.f16000c;
        String[] strArr = this.f15999b;
        dVar.removeListener((String[]) Arrays.copyOf(strArr, strArr.length), listener);
    }

    @NotNull
    public String toString() {
        return this.f16001d + kotlinx.serialization.json.internal.b.COLON + this.f16002e;
    }
}
