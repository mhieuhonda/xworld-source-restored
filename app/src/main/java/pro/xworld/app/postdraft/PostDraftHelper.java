package pro.xworld.app.postdraft;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import pro.xworld.app.ui.postcreate.PublishTaskBean;

/* JADX INFO: loaded from: classes7.dex */
public class PostDraftHelper {
    public PostDraftHelper(Context context) {
    }

    public boolean deletePostDraft(long j10) {
        return false;
    }

    public List<PostDraft> getPostDrafs() {
        return new ArrayList();
    }

    public PostDraft getPostDraft(long j10) {
        return null;
    }

    public void resetDraftStatus() {
        for (PostDraft postDraft : getPostDrafs()) {
            if (postDraft.getStatus() != 0) {
                updateDraftStatus(postDraft.getId(), 0);
            }
        }
    }

    public long savePostDraft(long j10, PublishTaskBean publishTaskBean) {
        return 0L;
    }

    public boolean updateDraftStatus(long j10, int i10) {
        return false;
    }
}
