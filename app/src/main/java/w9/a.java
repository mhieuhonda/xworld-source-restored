package w9;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f47370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f47371b;

    public a(@NotNull Class<Object> type, @NotNull Function1<? super Moshi, ? extends JsonAdapter<Object>> adapter) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f47370a = type;
        this.f47371b = adapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, Class cls, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cls = aVar.f47370a;
        }
        if ((i10 & 2) != 0) {
            function1 = aVar.f47371b;
        }
        return aVar.copy(cls, function1);
    }

    @NotNull
    public final Class<Object> component1() {
        return this.f47370a;
    }

    @NotNull
    public final Function1<Moshi, JsonAdapter<Object>> component2() {
        return this.f47371b;
    }

    @NotNull
    public final a copy(@NotNull Class<Object> type, @NotNull Function1<? super Moshi, ? extends JsonAdapter<Object>> adapter) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return new a(type, adapter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f47370a, aVar.f47370a) && Intrinsics.areEqual(this.f47371b, aVar.f47371b);
    }

    @NotNull
    public final Function1<Moshi, JsonAdapter<Object>> getAdapter() {
        return this.f47371b;
    }

    @NotNull
    public final Class<Object> getType() {
        return this.f47370a;
    }

    public int hashCode() {
        return (this.f47370a.hashCode() * 31) + this.f47371b.hashCode();
    }

    @NotNull
    public String toString() {
        return "JsonAdapterEntry(type=" + this.f47370a.getName() + ")";
    }
}
