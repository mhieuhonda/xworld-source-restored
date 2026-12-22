package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class RichImage {

    @SerializedName("e")
    private ImageExtra extra;

    @SerializedName("m")
    private ImageMeta medium;

    @SerializedName("o")
    private ImageMeta origin;

    @SerializedName("s")
    private ImageMeta small;

    public static class ImageExtra {

        @SerializedName("hyperlink")
        private String hyperlink;

        public String getHyperlink() {
            return this.hyperlink;
        }

        public void setHyperlink(String str) {
            this.hyperlink = str;
        }
    }

    public static class ImageMeta {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("h")
        private int f38101h;

        @SerializedName("url")
        private String url;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @SerializedName("w")
        private int f38102w;

        public int getH() {
            return this.f38101h;
        }

        public String getUrl() {
            return this.url;
        }

        public int getW() {
            return this.f38102w;
        }

        public void setH(int i10) {
            this.f38101h = i10;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setW(int i10) {
            this.f38102w = i10;
        }
    }

    public ImageExtra getExtra() {
        return this.extra;
    }

    public ImageMeta getMedium() {
        return this.medium;
    }

    public ImageMeta getOrigin() {
        return this.origin;
    }

    public ImageMeta getSmall() {
        return this.small;
    }

    public void setExtra(ImageExtra imageExtra) {
        this.extra = imageExtra;
    }

    public void setMedium(ImageMeta imageMeta) {
        this.medium = imageMeta;
    }

    public void setOrigin(ImageMeta imageMeta) {
        this.origin = imageMeta;
    }

    public void setSmall(ImageMeta imageMeta) {
        this.small = imageMeta;
    }
}
