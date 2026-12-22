package pro.xworld.app.net.bean.rich;

import com.google.gson.annotations.JsonAdapter;
import pro.xworld.app.net.bean.adapter.RichContentJsonAdapter;

/* JADX INFO: loaded from: classes7.dex */
@JsonAdapter(RichContentJsonAdapter.class)
public class RichContent {
    public static final String RICH_TYPE_GIF = "gif";
    public static final String RICH_TYPE_IMAGE = "image";
    public static final String RICH_TYPE_OTHER = "other";
    public static final String RICH_TYPE_TEXT = "text";
    public static final String RICH_TYPE_VIDEO = "video";

    public boolean isMedia() {
        return (this instanceof RichImageContent) || (this instanceof RichGifContent) || (this instanceof RichVideoContent);
    }
}
