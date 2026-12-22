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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010'J\t\u00104\u001a\u00020\u0011HÆ\u0003J\t\u00105\u001a\u00020\u0013HÆ\u0003Jz\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020\u0013HÖ\u0001J\t\u0010<\u001a\u00020\u0011HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR&\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006="}, d2 = {"Lpro/xworld/app/net/bean/ReplyPost;", "", ShareConstants.RESULT_POST_ID, "", "postMeta", "Lpro/xworld/app/net/bean/PostMeta;", "poster", "Lpro/xworld/app/net/bean/PosterInfo;", "postSummary", "Lpro/xworld/app/net/bean/PostSummary;", "replies", "", "Lpro/xworld/app/net/bean/SimpleReplyPost;", "interaction", "Lpro/xworld/app/net/bean/Interaction;", "refPostId", "refPosterName", "", "replyCnt", "", "<init>", "(JLpro/xworld/app/net/bean/PostMeta;Lpro/xworld/app/net/bean/PosterInfo;Lpro/xworld/app/net/bean/PostSummary;Ljava/util/List;Lpro/xworld/app/net/bean/Interaction;Ljava/lang/Long;Ljava/lang/String;I)V", "getPostId", "()J", "getPostMeta", "()Lpro/xworld/app/net/bean/PostMeta;", "getPoster", "()Lpro/xworld/app/net/bean/PosterInfo;", "getPostSummary", "()Lpro/xworld/app/net/bean/PostSummary;", "getReplies", "()Ljava/util/List;", "setReplies", "(Ljava/util/List;)V", "getInteraction", "()Lpro/xworld/app/net/bean/Interaction;", "setInteraction", "(Lpro/xworld/app/net/bean/Interaction;)V", "getRefPostId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRefPosterName", "()Ljava/lang/String;", "getReplyCnt", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLpro/xworld/app/net/bean/PostMeta;Lpro/xworld/app/net/bean/PosterInfo;Lpro/xworld/app/net/bean/PostSummary;Ljava/util/List;Lpro/xworld/app/net/bean/Interaction;Ljava/lang/Long;Ljava/lang/String;I)Lpro/xworld/app/net/bean/ReplyPost;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReplyPost {

    @SerializedName("interaction")
    private Interaction interaction;

    @SerializedName(ShareConstants.WEB_DIALOG_RESULT_PARAM_POST_ID)
    private final long postId;

    @SerializedName("post_meta")
    private final PostMeta postMeta;

    @SerializedName("post_summary")
    private final PostSummary postSummary;

    @SerializedName("poster")
    private final PosterInfo poster;

    @SerializedName("ref_post_id")
    private final Long refPostId;

    @SerializedName("ref_poster_name")
    @NotNull
    private final String refPosterName;

    @SerializedName("replies")
    private List<SimpleReplyPost> replies;

    @SerializedName("reply_cnt")
    private final int replyCnt;

    public ReplyPost(long j10, PostMeta postMeta, PosterInfo posterInfo, PostSummary postSummary, List<SimpleReplyPost> list, Interaction interaction, Long l10, @NotNull String refPosterName, int i10) {
        Intrinsics.checkNotNullParameter(refPosterName, "refPosterName");
        this.postId = j10;
        this.postMeta = postMeta;
        this.poster = posterInfo;
        this.postSummary = postSummary;
        this.replies = list;
        this.interaction = interaction;
        this.refPostId = l10;
        this.refPosterName = refPosterName;
        this.replyCnt = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReplyPost copy$default(ReplyPost replyPost, long j10, PostMeta postMeta, PosterInfo posterInfo, PostSummary postSummary, List list, Interaction interaction, Long l10, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = replyPost.postId;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            postMeta = replyPost.postMeta;
        }
        PostMeta postMeta2 = postMeta;
        if ((i11 & 4) != 0) {
            posterInfo = replyPost.poster;
        }
        return replyPost.copy(j11, postMeta2, posterInfo, (i11 & 8) != 0 ? replyPost.postSummary : postSummary, (i11 & 16) != 0 ? replyPost.replies : list, (i11 & 32) != 0 ? replyPost.interaction : interaction, (i11 & 64) != 0 ? replyPost.refPostId : l10, (i11 & 128) != 0 ? replyPost.refPosterName : str, (i11 & 256) != 0 ? replyPost.replyCnt : i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPostId() {
        return this.postId;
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

    public final List<SimpleReplyPost> component5() {
        return this.replies;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Interaction getInteraction() {
        return this.interaction;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getRefPostId() {
        return this.refPostId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRefPosterName() {
        return this.refPosterName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getReplyCnt() {
        return this.replyCnt;
    }

    @NotNull
    public final ReplyPost copy(long postId, PostMeta postMeta, PosterInfo poster, PostSummary postSummary, List<SimpleReplyPost> replies, Interaction interaction, Long refPostId, @NotNull String refPosterName, int replyCnt) {
        Intrinsics.checkNotNullParameter(refPosterName, "refPosterName");
        return new ReplyPost(postId, postMeta, poster, postSummary, replies, interaction, refPostId, refPosterName, replyCnt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplyPost)) {
            return false;
        }
        ReplyPost replyPost = (ReplyPost) other;
        return this.postId == replyPost.postId && Intrinsics.areEqual(this.postMeta, replyPost.postMeta) && Intrinsics.areEqual(this.poster, replyPost.poster) && Intrinsics.areEqual(this.postSummary, replyPost.postSummary) && Intrinsics.areEqual(this.replies, replyPost.replies) && Intrinsics.areEqual(this.interaction, replyPost.interaction) && Intrinsics.areEqual(this.refPostId, replyPost.refPostId) && Intrinsics.areEqual(this.refPosterName, replyPost.refPosterName) && this.replyCnt == replyPost.replyCnt;
    }

    public final Interaction getInteraction() {
        return this.interaction;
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

    public final Long getRefPostId() {
        return this.refPostId;
    }

    @NotNull
    public final String getRefPosterName() {
        return this.refPosterName;
    }

    public final List<SimpleReplyPost> getReplies() {
        return this.replies;
    }

    public final int getReplyCnt() {
        return this.replyCnt;
    }

    public int hashCode() {
        int iA = k.a(this.postId) * 31;
        PostMeta postMeta = this.postMeta;
        int iHashCode = (iA + (postMeta == null ? 0 : postMeta.hashCode())) * 31;
        PosterInfo posterInfo = this.poster;
        int iHashCode2 = (iHashCode + (posterInfo == null ? 0 : posterInfo.hashCode())) * 31;
        PostSummary postSummary = this.postSummary;
        int iHashCode3 = (iHashCode2 + (postSummary == null ? 0 : postSummary.hashCode())) * 31;
        List<SimpleReplyPost> list = this.replies;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Interaction interaction = this.interaction;
        int iHashCode5 = (iHashCode4 + (interaction == null ? 0 : interaction.hashCode())) * 31;
        Long l10 = this.refPostId;
        return ((((iHashCode5 + (l10 != null ? l10.hashCode() : 0)) * 31) + this.refPosterName.hashCode()) * 31) + this.replyCnt;
    }

    public final void setInteraction(Interaction interaction) {
        this.interaction = interaction;
    }

    public final void setReplies(List<SimpleReplyPost> list) {
        this.replies = list;
    }

    @NotNull
    public String toString() {
        return "ReplyPost(postId=" + this.postId + ", postMeta=" + this.postMeta + ", poster=" + this.poster + ", postSummary=" + this.postSummary + ", replies=" + this.replies + ", interaction=" + this.interaction + ", refPostId=" + this.refPostId + ", refPosterName=" + this.refPosterName + ", replyCnt=" + this.replyCnt + ')';
    }

    public /* synthetic */ ReplyPost(long j10, PostMeta postMeta, PosterInfo posterInfo, PostSummary postSummary, List list, Interaction interaction, Long l10, String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, postMeta, posterInfo, postSummary, list, interaction, l10, str, (i11 & 256) != 0 ? 0 : i10);
    }
}
