package pro.xworld.app.net.bean.rich;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class RichTextContent extends RichContent {

    @SerializedName("d")
    private RichText[] data;

    @SerializedName("f")
    private RichTextFormat format;

    public static class RichText {

        @SerializedName("c")
        private String content;

        @SerializedName("e")
        private JsonObject extras;

        @SerializedName("s")
        private RichTextStyle[] styles;

        public String getContent() {
            return this.content;
        }

        public JsonObject getExtras() {
            return this.extras;
        }

        public String getHyperLink() {
            JsonObject jsonObject = this.extras;
            if (jsonObject == null) {
                return null;
            }
            try {
                return jsonObject.get("hyperlink").getAsString();
            } catch (Exception unused) {
                return null;
            }
        }

        public RichTextStyle[] getStyles() {
            return this.styles;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setExtras(JsonObject jsonObject) {
            this.extras = jsonObject;
        }

        public void setStyles(RichTextStyle[] richTextStyleArr) {
            this.styles = richTextStyleArr;
        }
    }

    public enum RichTextFormat {
        P,
        UL,
        OL,
        BLOCKQUOTE,
        ALT,
        H2
    }

    public enum RichTextStyle {
        STRONG,
        ITALIC,
        UNDERLINE,
        STRIKETHROUGH,
        HYPERLINK
    }

    public RichText[] getData() {
        return this.data;
    }

    public RichTextFormat getFormat() {
        return this.format;
    }

    public boolean isList() {
        RichTextFormat richTextFormat = RichTextFormat.UL;
        RichTextFormat richTextFormat2 = this.format;
        return richTextFormat == richTextFormat2 || RichTextFormat.OL == richTextFormat2;
    }

    public void setData(RichText[] richTextArr) {
        this.data = richTextArr;
    }

    public void setFormat(RichTextFormat richTextFormat) {
        this.format = richTextFormat;
    }
}
