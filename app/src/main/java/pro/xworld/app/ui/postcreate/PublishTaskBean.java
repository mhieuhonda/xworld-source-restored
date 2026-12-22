package pro.xworld.app.ui.postcreate;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import pro.xworld.app.net.bean.CPLTask;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes8.dex */
public class PublishTaskBean implements Serializable {
    private CPLTask[] apps;

    @SerializedName("contents")
    private RichContent[] contents;
    private transient long draftId;

    @SerializedName("mUploadMediaDatas")
    private Map<String, Object> mUploadMediaDatas;

    @SerializedName("media_show_type")
    private int mediaShowType;

    @SerializedName(ShareConstants.WEB_DIALOG_RESULT_PARAM_POST_ID)
    private long postId;

    @SerializedName("post_type")
    private int postType;

    @SerializedName("ref_post_id")
    private long refPostId;

    @SerializedName("rich_mode")
    private boolean richMode;

    @SerializedName("title")
    private String title;

    public CPLTask[] getApps() {
        return this.apps;
    }

    public RichContent[] getContents() {
        return this.contents;
    }

    public long getDraftId() {
        return this.draftId;
    }

    public int getMediaShowType() {
        return this.mediaShowType;
    }

    public long getPostId() {
        return this.postId;
    }

    public int getPostType() {
        return this.postType;
    }

    public long getRefPostId() {
        return this.refPostId;
    }

    public String getTitle() {
        return this.title;
    }

    public Map<String, Object> getmUploadMediaDatas() {
        return this.mUploadMediaDatas;
    }

    public boolean isRichMode() {
        return this.richMode;
    }

    public void setApps(CPLTask[] cPLTaskArr) {
        this.apps = cPLTaskArr;
    }

    public void setContents(RichContent[] richContentArr) {
        this.contents = richContentArr;
    }

    public void setDraftId(long j10) {
        this.draftId = j10;
    }

    public void setMediaShowType(int i10) {
        this.mediaShowType = i10;
    }

    public void setPostId(long j10) {
        this.postId = j10;
    }

    public void setPostType(int i10) {
        this.postType = i10;
    }

    public void setRefPostId(long j10) {
        this.refPostId = j10;
    }

    public void setRichMode(boolean z10) {
        this.richMode = z10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setmUploadMediaDatas(Map<String, Object> map) {
        this.mUploadMediaDatas = map;
    }

    public String toString() {
        return "PublishTaskBean{draftId=" + this.draftId + ", postId=" + this.postId + ", refPostId=" + this.refPostId + ", title='" + this.title + "', postType=" + this.postType + ", mediaShowType=" + this.mediaShowType + ", richMode=" + this.richMode + ", contents=" + Arrays.toString(this.contents) + ", mUploadMediaDatas=" + this.mUploadMediaDatas + ", apps=" + Arrays.toString(this.apps) + kotlinx.serialization.json.internal.b.END_OBJ;
    }
}
