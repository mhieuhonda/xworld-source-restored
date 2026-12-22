package pro.xworld.app.utils.stats;

import androidx.annotation.Keep;
import pro.xworld.app.net.bean.FeedsPost;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class RecommendFeedImp extends AppStatsEvent {
    private long baId;
    private long duration;
    private int feedStyle;
    private long postId;
    private String postType = "post";
    private int readSrc;
    private String sessionId;
    private int showType;
    private String uuid;

    public RecommendFeedImp(int i10, String str, FeedsPost feedsPost) {
        this.readSrc = i10;
        this.uuid = str;
        try {
            this.postId = feedsPost.getPostMeta().getPostId();
        } catch (NullPointerException e10) {
            this.postId = feedsPost.getPostId().longValue();
            e10.printStackTrace();
        }
        this.sessionId = feedsPost.getSessionId();
        if (feedsPost.getPostSummary() != null) {
            this.showType = feedsPost.getPostSummary().getShowType();
        }
    }

    public long getBaId() {
        return this.baId;
    }

    public long getDuration() {
        return this.duration;
    }

    @Override // com.xb.library.stats.StatsEvent
    public String getEventName() {
        return "home_feed_expose";
    }

    public int getFeedStyle() {
        return this.feedStyle;
    }

    @Override // com.xb.library.stats.StatsEvent
    public String getModule() {
        return "recommend";
    }

    public long getPostId() {
        return this.postId;
    }

    public String getPostType() {
        return this.postType;
    }

    public int getReadSrc() {
        return this.readSrc;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int getShowType() {
        return this.showType;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setBaId(long j10) {
        this.baId = j10;
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setFeedStyle(int i10) {
        this.feedStyle = i10;
    }

    public void setPostId(long j10) {
        this.postId = j10;
    }

    public void setPostType(String str) {
        this.postType = str;
    }

    public void setReadSrc(int i10) {
        this.readSrc = i10;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setShowType(int i10) {
        this.showType = i10;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        return "RecommendFeedImp(duration=" + getDuration() + ", postType=" + getPostType() + ", readSrc=" + getReadSrc() + ", baId=" + getBaId() + ", postId=" + getPostId() + ", showType=" + getShowType() + ", feedStyle=" + getFeedStyle() + ", uuid=" + getUuid() + ", sessionId=" + getSessionId() + ")";
    }
}
