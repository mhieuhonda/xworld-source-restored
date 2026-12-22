package androidx.camera.core.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f2858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f2859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2860c;

    public r3(@NotNull Map<b4, ? extends o3> useCaseStreamSpecs, @NotNull Map<f, ? extends o3> attachedSurfaceStreamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(useCaseStreamSpecs, "useCaseStreamSpecs");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecs, "attachedSurfaceStreamSpecs");
        this.f2858a = useCaseStreamSpecs;
        this.f2859b = attachedSurfaceStreamSpecs;
        this.f2860c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ r3 copy$default(r3 r3Var, Map map, Map map2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = r3Var.f2858a;
        }
        if ((i11 & 2) != 0) {
            map2 = r3Var.f2859b;
        }
        if ((i11 & 4) != 0) {
            i10 = r3Var.f2860c;
        }
        return r3Var.copy(map, map2, i10);
    }

    @NotNull
    public final Map<b4, o3> component1() {
        return this.f2858a;
    }

    @NotNull
    public final Map<f, o3> component2() {
        return this.f2859b;
    }

    public final int component3() {
        return this.f2860c;
    }

    @NotNull
    public final r3 copy(@NotNull Map<b4, ? extends o3> useCaseStreamSpecs, @NotNull Map<f, ? extends o3> attachedSurfaceStreamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(useCaseStreamSpecs, "useCaseStreamSpecs");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecs, "attachedSurfaceStreamSpecs");
        return new r3(useCaseStreamSpecs, attachedSurfaceStreamSpecs, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) obj;
        return Intrinsics.areEqual(this.f2858a, r3Var.f2858a) && Intrinsics.areEqual(this.f2859b, r3Var.f2859b) && this.f2860c == r3Var.f2860c;
    }

    @NotNull
    public final Map<f, o3> getAttachedSurfaceStreamSpecs() {
        return this.f2859b;
    }

    public final int getMaxSupportedFrameRate() {
        return this.f2860c;
    }

    @NotNull
    public final Map<b4, o3> getUseCaseStreamSpecs() {
        return this.f2858a;
    }

    public int hashCode() {
        return (((this.f2858a.hashCode() * 31) + this.f2859b.hashCode()) * 31) + this.f2860c;
    }

    @NotNull
    public String toString() {
        return "SurfaceStreamSpecQueryResult(useCaseStreamSpecs=" + this.f2858a + ", attachedSurfaceStreamSpecs=" + this.f2859b + ", maxSupportedFrameRate=" + this.f2860c + ')';
    }
}
