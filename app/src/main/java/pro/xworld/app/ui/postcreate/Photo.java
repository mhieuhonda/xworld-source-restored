package pro.xworld.app.ui.postcreate;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class Photo implements Serializable {

    @SerializedName("duration")
    private long duration;

    @SerializedName("height")
    private int height;

    @SerializedName("length")
    private long length;

    @SerializedName("mime_type")
    private String mimeType;

    @SerializedName(ShareConstants.MEDIA_URI)
    private String uri;

    @SerializedName("width")
    private int width;

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public long getLength() {
        return this.length;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getUri() {
        return this.uri;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isGif() {
        return pro.xworld.app.utils.d1.isGif(this.uri) || pro.xworld.app.utils.e1.isGif(this.mimeType);
    }

    public boolean isImage() {
        return pro.xworld.app.utils.d1.isImage(this.uri) || pro.xworld.app.utils.e1.isImage(this.mimeType);
    }

    public boolean isVideo() {
        return pro.xworld.app.utils.d1.isVideo(this.uri) || pro.xworld.app.utils.e1.isVideo(this.mimeType);
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setLength(long j10) {
        this.length = j10;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
