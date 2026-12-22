package pro.xworld.app.net.bean.rich;

import com.google.gson.annotations.SerializedName;
import pro.xworld.app.net.bean.RichVideo;

/* JADX INFO: loaded from: classes7.dex */
public class RichVideoContent extends RichContent {

    @SerializedName("d")
    private RichVideo data;

    public RichVideo getData() {
        return this.data;
    }

    public void setData(RichVideo richVideo) {
        this.data = richVideo;
    }
}
