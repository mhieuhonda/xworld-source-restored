package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class RichVideo {

    @SerializedName("cover")
    private RichImage cover;

    @SerializedName("duration")
    private int duration;

    @SerializedName("filesize")
    private long filesize;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("h")
    private int f38103h;

    @SerializedName("headers")
    private Map<String, String> headers;

    @SerializedName("standby_url")
    private String[] standbyUrl;

    @SerializedName("url")
    private String url;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @SerializedName("w")
    private int f38104w;

    public RichImage getCover() {
        return this.cover;
    }

    public int getDuration() {
        return this.duration;
    }

    public long getFilesize() {
        return this.filesize;
    }

    public int getH() {
        return this.f38103h;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String[] getStandbyUrl() {
        return this.standbyUrl;
    }

    public String getUrl() {
        return this.url;
    }

    public int getW() {
        return this.f38104w;
    }

    public void setCover(RichImage richImage) {
        this.cover = richImage;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setFilesize(long j10) {
        this.filesize = j10;
    }

    public void setH(int i10) {
        this.f38103h = i10;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public void setStandbyUrl(String[] strArr) {
        this.standbyUrl = strArr;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setW(int i10) {
        this.f38104w = i10;
    }
}
