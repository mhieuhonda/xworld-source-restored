package pro.xworld.app.net.bean.rich;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class RichOtherContent extends RichContent {

    @SerializedName("d")
    private RichOther data;

    public static class RichOther {

        @SerializedName("s")
        private RichOtherStyle style;

        public RichOtherStyle getStyle() {
            return this.style;
        }

        public void setStyle(RichOtherStyle richOtherStyle) {
            this.style = richOtherStyle;
        }
    }

    public enum RichOtherStyle {
        BR,
        HR
    }

    public RichOther getData() {
        return this.data;
    }

    public void setData(RichOther richOther) {
        this.data = richOther;
    }
}
