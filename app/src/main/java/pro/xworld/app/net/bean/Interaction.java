package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 ;2\u00020\u0001:\u0001;BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020!J\u000e\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020!J\u0006\u0010(\u001a\u00020!J\u000e\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020!J\u000e\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\u0000J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001cJV\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020!2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006<"}, d2 = {"Lpro/xworld/app/net/bean/Interaction;", "", "likeCnt", "", "unlikeCnt", "replyCnt", "shareCnt", "likeState", "favState", "starCnt", "", "<init>", "(IIIIIILjava/lang/Float;)V", "getLikeCnt", "()I", "setLikeCnt", "(I)V", "getUnlikeCnt", "setUnlikeCnt", "getReplyCnt", "setReplyCnt", "getShareCnt", "setShareCnt", "getLikeState", "setLikeState", "getFavState", "setFavState", "getStarCnt", "()Ljava/lang/Float;", "setStarCnt", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "isLiked", "", "setLiked", "", "liked", "isUnLiked", "setUnliked", "unliked", "isFavorited", "setFavorited", "favorited", "updateTo", "interaction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IIIIIILjava/lang/Float;)Lpro/xworld/app/net/bean/Interaction;", "equals", "other", "hashCode", "toString", "", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Interaction {
    public static final int LIKE_STATE_LIKE = 1;
    public static final int LIKE_STATE_UNLIKE = -1;

    @SerializedName("fav_state")
    private int favState;

    @SerializedName("like_cnt")
    private int likeCnt;

    @SerializedName("like_state")
    private int likeState;

    @SerializedName("reply_cnt")
    private int replyCnt;

    @SerializedName("share_cnt")
    private int shareCnt;

    @SerializedName("star_cnt")
    private Float starCnt;

    @SerializedName("unlike_cnt")
    private int unlikeCnt;

    public Interaction(int i10, int i11, int i12, int i13, int i14, int i15, Float f10) {
        this.likeCnt = i10;
        this.unlikeCnt = i11;
        this.replyCnt = i12;
        this.shareCnt = i13;
        this.likeState = i14;
        this.favState = i15;
        this.starCnt = f10;
    }

    public static /* synthetic */ Interaction copy$default(Interaction interaction, int i10, int i11, int i12, int i13, int i14, int i15, Float f10, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = interaction.likeCnt;
        }
        if ((i16 & 2) != 0) {
            i11 = interaction.unlikeCnt;
        }
        if ((i16 & 4) != 0) {
            i12 = interaction.replyCnt;
        }
        if ((i16 & 8) != 0) {
            i13 = interaction.shareCnt;
        }
        if ((i16 & 16) != 0) {
            i14 = interaction.likeState;
        }
        if ((i16 & 32) != 0) {
            i15 = interaction.favState;
        }
        if ((i16 & 64) != 0) {
            f10 = interaction.starCnt;
        }
        int i17 = i15;
        Float f11 = f10;
        int i18 = i14;
        int i19 = i12;
        return interaction.copy(i10, i11, i19, i13, i18, i17, f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLikeCnt() {
        return this.likeCnt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUnlikeCnt() {
        return this.unlikeCnt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReplyCnt() {
        return this.replyCnt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getShareCnt() {
        return this.shareCnt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLikeState() {
        return this.likeState;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFavState() {
        return this.favState;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Float getStarCnt() {
        return this.starCnt;
    }

    @NotNull
    public final Interaction copy(int likeCnt, int unlikeCnt, int replyCnt, int shareCnt, int likeState, int favState, Float starCnt) {
        return new Interaction(likeCnt, unlikeCnt, replyCnt, shareCnt, likeState, favState, starCnt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Interaction)) {
            return false;
        }
        Interaction interaction = (Interaction) other;
        return this.likeCnt == interaction.likeCnt && this.unlikeCnt == interaction.unlikeCnt && this.replyCnt == interaction.replyCnt && this.shareCnt == interaction.shareCnt && this.likeState == interaction.likeState && this.favState == interaction.favState && Intrinsics.areEqual((Object) this.starCnt, (Object) interaction.starCnt);
    }

    public final int getFavState() {
        return this.favState;
    }

    public final int getLikeCnt() {
        return this.likeCnt;
    }

    public final int getLikeState() {
        return this.likeState;
    }

    public final int getReplyCnt() {
        return this.replyCnt;
    }

    public final int getShareCnt() {
        return this.shareCnt;
    }

    public final Float getStarCnt() {
        return this.starCnt;
    }

    public final int getUnlikeCnt() {
        return this.unlikeCnt;
    }

    public int hashCode() {
        int i10 = ((((((((((this.likeCnt * 31) + this.unlikeCnt) * 31) + this.replyCnt) * 31) + this.shareCnt) * 31) + this.likeState) * 31) + this.favState) * 31;
        Float f10 = this.starCnt;
        return i10 + (f10 == null ? 0 : f10.hashCode());
    }

    public final boolean isFavorited() {
        return this.favState > 0;
    }

    public final boolean isLiked() {
        return this.likeState > 0;
    }

    public final boolean isUnLiked() {
        return this.likeState < 0;
    }

    public final void setFavState(int i10) {
        this.favState = i10;
    }

    public final void setFavorited(boolean favorited) {
        this.favState = favorited ? 1 : 0;
    }

    public final void setLikeCnt(int i10) {
        this.likeCnt = i10;
    }

    public final void setLikeState(int i10) {
        this.likeState = i10;
    }

    public final void setLiked(boolean liked) {
        if (liked) {
            this.likeState = 1;
        } else if (this.likeState > 0) {
            this.likeState = 0;
        }
    }

    public final void setReplyCnt(int i10) {
        this.replyCnt = i10;
    }

    public final void setShareCnt(int i10) {
        this.shareCnt = i10;
    }

    public final void setStarCnt(Float f10) {
        this.starCnt = f10;
    }

    public final void setUnlikeCnt(int i10) {
        this.unlikeCnt = i10;
    }

    public final void setUnliked(boolean unliked) {
        if (unliked) {
            this.likeState = -1;
        } else if (this.likeState < 0) {
            this.likeState = 0;
        }
    }

    @NotNull
    public String toString() {
        return "Interaction(likeCnt=" + this.likeCnt + ", unlikeCnt=" + this.unlikeCnt + ", replyCnt=" + this.replyCnt + ", shareCnt=" + this.shareCnt + ", likeState=" + this.likeState + ", favState=" + this.favState + ", starCnt=" + this.starCnt + ')';
    }

    public final void updateTo(@NotNull Interaction interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (this == interaction) {
            return;
        }
        this.likeCnt = interaction.likeCnt;
        this.unlikeCnt = interaction.unlikeCnt;
        this.likeState = interaction.likeState;
        this.replyCnt = interaction.replyCnt;
        this.favState = interaction.favState;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Interaction(int i10, int i11, int i12, int i13, int i14, int i15, Float f10, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        Float f11;
        int i17;
        i10 = (i16 & 1) != 0 ? 0 : i10;
        i11 = (i16 & 2) != 0 ? 0 : i11;
        i12 = (i16 & 4) != 0 ? 0 : i12;
        i13 = (i16 & 8) != 0 ? 0 : i13;
        i14 = (i16 & 16) != 0 ? 0 : i14;
        if ((i16 & 32) != 0) {
            f11 = f10;
            i17 = 0;
        } else {
            f11 = f10;
            i17 = i15;
        }
        this(i10, i11, i12, i13, i14, i17, f11);
    }
}
