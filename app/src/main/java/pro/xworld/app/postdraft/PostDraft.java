package pro.xworld.app.postdraft;

import pro.xworld.app.ui.postcreate.PublishTaskBean;

/* JADX INFO: loaded from: classes7.dex */
public class PostDraft {
    public static final int STATUS_PUBLISHING = 1;
    public static final int STATUS_PUBLISH_FAILED = 2;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private long f38334id;
    private long lastModified;
    private PublishTaskBean publishTaskBean;
    private int status;

    public long getId() {
        return this.f38334id;
    }

    public long getLastModified() {
        return this.lastModified;
    }

    public PublishTaskBean getPublishTaskBean() {
        return this.publishTaskBean;
    }

    public int getStatus() {
        return this.status;
    }

    public void setId(long j10) {
        this.f38334id = j10;
    }

    public void setLastModified(long j10) {
        this.lastModified = j10;
    }

    public void setPublishTaskBean(PublishTaskBean publishTaskBean) {
        this.publishTaskBean = publishTaskBean;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }
}
