package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class RichGif {

    @SerializedName("cover")
    private RichImage cover;

    @SerializedName("filesize")
    private long filesize;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("h")
    private int f38099h;

    @SerializedName("url")
    private String url;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @SerializedName("w")
    private int f38100w;

    public RichImage getCover() {
        return this.cover;
    }

    public long getFilesize() {
        return this.filesize;
    }

    public int getH() {
        return this.f38099h;
    }

    public String getUrl() {
        return this.url;
    }

    public int getW() {
        return this.f38100w;
    }

    public void setCover(RichImage richImage) {
        this.cover = richImage;
    }

    public void setFilesize(long j10) {
        this.filesize = j10;
    }

    public void setH(int i10) {
        this.f38099h = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setW(int i10) {
        this.f38100w = i10;
    }
}
