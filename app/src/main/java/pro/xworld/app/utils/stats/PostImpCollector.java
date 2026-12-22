package pro.xworld.app.utils.stats;

import com.xb.library.stats.StatsEvent;
import com.xb.library.stats.StatsHelper;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class PostImpCollector {
    private static final String TAG = "PostImpCollector";
    private static PostImpCollector sInstance;
    private long lastUploadTs;
    private List<StatsEvent> mCollectedEvents = new CopyOnWriteArrayList();

    private PostImpCollector() {
    }

    public static PostImpCollector getInstance() {
        if (sInstance == null) {
            sInstance = new PostImpCollector();
        }
        return sInstance;
    }

    public void addImpEvent(StatsEvent statsEvent) {
        Objects.toString(statsEvent);
        this.mCollectedEvents.add(statsEvent);
    }

    public void onCollectEnd() {
        boolean z10 = System.currentTimeMillis() - this.lastUploadTs >= RemoteConfigHelper.getArticleImpConfig().getUploadInterval();
        if (this.mCollectedEvents.size() > 0 && z10) {
            StatsHelper.asyncUploadStats((StatsEvent[]) this.mCollectedEvents.toArray(new StatsEvent[0]));
            this.lastUploadTs = System.currentTimeMillis();
        }
        this.mCollectedEvents.clear();
    }
}
