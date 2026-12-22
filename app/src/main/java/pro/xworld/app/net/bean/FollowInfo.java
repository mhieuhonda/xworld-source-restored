package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lpro/xworld/app/net/bean/FollowInfo;", "", "followedCnt", "", "followingCnt", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getFollowedCnt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFollowingCnt", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lpro/xworld/app/net/bean/FollowInfo;", "equals", "", "other", "hashCode", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FollowInfo {

    @SerializedName("followed_cnt")
    private final Integer followedCnt;

    @SerializedName("following_cnt")
    private final Integer followingCnt;

    public FollowInfo(Integer num, Integer num2) {
        this.followedCnt = num;
        this.followingCnt = num2;
    }

    public static /* synthetic */ FollowInfo copy$default(FollowInfo followInfo, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = followInfo.followedCnt;
        }
        if ((i10 & 2) != 0) {
            num2 = followInfo.followingCnt;
        }
        return followInfo.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getFollowedCnt() {
        return this.followedCnt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getFollowingCnt() {
        return this.followingCnt;
    }

    @NotNull
    public final FollowInfo copy(Integer followedCnt, Integer followingCnt) {
        return new FollowInfo(followedCnt, followingCnt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowInfo)) {
            return false;
        }
        FollowInfo followInfo = (FollowInfo) other;
        return Intrinsics.areEqual(this.followedCnt, followInfo.followedCnt) && Intrinsics.areEqual(this.followingCnt, followInfo.followingCnt);
    }

    public final Integer getFollowedCnt() {
        return this.followedCnt;
    }

    public final Integer getFollowingCnt() {
        return this.followingCnt;
    }

    public int hashCode() {
        Integer num = this.followedCnt;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.followingCnt;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FollowInfo(followedCnt=" + this.followedCnt + ", followingCnt=" + this.followingCnt + ')';
    }
}
