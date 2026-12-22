package pro.xworld.app.net.bean;

import androidx.compose.animation.f;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.vk.silentauth.SilentAuthInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010D\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u001d\u0010E\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0014HÆ\u0003J\t\u0010F\u001a\u00020\u000fHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÌ\u0001\u0010K\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020\u000f2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u000e\u0010+R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R*\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u0010\u0015\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\"\"\u0004\b6\u00107R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R \u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u00107¨\u0006R"}, d2 = {"Lpro/xworld/app/net/bean/FeedsPost;", "", ShareConstants.RESULT_POST_ID, "", "sessionId", "", "postMeta", "Lpro/xworld/app/net/bean/PostMeta;", "postSummary", "Lpro/xworld/app/net/bean/PostSummary;", "interaction", "Lpro/xworld/app/net/bean/Interaction;", "poster", "Lpro/xworld/app/net/bean/PosterInfo;", "isPin", "", "coverImgInfo", "Lpro/xworld/app/net/bean/CoverImgInfo;", "products", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", TJAdUnitConstants.String.AD_IMPRESSION, "debugStr", "type", "productInfoList", "", "Lpro/xworld/app/net/bean/CPLTask;", SilentAuthInfo.KEY_UUID, "<init>", "(Ljava/lang/Long;Ljava/lang/String;Lpro/xworld/app/net/bean/PostMeta;Lpro/xworld/app/net/bean/PostSummary;Lpro/xworld/app/net/bean/Interaction;Lpro/xworld/app/net/bean/PosterInfo;Ljava/lang/Boolean;Lpro/xworld/app/net/bean/CoverImgInfo;Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getPostId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSessionId", "()Ljava/lang/String;", "getPostMeta", "()Lpro/xworld/app/net/bean/PostMeta;", "getPostSummary", "()Lpro/xworld/app/net/bean/PostSummary;", "getInteraction", "()Lpro/xworld/app/net/bean/Interaction;", "getPoster", "()Lpro/xworld/app/net/bean/PosterInfo;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCoverImgInfo", "()Lpro/xworld/app/net/bean/CoverImgInfo;", "getProducts", "()Ljava/util/ArrayList;", "getImpression", "()Z", "setImpression", "(Z)V", "getDebugStr", "setDebugStr", "(Ljava/lang/String;)V", "getType", "getProductInfoList", "()Ljava/util/List;", "getUuid", "setUuid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/Long;Ljava/lang/String;Lpro/xworld/app/net/bean/PostMeta;Lpro/xworld/app/net/bean/PostSummary;Lpro/xworld/app/net/bean/Interaction;Lpro/xworld/app/net/bean/PosterInfo;Ljava/lang/Boolean;Lpro/xworld/app/net/bean/CoverImgInfo;Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lpro/xworld/app/net/bean/FeedsPost;", "equals", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FeedsPost {

    @SerializedName("coverimg_info")
    private final CoverImgInfo coverImgInfo;

    @SerializedName("debugstr")
    private String debugStr;
    private transient boolean impression;

    @SerializedName("interaction")
    private final Interaction interaction;

    @SerializedName("is_pin")
    private final Boolean isPin;

    @SerializedName(ShareConstants.WEB_DIALOG_RESULT_PARAM_POST_ID)
    private final Long postId;

    @SerializedName("post_meta")
    private final PostMeta postMeta;

    @SerializedName("post_summary")
    private final PostSummary postSummary;

    @SerializedName("poster")
    private final PosterInfo poster;

    @SerializedName("product_info_list")
    private final List<CPLTask> productInfoList;

    @SerializedName("product_id_list")
    private final ArrayList<String> products;

    @SerializedName(TapjoyConstants.TJC_SESSION_ID)
    private final String sessionId;

    @SerializedName("type")
    private final String type;

    @SerializedName(SilentAuthInfo.KEY_UUID)
    private String uuid;

    public FeedsPost(Long l10, String str, PostMeta postMeta, PostSummary postSummary, Interaction interaction, PosterInfo posterInfo, Boolean bool, CoverImgInfo coverImgInfo, ArrayList<String> arrayList, boolean z10, String str2, String str3, List<CPLTask> list, String str4) {
        this.postId = l10;
        this.sessionId = str;
        this.postMeta = postMeta;
        this.postSummary = postSummary;
        this.interaction = interaction;
        this.poster = posterInfo;
        this.isPin = bool;
        this.coverImgInfo = coverImgInfo;
        this.products = arrayList;
        this.impression = z10;
        this.debugStr = str2;
        this.type = str3;
        this.productInfoList = list;
        this.uuid = str4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getPostId() {
        return this.postId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getImpression() {
        return this.impression;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDebugStr() {
        return this.debugStr;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<CPLTask> component13() {
        return this.productInfoList;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PostMeta getPostMeta() {
        return this.postMeta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PostSummary getPostSummary() {
        return this.postSummary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Interaction getInteraction() {
        return this.interaction;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PosterInfo getPoster() {
        return this.poster;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsPin() {
        return this.isPin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CoverImgInfo getCoverImgInfo() {
        return this.coverImgInfo;
    }

    public final ArrayList<String> component9() {
        return this.products;
    }

    @NotNull
    public final FeedsPost copy(Long postId, String sessionId, PostMeta postMeta, PostSummary postSummary, Interaction interaction, PosterInfo poster, Boolean isPin, CoverImgInfo coverImgInfo, ArrayList<String> products, boolean impression, String debugStr, String type, List<CPLTask> productInfoList, String uuid) {
        return new FeedsPost(postId, sessionId, postMeta, postSummary, interaction, poster, isPin, coverImgInfo, products, impression, debugStr, type, productInfoList, uuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedsPost)) {
            return false;
        }
        FeedsPost feedsPost = (FeedsPost) other;
        return Intrinsics.areEqual(this.postId, feedsPost.postId) && Intrinsics.areEqual(this.sessionId, feedsPost.sessionId) && Intrinsics.areEqual(this.postMeta, feedsPost.postMeta) && Intrinsics.areEqual(this.postSummary, feedsPost.postSummary) && Intrinsics.areEqual(this.interaction, feedsPost.interaction) && Intrinsics.areEqual(this.poster, feedsPost.poster) && Intrinsics.areEqual(this.isPin, feedsPost.isPin) && Intrinsics.areEqual(this.coverImgInfo, feedsPost.coverImgInfo) && Intrinsics.areEqual(this.products, feedsPost.products) && this.impression == feedsPost.impression && Intrinsics.areEqual(this.debugStr, feedsPost.debugStr) && Intrinsics.areEqual(this.type, feedsPost.type) && Intrinsics.areEqual(this.productInfoList, feedsPost.productInfoList) && Intrinsics.areEqual(this.uuid, feedsPost.uuid);
    }

    public final CoverImgInfo getCoverImgInfo() {
        return this.coverImgInfo;
    }

    public final String getDebugStr() {
        return this.debugStr;
    }

    public final boolean getImpression() {
        return this.impression;
    }

    public final Interaction getInteraction() {
        return this.interaction;
    }

    public final Long getPostId() {
        return this.postId;
    }

    public final PostMeta getPostMeta() {
        return this.postMeta;
    }

    public final PostSummary getPostSummary() {
        return this.postSummary;
    }

    public final PosterInfo getPoster() {
        return this.poster;
    }

    public final List<CPLTask> getProductInfoList() {
        return this.productInfoList;
    }

    public final ArrayList<String> getProducts() {
        return this.products;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        Long l10 = this.postId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.sessionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PostMeta postMeta = this.postMeta;
        int iHashCode3 = (iHashCode2 + (postMeta == null ? 0 : postMeta.hashCode())) * 31;
        PostSummary postSummary = this.postSummary;
        int iHashCode4 = (iHashCode3 + (postSummary == null ? 0 : postSummary.hashCode())) * 31;
        Interaction interaction = this.interaction;
        int iHashCode5 = (iHashCode4 + (interaction == null ? 0 : interaction.hashCode())) * 31;
        PosterInfo posterInfo = this.poster;
        int iHashCode6 = (iHashCode5 + (posterInfo == null ? 0 : posterInfo.hashCode())) * 31;
        Boolean bool = this.isPin;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        CoverImgInfo coverImgInfo = this.coverImgInfo;
        int iHashCode8 = (iHashCode7 + (coverImgInfo == null ? 0 : coverImgInfo.hashCode())) * 31;
        ArrayList<String> arrayList = this.products;
        int iHashCode9 = (((iHashCode8 + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + f.a(this.impression)) * 31;
        String str2 = this.debugStr;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<CPLTask> list = this.productInfoList;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.uuid;
        return iHashCode12 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Boolean isPin() {
        return this.isPin;
    }

    public final void setDebugStr(String str) {
        this.debugStr = str;
    }

    public final void setImpression(boolean z10) {
        this.impression = z10;
    }

    public final void setUuid(String str) {
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "FeedsPost(postId=" + this.postId + ", sessionId=" + this.sessionId + ", postMeta=" + this.postMeta + ", postSummary=" + this.postSummary + ", interaction=" + this.interaction + ", poster=" + this.poster + ", isPin=" + this.isPin + ", coverImgInfo=" + this.coverImgInfo + ", products=" + this.products + ", impression=" + this.impression + ", debugStr=" + this.debugStr + ", type=" + this.type + ", productInfoList=" + this.productInfoList + ", uuid=" + this.uuid + ')';
    }

    public /* synthetic */ FeedsPost(Long l10, String str, PostMeta postMeta, PostSummary postSummary, Interaction interaction, PosterInfo posterInfo, Boolean bool, CoverImgInfo coverImgInfo, ArrayList arrayList, boolean z10, String str2, String str3, List list, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(l10, str, postMeta, postSummary, interaction, posterInfo, bool, coverImgInfo, arrayList, (i10 & 512) != 0 ? false : z10, str2, str3, list, str4);
    }
}
