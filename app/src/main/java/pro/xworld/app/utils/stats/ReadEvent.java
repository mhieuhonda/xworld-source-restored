package pro.xworld.app.utils.stats;

import androidx.annotation.Keep;
import com.xb.library.stats.StatsEvent;
import pro.xworld.app.net.bean.FeedsPost;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class ReadEvent extends StatsEvent {
    private long postId;
    private int readSrc;
    private String sessionId;
    private String uuid;

    public ReadEvent(int i10, String str, FeedsPost feedsPost) {
        this.readSrc = i10;
        this.uuid = str;
        this.sessionId = feedsPost.getSessionId();
        try {
            this.postId = feedsPost.getPostMeta().getPostId();
        } catch (NullPointerException e10) {
            this.postId = feedsPost.getPostId().longValue();
            e10.printStackTrace();
        }
    }

    @Override // com.xb.library.stats.StatsEvent
    public String getEventName() {
        return "post_read";
    }

    @Override // com.xb.library.stats.StatsEvent
    public String getModule() {
        return "client";
    }
}
