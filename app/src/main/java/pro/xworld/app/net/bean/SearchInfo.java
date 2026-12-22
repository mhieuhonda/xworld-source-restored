package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import com.vk.silentauth.SilentAuthInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.notify.NoticMsg;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lpro/xworld/app/net/bean/SearchInfo;", "", NoticMsg.NOTIC_DIRECTION_TASK, "Lpro/xworld/app/net/bean/RcmdList;", "post", "Lpro/xworld/app/net/bean/Post;", "poster", "", "Lpro/xworld/app/net/bean/AttentionInfo;", "<init>", "(Lpro/xworld/app/net/bean/RcmdList;Lpro/xworld/app/net/bean/Post;Ljava/util/List;)V", "getTask", "()Lpro/xworld/app/net/bean/RcmdList;", "getPost", "()Lpro/xworld/app/net/bean/Post;", "getPoster", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchInfo {

    @SerializedName("post")
    private final Post post;

    @SerializedName(SilentAuthInfo.KEY_USER)
    private final List<AttentionInfo> poster;

    @SerializedName("game")
    private final RcmdList task;

    public SearchInfo(RcmdList rcmdList, Post post, List<AttentionInfo> list) {
        this.task = rcmdList;
        this.post = post;
        this.poster = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchInfo copy$default(SearchInfo searchInfo, RcmdList rcmdList, Post post, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            rcmdList = searchInfo.task;
        }
        if ((i10 & 2) != 0) {
            post = searchInfo.post;
        }
        if ((i10 & 4) != 0) {
            list = searchInfo.poster;
        }
        return searchInfo.copy(rcmdList, post, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RcmdList getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Post getPost() {
        return this.post;
    }

    public final List<AttentionInfo> component3() {
        return this.poster;
    }

    @NotNull
    public final SearchInfo copy(RcmdList task, Post post, List<AttentionInfo> poster) {
        return new SearchInfo(task, post, poster);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchInfo)) {
            return false;
        }
        SearchInfo searchInfo = (SearchInfo) other;
        return Intrinsics.areEqual(this.task, searchInfo.task) && Intrinsics.areEqual(this.post, searchInfo.post) && Intrinsics.areEqual(this.poster, searchInfo.poster);
    }

    public final Post getPost() {
        return this.post;
    }

    public final List<AttentionInfo> getPoster() {
        return this.poster;
    }

    public final RcmdList getTask() {
        return this.task;
    }

    public int hashCode() {
        RcmdList rcmdList = this.task;
        int iHashCode = (rcmdList == null ? 0 : rcmdList.hashCode()) * 31;
        Post post = this.post;
        int iHashCode2 = (iHashCode + (post == null ? 0 : post.hashCode())) * 31;
        List<AttentionInfo> list = this.poster;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchInfo(task=" + this.task + ", post=" + this.post + ", poster=" + this.poster + ')';
    }

    public /* synthetic */ SearchInfo(RcmdList rcmdList, Post post, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : rcmdList, (i10 & 2) != 0 ? null : post, list);
    }
}
