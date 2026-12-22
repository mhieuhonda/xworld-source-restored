package pro.xworld.app.net.bean.rich;

import com.google.gson.annotations.SerializedName;
import pro.xworld.app.net.bean.RichImage;

/* JADX INFO: loaded from: classes7.dex */
public class RichImageContent extends RichContent {

    @SerializedName("d")
    private RichImage data;

    public RichImage getData() {
        return this.data;
    }

    public void setData(RichImage richImage) {
        this.data = richImage;
    }
}
