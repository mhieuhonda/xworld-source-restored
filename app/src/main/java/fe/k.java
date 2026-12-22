package fe;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final okio.f f24804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f24805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f24806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f24807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f24808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f24809h;

    public k() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ k copy$default(k kVar, boolean z10, boolean z11, okio.f fVar, Long l10, Long l11, Long l12, Long l13, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = kVar.f24802a;
        }
        if ((i10 & 2) != 0) {
            z11 = kVar.f24803b;
        }
        if ((i10 & 4) != 0) {
            fVar = kVar.f24804c;
        }
        if ((i10 & 8) != 0) {
            l10 = kVar.f24805d;
        }
        if ((i10 & 16) != 0) {
            l11 = kVar.f24806e;
        }
        if ((i10 & 32) != 0) {
            l12 = kVar.f24807f;
        }
        if ((i10 & 64) != 0) {
            l13 = kVar.f24808g;
        }
        if ((i10 & 128) != 0) {
            map = kVar.f24809h;
        }
        Long l14 = l13;
        Map map2 = map;
        Long l15 = l11;
        Long l16 = l12;
        return kVar.copy(z10, z11, fVar, l10, l15, l16, l14, map2);
    }

    @NotNull
    public final k copy(boolean z10, boolean z11, okio.f fVar, Long l10, Long l11, Long l12, Long l13, @NotNull Map<kotlin.reflect.d, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new k(z10, z11, fVar, l10, l11, l12, l13, extras);
    }

    public final <T> T extra(@NotNull kotlin.reflect.d type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = this.f24809h.get(type);
        if (obj == null) {
            return null;
        }
        return (T) kotlin.reflect.e.cast(type, obj);
    }

    public final Long getCreatedAtMillis() {
        return this.f24806e;
    }

    @NotNull
    public final Map<kotlin.reflect.d, Object> getExtras() {
        return this.f24809h;
    }

    public final Long getLastAccessedAtMillis() {
        return this.f24808g;
    }

    public final Long getLastModifiedAtMillis() {
        return this.f24807f;
    }

    public final Long getSize() {
        return this.f24805d;
    }

    public final okio.f getSymlinkTarget() {
        return this.f24804c;
    }

    public final boolean isDirectory() {
        return this.f24803b;
    }

    public final boolean isRegularFile() {
        return this.f24802a;
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f24802a) {
            arrayList.add("isRegularFile");
        }
        if (this.f24803b) {
            arrayList.add("isDirectory");
        }
        if (this.f24805d != null) {
            arrayList.add("byteCount=" + this.f24805d);
        }
        if (this.f24806e != null) {
            arrayList.add("createdAt=" + this.f24806e);
        }
        if (this.f24807f != null) {
            arrayList.add("lastModifiedAt=" + this.f24807f);
        }
        if (this.f24808g != null) {
            arrayList.add("lastAccessedAt=" + this.f24808g);
        }
        if (!this.f24809h.isEmpty()) {
            arrayList.add("extras=" + this.f24809h);
        }
        return kotlin.collections.p0.joinToString$default(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public k(boolean z10, boolean z11, okio.f fVar, Long l10, Long l11, Long l12, Long l13, @NotNull Map<kotlin.reflect.d, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.f24802a = z10;
        this.f24803b = z11;
        this.f24804c = fVar;
        this.f24805d = l10;
        this.f24806e = l11;
        this.f24807f = l12;
        this.f24808g = l13;
        this.f24809h = kotlin.collections.c1.toMap(extras);
    }

    public /* synthetic */ k(boolean z10, boolean z11, okio.f fVar, Long l10, Long l11, Long l12, Long l13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : fVar, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : l13, (i10 & 128) != 0 ? kotlin.collections.c1.emptyMap() : map);
    }
}
