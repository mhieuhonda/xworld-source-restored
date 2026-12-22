package o2;

import androidx.camera.core.UseCase;
import androidx.camera.core.impl.o3;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f34007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34008b;

    /* JADX WARN: Multi-variable type inference failed */
    public k() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ k copy$default(k kVar, Map map, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = kVar.f34007a;
        }
        if ((i11 & 2) != 0) {
            i10 = kVar.f34008b;
        }
        return kVar.copy(map, i10);
    }

    @NotNull
    public final Map<UseCase, o3> component1() {
        return this.f34007a;
    }

    public final int component2() {
        return this.f34008b;
    }

    @NotNull
    public final k copy(@NotNull Map<UseCase, ? extends o3> streamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(streamSpecs, "streamSpecs");
        return new k(streamSpecs, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f34007a, kVar.f34007a) && this.f34008b == kVar.f34008b;
    }

    public final int getMaxSupportedFrameRate() {
        return this.f34008b;
    }

    @NotNull
    public final Map<UseCase, o3> getStreamSpecs() {
        return this.f34007a;
    }

    public int hashCode() {
        return (this.f34007a.hashCode() * 31) + this.f34008b;
    }

    @NotNull
    public String toString() {
        return "StreamSpecQueryResult(streamSpecs=" + this.f34007a + ", maxSupportedFrameRate=" + this.f34008b + ')';
    }

    public k(@NotNull Map<UseCase, ? extends o3> streamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(streamSpecs, "streamSpecs");
        this.f34007a = streamSpecs;
        this.f34008b = i10;
    }

    public /* synthetic */ k(Map map, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? c1.emptyMap() : map, (i11 & 2) != 0 ? Integer.MAX_VALUE : i10);
    }
}
