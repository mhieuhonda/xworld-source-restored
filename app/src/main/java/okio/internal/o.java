package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.f f34314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f34321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Long f34324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f34325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Long f34326m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f34327n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f34328o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f34329p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f34330q;

    public o(@NotNull okio.f canonicalPath, boolean z10, @NotNull String comment, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.f34314a = canonicalPath;
        this.f34315b = z10;
        this.f34316c = comment;
        this.f34317d = j10;
        this.f34318e = j11;
        this.f34319f = j12;
        this.f34320g = i10;
        this.f34321h = j13;
        this.f34322i = i11;
        this.f34323j = i12;
        this.f34324k = l10;
        this.f34325l = l11;
        this.f34326m = l12;
        this.f34327n = num;
        this.f34328o = num2;
        this.f34329p = num3;
        this.f34330q = new ArrayList();
    }

    @NotNull
    public final o copy$okio(Integer num, Integer num2, Integer num3) {
        return new o(this.f34314a, this.f34315b, this.f34316c, this.f34317d, this.f34318e, this.f34319f, this.f34320g, this.f34321h, this.f34322i, this.f34323j, this.f34324k, this.f34325l, this.f34326m, num, num2, num3);
    }

    @NotNull
    public final okio.f getCanonicalPath() {
        return this.f34314a;
    }

    @NotNull
    public final List<okio.f> getChildren() {
        return this.f34330q;
    }

    @NotNull
    public final String getComment() {
        return this.f34316c;
    }

    public final long getCompressedSize() {
        return this.f34318e;
    }

    public final int getCompressionMethod() {
        return this.f34320g;
    }

    public final long getCrc() {
        return this.f34317d;
    }

    public final Long getCreatedAtMillis$okio() {
        Long l10 = this.f34326m;
        if (l10 != null) {
            return Long.valueOf(t.filetimeToEpochMillis(l10.longValue()));
        }
        Integer num = this.f34329p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final int getDosLastModifiedAtDate() {
        return this.f34322i;
    }

    public final int getDosLastModifiedAtTime() {
        return this.f34323j;
    }

    public final Integer getExtendedCreatedAtSeconds() {
        return this.f34329p;
    }

    public final Integer getExtendedLastAccessedAtSeconds() {
        return this.f34328o;
    }

    public final Integer getExtendedLastModifiedAtSeconds() {
        return this.f34327n;
    }

    public final Long getLastAccessedAtMillis$okio() {
        Long l10 = this.f34325l;
        if (l10 != null) {
            return Long.valueOf(t.filetimeToEpochMillis(l10.longValue()));
        }
        Integer num = this.f34328o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final Long getLastModifiedAtMillis$okio() {
        Long l10 = this.f34324k;
        if (l10 != null) {
            return Long.valueOf(t.filetimeToEpochMillis(l10.longValue()));
        }
        Integer num = this.f34327n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.f34323j;
        if (i10 != -1) {
            return t.dosDateTimeToEpochMillis(this.f34322i, i10);
        }
        return null;
    }

    public final Long getNtfsCreatedAtFiletime() {
        return this.f34326m;
    }

    public final Long getNtfsLastAccessedAtFiletime() {
        return this.f34325l;
    }

    public final Long getNtfsLastModifiedAtFiletime() {
        return this.f34324k;
    }

    public final long getOffset() {
        return this.f34321h;
    }

    public final long getSize() {
        return this.f34319f;
    }

    public final boolean isDirectory() {
        return this.f34315b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ o(okio.f fVar, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num4;
        boolean z11;
        Integer num5;
        boolean z12 = (i13 & 2) != 0 ? false : z10;
        String str2 = (i13 & 4) != 0 ? "" : str;
        long j14 = (i13 & 8) != 0 ? -1L : j10;
        long j15 = (i13 & 16) != 0 ? -1L : j11;
        long j16 = (i13 & 32) != 0 ? -1L : j12;
        int i14 = (i13 & 64) != 0 ? -1 : i10;
        long j17 = (i13 & 128) == 0 ? j13 : -1L;
        int i15 = (i13 & 256) != 0 ? -1 : i11;
        int i16 = (i13 & 512) == 0 ? i12 : -1;
        Long l13 = (i13 & 1024) != 0 ? null : l10;
        Long l14 = (i13 & 2048) != 0 ? null : l11;
        boolean z13 = z12;
        Long l15 = (i13 & 4096) != 0 ? null : l12;
        Integer num6 = (i13 & 8192) != 0 ? null : num;
        Integer num7 = (i13 & 16384) != 0 ? null : num2;
        if ((i13 & 32768) != 0) {
            num4 = num6;
            z11 = z13;
            num5 = null;
        } else {
            num4 = num6;
            z11 = z13;
            num5 = num3;
        }
        this(fVar, z11, str2, j14, j15, j16, i14, j17, i15, i16, l13, l14, l15, num4, num7, num5);
    }
}
