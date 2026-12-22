package g8;

import a2.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f25167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f25168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f25169g;

    public a(@NotNull String id2, boolean z10, @NotNull String url, String str, @NotNull List<String> headers, Long l10, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f25163a = id2;
        this.f25164b = z10;
        this.f25165c = url;
        this.f25166d = str;
        this.f25167e = headers;
        this.f25168f = l10;
        this.f25169g = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, String str, boolean z10, String str2, String str3, List list, Long l10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f25163a;
        }
        if ((i10 & 2) != 0) {
            z10 = aVar.f25164b;
        }
        if ((i10 & 4) != 0) {
            str2 = aVar.f25165c;
        }
        if ((i10 & 8) != 0) {
            str3 = aVar.f25166d;
        }
        if ((i10 & 16) != 0) {
            list = aVar.f25167e;
        }
        if ((i10 & 32) != 0) {
            l10 = aVar.f25168f;
        }
        if ((i10 & 64) != 0) {
            j10 = aVar.f25169g;
        }
        long j11 = j10;
        List list2 = list;
        Long l11 = l10;
        return aVar.copy(str, z10, str2, str3, list2, l11, j11);
    }

    @NotNull
    public final String component1() {
        return this.f25163a;
    }

    public final boolean component2() {
        return this.f25164b;
    }

    @NotNull
    public final String component3() {
        return this.f25165c;
    }

    public final String component4() {
        return this.f25166d;
    }

    @NotNull
    public final List<String> component5() {
        return this.f25167e;
    }

    public final Long component6() {
        return this.f25168f;
    }

    public final long component7() {
        return this.f25169g;
    }

    @NotNull
    public final a copy(@NotNull String id2, boolean z10, @NotNull String url, String str, @NotNull List<String> headers, Long l10, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new a(id2, z10, url, str, headers, l10, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f25163a, aVar.f25163a) && this.f25164b == aVar.f25164b && Intrinsics.areEqual(this.f25165c, aVar.f25165c) && Intrinsics.areEqual(this.f25166d, aVar.f25166d) && Intrinsics.areEqual(this.f25167e, aVar.f25167e) && Intrinsics.areEqual(this.f25168f, aVar.f25168f) && this.f25169g == aVar.f25169g;
    }

    public final Long getDuration() {
        return this.f25168f;
    }

    @NotNull
    public final List<String> getHeaders() {
        return this.f25167e;
    }

    @NotNull
    public final String getId() {
        return this.f25163a;
    }

    public final String getPayload() {
        return this.f25166d;
    }

    public final long getTimestamp() {
        return this.f25169g;
    }

    @NotNull
    public final String getUrl() {
        return this.f25165c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    public int hashCode() {
        int iHashCode = this.f25163a.hashCode() * 31;
        boolean z10 = this.f25164b;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int iHashCode2 = (((iHashCode + r12) * 31) + this.f25165c.hashCode()) * 31;
        String str = this.f25166d;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.f25167e.hashCode()) * 31;
        Long l10 = this.f25168f;
        return ((iHashCode3 + (l10 != null ? l10.hashCode() : 0)) * 31) + k.a(this.f25169g);
    }

    public final boolean isOutgoing() {
        return this.f25164b;
    }

    @NotNull
    public String toString() {
        return "NetworkLogEntry(id=" + this.f25163a + ", isOutgoing=" + this.f25164b + ", url=" + this.f25165c + ", payload=" + this.f25166d + ", headers=" + this.f25167e + ", duration=" + this.f25168f + ", timestamp=" + this.f25169g + ')';
    }
}
