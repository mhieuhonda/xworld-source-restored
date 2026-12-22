package uniffi.yttrium;

import com.facebook.share.internal.ShareConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\u0010\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Luniffi/yttrium/GetAssetsParams;", "", "account", "", "Luniffi/yttrium/Address;", ShareConstants.WEB_DIALOG_PARAM_FILTERS, "Luniffi/yttrium/GetAssetsFilters;", "(Ljava/lang/String;Luniffi/yttrium/GetAssetsFilters;)V", "getAccount", "()Ljava/lang/String;", "setAccount", "(Ljava/lang/String;)V", "getFilters", "()Luniffi/yttrium/GetAssetsFilters;", "setFilters", "(Luniffi/yttrium/GetAssetsFilters;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class GetAssetsParams {

    @NotNull
    private String account;

    @NotNull
    private GetAssetsFilters filters;

    public GetAssetsParams(@NotNull String account, @NotNull GetAssetsFilters filters) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.account = account;
        this.filters = filters;
    }

    public static /* synthetic */ GetAssetsParams copy$default(GetAssetsParams getAssetsParams, String str, GetAssetsFilters getAssetsFilters, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getAssetsParams.account;
        }
        if ((i10 & 2) != 0) {
            getAssetsFilters = getAssetsParams.filters;
        }
        return getAssetsParams.copy(str, getAssetsFilters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccount() {
        return this.account;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetAssetsFilters getFilters() {
        return this.filters;
    }

    @NotNull
    public final GetAssetsParams copy(@NotNull String account, @NotNull GetAssetsFilters filters) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new GetAssetsParams(account, filters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetAssetsParams)) {
            return false;
        }
        GetAssetsParams getAssetsParams = (GetAssetsParams) other;
        return Intrinsics.areEqual(this.account, getAssetsParams.account) && Intrinsics.areEqual(this.filters, getAssetsParams.filters);
    }

    @NotNull
    public final String getAccount() {
        return this.account;
    }

    @NotNull
    public final GetAssetsFilters getFilters() {
        return this.filters;
    }

    public int hashCode() {
        return (this.account.hashCode() * 31) + this.filters.hashCode();
    }

    public final void setAccount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.account = str;
    }

    public final void setFilters(@NotNull GetAssetsFilters getAssetsFilters) {
        Intrinsics.checkNotNullParameter(getAssetsFilters, "<set-?>");
        this.filters = getAssetsFilters;
    }

    @NotNull
    public String toString() {
        return "GetAssetsParams(account=" + this.account + ", filters=" + this.filters + ")";
    }
}
