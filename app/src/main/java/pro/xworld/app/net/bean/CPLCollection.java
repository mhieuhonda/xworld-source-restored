package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJb\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\u000f¨\u0006("}, d2 = {"Lpro/xworld/app/net/bean/CPLCollection;", "", "collectionId", "", "type", "", "strategy", "", "listType", "title", "coverImg", "userId", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getCollectionId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStrategy", "()Ljava/lang/String;", "getListType", "getTitle", "getCoverImg", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lpro/xworld/app/net/bean/CPLCollection;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CPLCollection {

    @SerializedName("collection_id")
    private final Long collectionId;

    @SerializedName("cover_img")
    private final String coverImg;

    @SerializedName("list_type")
    private final Integer listType;

    @SerializedName("strategy")
    private final String strategy;

    @SerializedName("title")
    private final String title;

    @SerializedName("type")
    private final Integer type;

    @SerializedName("user_id")
    private final Long userId;

    public CPLCollection(Long l10, Integer num, String str, Integer num2, String str2, String str3, Long l11) {
        this.collectionId = l10;
        this.type = num;
        this.strategy = str;
        this.listType = num2;
        this.title = str2;
        this.coverImg = str3;
        this.userId = l11;
    }

    public static /* synthetic */ CPLCollection copy$default(CPLCollection cPLCollection, Long l10, Integer num, String str, Integer num2, String str2, String str3, Long l11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = cPLCollection.collectionId;
        }
        if ((i10 & 2) != 0) {
            num = cPLCollection.type;
        }
        if ((i10 & 4) != 0) {
            str = cPLCollection.strategy;
        }
        if ((i10 & 8) != 0) {
            num2 = cPLCollection.listType;
        }
        if ((i10 & 16) != 0) {
            str2 = cPLCollection.title;
        }
        if ((i10 & 32) != 0) {
            str3 = cPLCollection.coverImg;
        }
        if ((i10 & 64) != 0) {
            l11 = cPLCollection.userId;
        }
        String str4 = str3;
        Long l12 = l11;
        String str5 = str2;
        String str6 = str;
        return cPLCollection.copy(l10, num, str6, num2, str5, str4, l12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getListType() {
        return this.listType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCoverImg() {
        return this.coverImg;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    @NotNull
    public final CPLCollection copy(Long collectionId, Integer type, String strategy, Integer listType, String title, String coverImg, Long userId) {
        return new CPLCollection(collectionId, type, strategy, listType, title, coverImg, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CPLCollection)) {
            return false;
        }
        CPLCollection cPLCollection = (CPLCollection) other;
        return Intrinsics.areEqual(this.collectionId, cPLCollection.collectionId) && Intrinsics.areEqual(this.type, cPLCollection.type) && Intrinsics.areEqual(this.strategy, cPLCollection.strategy) && Intrinsics.areEqual(this.listType, cPLCollection.listType) && Intrinsics.areEqual(this.title, cPLCollection.title) && Intrinsics.areEqual(this.coverImg, cPLCollection.coverImg) && Intrinsics.areEqual(this.userId, cPLCollection.userId);
    }

    public final Long getCollectionId() {
        return this.collectionId;
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final Integer getListType() {
        return this.listType;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        Long l10 = this.collectionId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.strategy;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.listType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverImg;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l11 = this.userId;
        return iHashCode6 + (l11 != null ? l11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CPLCollection(collectionId=" + this.collectionId + ", type=" + this.type + ", strategy=" + this.strategy + ", listType=" + this.listType + ", title=" + this.title + ", coverImg=" + this.coverImg + ", userId=" + this.userId + ')';
    }
}
