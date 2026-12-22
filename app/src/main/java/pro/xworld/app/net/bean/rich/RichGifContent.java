package pro.xworld.app.net.bean.rich;

import com.google.gson.annotations.SerializedName;
import pro.xworld.app.net.bean.RichGif;

/* JADX INFO: loaded from: classes7.dex */
public class RichGifContent extends RichContent {

    @SerializedName("d")
    private RichGif data;

    public RichGif getData() {
        return this.data;
    }

    public void setData(RichGif richGif) {
        this.data = richGif;
    }
}
