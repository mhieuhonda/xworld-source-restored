package uniffi.yttrium;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Luniffi/yttrium/Endpoints;", "", "rpc", "Luniffi/yttrium/Endpoint;", "bundler", "paymaster", "(Luniffi/yttrium/Endpoint;Luniffi/yttrium/Endpoint;Luniffi/yttrium/Endpoint;)V", "getBundler", "()Luniffi/yttrium/Endpoint;", "setBundler", "(Luniffi/yttrium/Endpoint;)V", "getPaymaster", "setPaymaster", "getRpc", "setRpc", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Endpoints {

    @NotNull
    private Endpoint bundler;

    @NotNull
    private Endpoint paymaster;

    @NotNull
    private Endpoint rpc;

    public Endpoints(@NotNull Endpoint rpc, @NotNull Endpoint bundler, @NotNull Endpoint paymaster) {
        Intrinsics.checkNotNullParameter(rpc, "rpc");
        Intrinsics.checkNotNullParameter(bundler, "bundler");
        Intrinsics.checkNotNullParameter(paymaster, "paymaster");
        this.rpc = rpc;
        this.bundler = bundler;
        this.paymaster = paymaster;
    }

    public static /* synthetic */ Endpoints copy$default(Endpoints endpoints, Endpoint endpoint, Endpoint endpoint2, Endpoint endpoint3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            endpoint = endpoints.rpc;
        }
        if ((i10 & 2) != 0) {
            endpoint2 = endpoints.bundler;
        }
        if ((i10 & 4) != 0) {
            endpoint3 = endpoints.paymaster;
        }
        return endpoints.copy(endpoint, endpoint2, endpoint3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Endpoint getRpc() {
        return this.rpc;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Endpoint getBundler() {
        return this.bundler;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Endpoint getPaymaster() {
        return this.paymaster;
    }

    @NotNull
    public final Endpoints copy(@NotNull Endpoint rpc, @NotNull Endpoint bundler, @NotNull Endpoint paymaster) {
        Intrinsics.checkNotNullParameter(rpc, "rpc");
        Intrinsics.checkNotNullParameter(bundler, "bundler");
        Intrinsics.checkNotNullParameter(paymaster, "paymaster");
        return new Endpoints(rpc, bundler, paymaster);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Endpoints)) {
            return false;
        }
        Endpoints endpoints = (Endpoints) other;
        return Intrinsics.areEqual(this.rpc, endpoints.rpc) && Intrinsics.areEqual(this.bundler, endpoints.bundler) && Intrinsics.areEqual(this.paymaster, endpoints.paymaster);
    }

    @NotNull
    public final Endpoint getBundler() {
        return this.bundler;
    }

    @NotNull
    public final Endpoint getPaymaster() {
        return this.paymaster;
    }

    @NotNull
    public final Endpoint getRpc() {
        return this.rpc;
    }

    public int hashCode() {
        return (((this.rpc.hashCode() * 31) + this.bundler.hashCode()) * 31) + this.paymaster.hashCode();
    }

    public final void setBundler(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "<set-?>");
        this.bundler = endpoint;
    }

    public final void setPaymaster(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "<set-?>");
        this.paymaster = endpoint;
    }

    public final void setRpc(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "<set-?>");
        this.rpc = endpoint;
    }

    @NotNull
    public String toString() {
        return "Endpoints(rpc=" + this.rpc + ", bundler=" + this.bundler + ", paymaster=" + this.paymaster + ")";
    }
}
