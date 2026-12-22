package pro.xworld.app.net.bean;

import a2.k;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0083\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u000fHÖ\u0001J\t\u0010<\u001a\u00020=HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006>"}, d2 = {"Lpro/xworld/app/net/bean/PostDetail;", "", ShareConstants.RESULT_POST_ID, "", "postMeta", "Lpro/xworld/app/net/bean/PostMeta;", "poster", "Lpro/xworld/app/net/bean/PosterInfo;", "postSummary", "Lpro/xworld/app/net/bean/PostSummary;", "postContent", "Lpro/xworld/app/net/bean/PostContent;", "interaction", "Lpro/xworld/app/net/bean/Interaction;", "followState", "", "products", "", "Lpro/xworld/app/net/bean/CPLTask;", "spInfo", "Lpro/xworld/app/net/bean/SpInfo;", "followInfo", "Lpro/xworld/app/net/bean/AttentionInfo;", "<init>", "(JLpro/xworld/app/net/bean/PostMeta;Lpro/xworld/app/net/bean/PosterInfo;Lpro/xworld/app/net/bean/PostSummary;Lpro/xworld/app/net/bean/PostContent;Lpro/xworld/app/net/bean/Interaction;ILjava/util/List;Lpro/xworld/app/net/bean/SpInfo;Lpro/xworld/app/net/bean/AttentionInfo;)V", "getPostId", "()J", "getPostMeta", "()Lpro/xworld/app/net/bean/PostMeta;", "getPoster", "()Lpro/xworld/app/net/bean/PosterInfo;", "getPostSummary", "()Lpro/xworld/app/net/bean/PostSummary;", "getPostContent", "()Lpro/xworld/app/net/bean/PostContent;", "getInteraction", "()Lpro/xworld/app/net/bean/Interaction;", "getFollowState", "()I", "getProducts", "()Ljava/util/List;", "getSpInfo", "()Lpro/xworld/app/net/bean/SpInfo;", "getFollowInfo", "()Lpro/xworld/app/net/bean/AttentionInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PostDetail {

    @SerializedName("follow_info")
    private final AttentionInfo followInfo;

    @SerializedName("follow_state")
    private final int followState;

    @SerializedName("interaction")
    private final Interaction interaction;

    @SerializedName("post_content")
    private final PostContent postContent;

    @SerializedName(ShareConstants.WEB_DIALOG_RESULT_PARAM_POST_ID)
    private final long postId;

    @SerializedName("post_meta")
    private final PostMeta postMeta;

    @SerializedName("post_summary")
    private final PostSummary postSummary;

    @SerializedName("poster")
    private final PosterInfo poster;

    @SerializedName("product_list")
    private final List<CPLTask> products;

    @SerializedName("spinfo")
    private final SpInfo spInfo;

    public PostDetail(long j10, PostMeta postMeta, PosterInfo posterInfo, PostSummary postSummary, PostContent postContent, Interaction interaction, int i10, List<CPLTask> list, SpInfo spInfo, AttentionInfo attentionInfo) {
        this.postId = j10;
        this.postMeta = postMeta;
        this.poster = posterInfo;
        this.postSummary = postSummary;
        this.postContent = postContent;
        this.interaction = interaction;
        this.followState = i10;
        this.products = list;
        this.spInfo = spInfo;
        this.followInfo = attentionInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostDetail copy$default(PostDetail postDetail, long j10, PostMeta postMeta, PosterInfo posterInfo, PostSummary postSummary, PostContent postContent, Interaction interaction, int i10, List list, SpInfo spInfo, AttentionInfo attentionInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = postDetail.postId;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            postMeta = postDetail.postMeta;
        }
        return postDetail.copy(j11, postMeta, (i11 & 4) != 0 ? postDetail.poster : posterInfo, (i11 & 8) != 0 ? postDetail.postSummary : postSummary, (i11 & 16) != 0 ? postDetail.postContent : postContent, (i11 & 32) != 0 ? postDetail.interaction : interaction, (i11 & 64) != 0 ? postDetail.followState : i10, (i11 & 128) != 0 ? postDetail.products : list, (i11 & 256) != 0 ? postDetail.spInfo : spInfo, (i11 & 512) != 0 ? postDetail.followInfo : attentionInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPostId() {
        return this.postId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AttentionInfo getFollowInfo() {
        return this.followInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PostMeta getPostMeta() {
        return this.postMeta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PosterInfo getPoster() {
        return this.poster;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PostSummary getPostSummary() {
        return this.postSummary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PostContent getPostContent() {
        return this.postContent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Interaction getInteraction() {
        return this.interaction;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFollowState() {
        return this.followState;
    }

    public final List<CPLTask> component8() {
        return this.products;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SpInfo getSpInfo() {
        return this.spInfo;
    }

    @NotNull
    public final PostDetail copy(long postId, PostMeta postMeta, PosterInfo poster, PostSummary postSummary, PostContent postContent, Interaction interaction, int followState, List<CPLTask> products, SpInfo spInfo, AttentionInfo followInfo) {
        return new PostDetail(postId, postMeta, poster, postSummary, postContent, interaction, followState, products, spInfo, followInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostDetail)) {
            return false;
        }
        PostDetail postDetail = (PostDetail) other;
        return this.postId == postDetail.postId && Intrinsics.areEqual(this.postMeta, postDetail.postMeta) && Intrinsics.areEqual(this.poster, postDetail.poster) && Intrinsics.areEqual(this.postSummary, postDetail.postSummary) && Intrinsics.areEqual(this.postContent, postDetail.postContent) && Intrinsics.areEqual(this.interaction, postDetail.interaction) && this.followState == postDetail.followState && Intrinsics.areEqual(this.products, postDetail.products) && Intrinsics.areEqual(this.spInfo, postDetail.spInfo) && Intrinsics.areEqual(this.followInfo, postDetail.followInfo);
    }

    public final AttentionInfo getFollowInfo() {
        return this.followInfo;
    }

    public final int getFollowState() {
        return this.followState;
    }

    public final Interaction getInteraction() {
        return this.interaction;
    }

    public final PostContent getPostContent() {
        return this.postContent;
    }

    public final long getPostId() {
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

    public final List<CPLTask> getProducts() {
        return this.products;
    }

    public final SpInfo getSpInfo() {
        return this.spInfo;
    }

    public int hashCode() {
        int iA = k.a(this.postId) * 31;
        PostMeta postMeta = this.postMeta;
        int iHashCode = (iA + (postMeta == null ? 0 : postMeta.hashCode())) * 31;
        PosterInfo posterInfo = this.poster;
        int iHashCode2 = (iHashCode + (posterInfo == null ? 0 : posterInfo.hashCode())) * 31;
        PostSummary postSummary = this.postSummary;
        int iHashCode3 = (iHashCode2 + (postSummary == null ? 0 : postSummary.hashCode())) * 31;
        PostContent postContent = this.postContent;
        int iHashCode4 = (iHashCode3 + (postContent == null ? 0 : postContent.hashCode())) * 31;
        Interaction interaction = this.interaction;
        int iHashCode5 = (((iHashCode4 + (interaction == null ? 0 : interaction.hashCode())) * 31) + this.followState) * 31;
        List<CPLTask> list = this.products;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        SpInfo spInfo = this.spInfo;
        int iHashCode7 = (iHashCode6 + (spInfo == null ? 0 : spInfo.hashCode())) * 31;
        AttentionInfo attentionInfo = this.followInfo;
        return iHashCode7 + (attentionInfo != null ? attentionInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostDetail(postId=" + this.postId + ", postMeta=" + this.postMeta + ", poster=" + this.poster + ", postSummary=" + this.postSummary + ", postContent=" + this.postContent + ", interaction=" + this.interaction + ", followState=" + this.followState + ", products=" + this.products + ", spInfo=" + this.spInfo + ", followInfo=" + this.followInfo + ')';
    }

    public /* synthetic */ PostDetail(long j10, PostMeta postMeta, PosterInfo posterInfo, PostSummary postSummary, PostContent postContent, Interaction interaction, int i10, List list, SpInfo spInfo, AttentionInfo attentionInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, postMeta, posterInfo, postSummary, postContent, interaction, (i11 & 64) != 0 ? 0 : i10, list, spInfo, attentionInfo);
    }
}
