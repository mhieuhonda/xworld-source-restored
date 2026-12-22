package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Luniffi/yttrium/Config;", "", "endpoints", "Luniffi/yttrium/Endpoints;", "(Luniffi/yttrium/Endpoints;)V", "getEndpoints", "()Luniffi/yttrium/Endpoints;", "setEndpoints", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Config {

    @NotNull
    private Endpoints endpoints;

    public Config(@NotNull Endpoints endpoints) {
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        this.endpoints = endpoints;
    }

    public static /* synthetic */ Config copy$default(Config config, Endpoints endpoints, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            endpoints = config.endpoints;
        }
        return config.copy(endpoints);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Endpoints getEndpoints() {
        return this.endpoints;
    }

    @NotNull
    public final Config copy(@NotNull Endpoints endpoints) {
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        return new Config(endpoints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Config) && Intrinsics.areEqual(this.endpoints, ((Config) other).endpoints);
    }

    @NotNull
    public final Endpoints getEndpoints() {
        return this.endpoints;
    }

    public int hashCode() {
        return this.endpoints.hashCode();
    }

    public final void setEndpoints(@NotNull Endpoints endpoints) {
        Intrinsics.checkNotNullParameter(endpoints, "<set-?>");
        this.endpoints = endpoints;
    }

    @NotNull
    public String toString() {
        return "Config(endpoints=" + this.endpoints + ")";
    }
}
