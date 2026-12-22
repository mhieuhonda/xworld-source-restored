package va;

import com.vk.silentauth.SilentAuthInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SilentAuthInfo f47100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47101b;

    public b(@NotNull SilentAuthInfo info, int i10) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f47100a = info;
        this.f47101b = i10;
    }

    public static /* synthetic */ b copy$default(b bVar, SilentAuthInfo silentAuthInfo, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            silentAuthInfo = bVar.f47100a;
        }
        if ((i11 & 2) != 0) {
            i10 = bVar.f47101b;
        }
        return bVar.copy(silentAuthInfo, i10);
    }

    @NotNull
    public final SilentAuthInfo component1() {
        return this.f47100a;
    }

    public final int component2() {
        return this.f47101b;
    }

    @NotNull
    public final b copy(@NotNull SilentAuthInfo info, int i10) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new b(info, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f47100a, bVar.f47100a) && this.f47101b == bVar.f47101b;
    }

    @NotNull
    public final SilentAuthInfo getInfo() {
        return this.f47100a;
    }

    public final int getProviderWeight() {
        return this.f47101b;
    }

    public int hashCode() {
        return (this.f47100a.hashCode() * 31) + this.f47101b;
    }

    @NotNull
    public String toString() {
        return "SilentAuthInfoWithProviderWeight(info=" + this.f47100a + ", providerWeight=" + this.f47101b + ")";
    }
}
