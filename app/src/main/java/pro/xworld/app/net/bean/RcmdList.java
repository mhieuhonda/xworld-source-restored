package pro.xworld.app.net.bean;

import a2.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lpro/xworld/app/net/bean/RcmdList;", "", "title", "", "catId", "", "strategy", FirebaseAnalytics.Param.ITEMS, "", "Lpro/xworld/app/net/bean/CPLTask;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getCatId", "()J", "getStrategy", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RcmdList {

    @SerializedName("cat_id")
    private final long catId;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<CPLTask> items;

    @SerializedName("strategy")
    private final String strategy;

    @SerializedName("title")
    private final String title;

    public RcmdList(String str, long j10, String str2, List<CPLTask> list) {
        this.title = str;
        this.catId = j10;
        this.strategy = str2;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RcmdList copy$default(RcmdList rcmdList, String str, long j10, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rcmdList.title;
        }
        if ((i10 & 2) != 0) {
            j10 = rcmdList.catId;
        }
        if ((i10 & 4) != 0) {
            str2 = rcmdList.strategy;
        }
        if ((i10 & 8) != 0) {
            list = rcmdList.items;
        }
        return rcmdList.copy(str, j10, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCatId() {
        return this.catId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    public final List<CPLTask> component4() {
        return this.items;
    }

    @NotNull
    public final RcmdList copy(String title, long catId, String strategy, List<CPLTask> items) {
        return new RcmdList(title, catId, strategy, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RcmdList)) {
            return false;
        }
        RcmdList rcmdList = (RcmdList) other;
        return Intrinsics.areEqual(this.title, rcmdList.title) && this.catId == rcmdList.catId && Intrinsics.areEqual(this.strategy, rcmdList.strategy) && Intrinsics.areEqual(this.items, rcmdList.items);
    }

    public final long getCatId() {
        return this.catId;
    }

    public final List<CPLTask> getItems() {
        return this.items;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + k.a(this.catId)) * 31;
        String str2 = this.strategy;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CPLTask> list = this.items;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RcmdList(title=" + this.title + ", catId=" + this.catId + ", strategy=" + this.strategy + ", items=" + this.items + ')';
    }
}
