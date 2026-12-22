package pro.xworld.app.ui.post;

import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.AttentionInfo;
import pro.xworld.app.net.bean.PostDetail;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void onFollowInfo(@NotNull AttentionInfo attentionInfo);

    void onPostDetail(@NotNull PostDetail postDetail);
}
