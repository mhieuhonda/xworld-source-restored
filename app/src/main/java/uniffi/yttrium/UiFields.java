package uniffi.yttrium;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J[\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u000204HÖ\u0001R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00066"}, d2 = {"Luniffi/yttrium/UiFields;", "", "routeResponse", "Luniffi/yttrium/PrepareResponseAvailable;", "route", "", "Luniffi/yttrium/Route;", "localRouteTotal", "Luniffi/yttrium/Amount;", "bridge", "Luniffi/yttrium/TransactionFee;", "localBridgeTotal", "initial", "Luniffi/yttrium/TxnDetails;", "localTotal", "(Luniffi/yttrium/PrepareResponseAvailable;Ljava/util/List;Luniffi/yttrium/Amount;Ljava/util/List;Luniffi/yttrium/Amount;Luniffi/yttrium/TxnDetails;Luniffi/yttrium/Amount;)V", "getBridge", "()Ljava/util/List;", "setBridge", "(Ljava/util/List;)V", "getInitial", "()Luniffi/yttrium/TxnDetails;", "setInitial", "(Luniffi/yttrium/TxnDetails;)V", "getLocalBridgeTotal", "()Luniffi/yttrium/Amount;", "setLocalBridgeTotal", "(Luniffi/yttrium/Amount;)V", "getLocalRouteTotal", "setLocalRouteTotal", "getLocalTotal", "setLocalTotal", "getRoute", "setRoute", "getRouteResponse", "()Luniffi/yttrium/PrepareResponseAvailable;", "setRouteResponse", "(Luniffi/yttrium/PrepareResponseAvailable;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UiFields {

    @NotNull
    private List<TransactionFee> bridge;

    @NotNull
    private TxnDetails initial;

    @NotNull
    private Amount localBridgeTotal;

    @NotNull
    private Amount localRouteTotal;

    @NotNull
    private Amount localTotal;

    @NotNull
    private List<? extends Route> route;

    @NotNull
    private PrepareResponseAvailable routeResponse;

    public UiFields(@NotNull PrepareResponseAvailable routeResponse, @NotNull List<? extends Route> route, @NotNull Amount localRouteTotal, @NotNull List<TransactionFee> bridge, @NotNull Amount localBridgeTotal, @NotNull TxnDetails initial, @NotNull Amount localTotal) {
        Intrinsics.checkNotNullParameter(routeResponse, "routeResponse");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(localRouteTotal, "localRouteTotal");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(localBridgeTotal, "localBridgeTotal");
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(localTotal, "localTotal");
        this.routeResponse = routeResponse;
        this.route = route;
        this.localRouteTotal = localRouteTotal;
        this.bridge = bridge;
        this.localBridgeTotal = localBridgeTotal;
        this.initial = initial;
        this.localTotal = localTotal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UiFields copy$default(UiFields uiFields, PrepareResponseAvailable prepareResponseAvailable, List list, Amount amount, List list2, Amount amount2, TxnDetails txnDetails, Amount amount3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            prepareResponseAvailable = uiFields.routeResponse;
        }
        if ((i10 & 2) != 0) {
            list = uiFields.route;
        }
        if ((i10 & 4) != 0) {
            amount = uiFields.localRouteTotal;
        }
        if ((i10 & 8) != 0) {
            list2 = uiFields.bridge;
        }
        if ((i10 & 16) != 0) {
            amount2 = uiFields.localBridgeTotal;
        }
        if ((i10 & 32) != 0) {
            txnDetails = uiFields.initial;
        }
        if ((i10 & 64) != 0) {
            amount3 = uiFields.localTotal;
        }
        TxnDetails txnDetails2 = txnDetails;
        Amount amount4 = amount3;
        Amount amount5 = amount2;
        Amount amount6 = amount;
        return uiFields.copy(prepareResponseAvailable, list, amount6, list2, amount5, txnDetails2, amount4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PrepareResponseAvailable getRouteResponse() {
        return this.routeResponse;
    }

    @NotNull
    public final List<Route> component2() {
        return this.route;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Amount getLocalRouteTotal() {
        return this.localRouteTotal;
    }

    @NotNull
    public final List<TransactionFee> component4() {
        return this.bridge;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Amount getLocalBridgeTotal() {
        return this.localBridgeTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TxnDetails getInitial() {
        return this.initial;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Amount getLocalTotal() {
        return this.localTotal;
    }

    @NotNull
    public final UiFields copy(@NotNull PrepareResponseAvailable routeResponse, @NotNull List<? extends Route> route, @NotNull Amount localRouteTotal, @NotNull List<TransactionFee> bridge, @NotNull Amount localBridgeTotal, @NotNull TxnDetails initial, @NotNull Amount localTotal) {
        Intrinsics.checkNotNullParameter(routeResponse, "routeResponse");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(localRouteTotal, "localRouteTotal");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(localBridgeTotal, "localBridgeTotal");
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(localTotal, "localTotal");
        return new UiFields(routeResponse, route, localRouteTotal, bridge, localBridgeTotal, initial, localTotal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiFields)) {
            return false;
        }
        UiFields uiFields = (UiFields) other;
        return Intrinsics.areEqual(this.routeResponse, uiFields.routeResponse) && Intrinsics.areEqual(this.route, uiFields.route) && Intrinsics.areEqual(this.localRouteTotal, uiFields.localRouteTotal) && Intrinsics.areEqual(this.bridge, uiFields.bridge) && Intrinsics.areEqual(this.localBridgeTotal, uiFields.localBridgeTotal) && Intrinsics.areEqual(this.initial, uiFields.initial) && Intrinsics.areEqual(this.localTotal, uiFields.localTotal);
    }

    @NotNull
    public final List<TransactionFee> getBridge() {
        return this.bridge;
    }

    @NotNull
    public final TxnDetails getInitial() {
        return this.initial;
    }

    @NotNull
    public final Amount getLocalBridgeTotal() {
        return this.localBridgeTotal;
    }

    @NotNull
    public final Amount getLocalRouteTotal() {
        return this.localRouteTotal;
    }

    @NotNull
    public final Amount getLocalTotal() {
        return this.localTotal;
    }

    @NotNull
    public final List<Route> getRoute() {
        return this.route;
    }

    @NotNull
    public final PrepareResponseAvailable getRouteResponse() {
        return this.routeResponse;
    }

    public int hashCode() {
        return (((((((((((this.routeResponse.hashCode() * 31) + this.route.hashCode()) * 31) + this.localRouteTotal.hashCode()) * 31) + this.bridge.hashCode()) * 31) + this.localBridgeTotal.hashCode()) * 31) + this.initial.hashCode()) * 31) + this.localTotal.hashCode();
    }

    public final void setBridge(@NotNull List<TransactionFee> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bridge = list;
    }

    public final void setInitial(@NotNull TxnDetails txnDetails) {
        Intrinsics.checkNotNullParameter(txnDetails, "<set-?>");
        this.initial = txnDetails;
    }

    public final void setLocalBridgeTotal(@NotNull Amount amount) {
        Intrinsics.checkNotNullParameter(amount, "<set-?>");
        this.localBridgeTotal = amount;
    }

    public final void setLocalRouteTotal(@NotNull Amount amount) {
        Intrinsics.checkNotNullParameter(amount, "<set-?>");
        this.localRouteTotal = amount;
    }

    public final void setLocalTotal(@NotNull Amount amount) {
        Intrinsics.checkNotNullParameter(amount, "<set-?>");
        this.localTotal = amount;
    }

    public final void setRoute(@NotNull List<? extends Route> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.route = list;
    }

    public final void setRouteResponse(@NotNull PrepareResponseAvailable prepareResponseAvailable) {
        Intrinsics.checkNotNullParameter(prepareResponseAvailable, "<set-?>");
        this.routeResponse = prepareResponseAvailable;
    }

    @NotNull
    public String toString() {
        return "UiFields(routeResponse=" + this.routeResponse + ", route=" + this.route + ", localRouteTotal=" + this.localRouteTotal + ", bridge=" + this.bridge + ", localBridgeTotal=" + this.localBridgeTotal + ", initial=" + this.initial + ", localTotal=" + this.localTotal + ")";
    }
}
