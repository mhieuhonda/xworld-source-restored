package q8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43423a;

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ e copy$default(e eVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eVar.f43423a;
        }
        return eVar.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f43423a;
    }

    @NotNull
    public final e copy(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new e(value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.areEqual(this.f43423a, ((e) obj).f43423a);
    }

    @NotNull
    public final String getValue() {
        return this.f43423a;
    }

    public int hashCode() {
        return this.f43423a.hashCode();
    }

    @NotNull
    public String toString() {
        return "Topic(value=" + this.f43423a + ")";
    }

    public e(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f43423a = value;
    }

    public /* synthetic */ e(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? v9.a.getEmpty(StringCompanionObject.INSTANCE) : str);
    }
}
