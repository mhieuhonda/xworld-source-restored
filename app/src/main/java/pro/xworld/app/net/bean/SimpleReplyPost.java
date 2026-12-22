package pro.xworld.app.net.bean;

import a2.k;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lpro/xworld/app/net/bean/SimpleReplyPost;", "", ShareConstants.RESULT_POST_ID, "", "replierInfo", "Lpro/xworld/app/net/bean/PosterInfo;", "postSummary", "Lpro/xworld/app/net/bean/PostSummary;", "interaction", "Lpro/xworld/app/net/bean/Interaction;", "<init>", "(JLpro/xworld/app/net/bean/PosterInfo;Lpro/xworld/app/net/bean/PostSummary;Lpro/xworld/app/net/bean/Interaction;)V", "getPostId", "()J", "getReplierInfo", "()Lpro/xworld/app/net/bean/PosterInfo;", "getPostSummary", "()Lpro/xworld/app/net/bean/PostSummary;", "getInteraction", "()Lpro/xworld/app/net/bean/Interaction;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SimpleReplyPost {

    @SerializedName("interaction")
    private final Interaction interaction;

    @SerializedName(ShareConstants.WEB_DIALOG_RESULT_PARAM_POST_ID)
    private final long postId;

    @SerializedName("post_summary")
    private final PostSummary postSummary;

    @SerializedName("poster")
    private final PosterInfo replierInfo;

    public SimpleReplyPost(long j10, PosterInfo posterInfo, PostSummary postSummary, Interaction interaction) {
        this.postId = j10;
        this.replierInfo = posterInfo;
        this.postSummary = postSummary;
        this.interaction = interaction;
    }

    public static /* synthetic */ SimpleReplyPost copy$default(SimpleReplyPost simpleReplyPost, long j10, PosterInfo posterInfo, PostSummary postSummary, Interaction interaction, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = simpleReplyPost.postId;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            posterInfo = simpleReplyPost.replierInfo;
        }
        PosterInfo posterInfo2 = posterInfo;
        if ((i10 & 4) != 0) {
            postSummary = simpleReplyPost.postSummary;
        }
        PostSummary postSummary2 = postSummary;
        if ((i10 & 8) != 0) {
            interaction = simpleReplyPost.interaction;
        }
        return simpleReplyPost.copy(j11, posterInfo2, postSummary2, interaction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPostId() {
        return this.postId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PosterInfo getReplierInfo() {
        return this.replierInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PostSummary getPostSummary() {
        return this.postSummary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Interaction getInteraction() {
        return this.interaction;
    }

    @NotNull
    public final SimpleReplyPost copy(long postId, PosterInfo replierInfo, PostSummary postSummary, Interaction interaction) {
        return new SimpleReplyPost(postId, replierInfo, postSummary, interaction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleReplyPost)) {
            return false;
        }
        SimpleReplyPost simpleReplyPost = (SimpleReplyPost) other;
        return this.postId == simpleReplyPost.postId && Intrinsics.areEqual(this.replierInfo, simpleReplyPost.replierInfo) && Intrinsics.areEqual(this.postSummary, simpleReplyPost.postSummary) && Intrinsics.areEqual(this.interaction, simpleReplyPost.interaction);
    }

    public final Interaction getInteraction() {
        return this.interaction;
    }

    public final long getPostId() {
        return this.postId;
    }

    public final PostSummary getPostSummary() {
        return this.postSummary;
    }

    public final PosterInfo getReplierInfo() {
        return this.replierInfo;
    }

    public int hashCode() {
        int iA = k.a(this.postId) * 31;
        PosterInfo posterInfo = this.replierInfo;
        int iHashCode = (iA + (posterInfo == null ? 0 : posterInfo.hashCode())) * 31;
        PostSummary postSummary = this.postSummary;
        int iHashCode2 = (iHashCode + (postSummary == null ? 0 : postSummary.hashCode())) * 31;
        Interaction interaction = this.interaction;
        return iHashCode2 + (interaction != null ? interaction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SimpleReplyPost(postId=" + this.postId + ", replierInfo=" + this.replierInfo + ", postSummary=" + this.postSummary + ", interaction=" + this.interaction + ')';
    }
}
