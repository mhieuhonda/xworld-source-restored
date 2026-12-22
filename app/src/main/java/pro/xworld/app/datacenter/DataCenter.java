package pro.xworld.app.datacenter;

import android.text.TextUtils;
import fn.b;
import pro.xworld.app.net.bean.FeedsPost;
import pro.xworld.app.net.bean.Interaction;

/* JADX INFO: loaded from: classes7.dex */
public class DataCenter {
    private static DataCenter mDataCenter;
    private ObjectObservable<Interaction> mInteractionObservable = new ObjectObservable<>();
    private ObjectObservable<FeedsPost> mPostObservable = new ObjectObservable<>();
    private final ObjectObservable1<String> mObservableTask = new ObjectObservable1<>();

    public static DataCenter getInstance() {
        synchronized (DataCenter.class) {
            try {
                if (mDataCenter == null) {
                    mDataCenter = new DataCenter();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mDataCenter;
    }

    public void notifyInteractionChanged(long j10, Interaction interaction) {
        this.mInteractionObservable.notifyChanged(j10, interaction);
    }

    public void notifyPostChanged(long j10, FeedsPost feedsPost) {
        this.mPostObservable.notifyChanged(j10, feedsPost);
    }

    public void notifyTaskChanged(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mObservableTask.notifyChanged(str, str2);
    }

    public void registerObserverInteraction(long j10, b bVar) {
        this.mInteractionObservable.registerObserver(j10, bVar);
    }

    public void registerObserverPost(long j10, b bVar) {
        this.mPostObservable.registerObserver(j10, bVar);
    }

    public void registerObserverTask(String str, b bVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mObservableTask.registerObserver(str, bVar);
    }

    public void setWith(DataCenter dataCenter) {
    }

    public void unregisterObserverInteraction(b bVar) {
        this.mInteractionObservable.unregisterObserver(bVar);
    }

    public void unregisterObserverPost(b bVar) {
        this.mPostObservable.unregisterObserver(bVar);
    }

    public void unregisterObserverTask(b bVar) {
        this.mObservableTask.unregisterObserver(bVar);
    }
}
