package t8;

import a2.k;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t8.a;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends a.AbstractC0666a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f45971c;

    public /* synthetic */ b(long j10, String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? "2.0" : str, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b copy$default(b bVar, long j10, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = bVar.f45969a;
        }
        if ((i10 & 2) != 0) {
            str = bVar.f45970b;
        }
        if ((i10 & 4) != 0) {
            list = bVar.f45971c;
        }
        return bVar.copy(j10, str, list);
    }

    public final long component1() {
        return this.f45969a;
    }

    @NotNull
    public final String component2() {
        return this.f45970b;
    }

    @NotNull
    public final List<String> component3() {
        return this.f45971c;
    }

    @NotNull
    public final b copy(long j10, @NotNull String jsonrpc, @NotNull List<String> result) {
        Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
        Intrinsics.checkNotNullParameter(result, "result");
        return new b(j10, jsonrpc, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f45969a == bVar.f45969a && Intrinsics.areEqual(this.f45970b, bVar.f45970b) && Intrinsics.areEqual(this.f45971c, bVar.f45971c);
    }

    @Override // t8.a.AbstractC0666a
    public long getId() {
        return this.f45969a;
    }

    @Override // t8.a.AbstractC0666a
    @NotNull
    public String getJsonrpc() {
        return this.f45970b;
    }

    @NotNull
    public final List<String> getResult() {
        return this.f45971c;
    }

    public int hashCode() {
        return (((k.a(this.f45969a) * 31) + this.f45970b.hashCode()) * 31) + this.f45971c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Acknowledgement(id=" + this.f45969a + ", jsonrpc=" + this.f45970b + ", result=" + this.f45971c + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j10, @NotNull String jsonrpc, @NotNull List<String> result) {
        super(null);
        Intrinsics.checkNotNullParameter(jsonrpc, "jsonrpc");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f45969a = j10;
        this.f45970b = jsonrpc;
        this.f45971c = result;
    }
}
