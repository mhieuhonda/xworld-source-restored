package wj;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.option.KoinOption;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f47526a = new HashMap();

    public final <T> T getOrDefault$koin_core(@NotNull KoinOption op, T t10) {
        Intrinsics.checkNotNullParameter(op, "op");
        T t11 = (T) getOrNull$koin_core(op);
        if (t11 == null) {
            t11 = null;
        }
        return t11 == null ? t10 : t11;
    }

    public final <T> T getOrNull$koin_core(@NotNull KoinOption op) {
        Intrinsics.checkNotNullParameter(op, "op");
        T t10 = (T) this.f47526a.get(op);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    public final void setValues$koin_core(@NotNull Map<KoinOption, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.f47526a.putAll(values);
    }
}
