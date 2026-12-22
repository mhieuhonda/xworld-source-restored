package pro.xworld.app.net.bean;

import bf.a;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003Jl\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lpro/xworld/app/net/bean/Panel;", "", "name", "", TokenDetailActivity.TOKEN_LOGO, a.PATH_ATTR, "imgType", "", "width", "height", "repeatCount", "tag", "Lpro/xworld/app/net/bean/PanelTag;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lpro/xworld/app/net/bean/PanelTag;)V", "getName", "()Ljava/lang/String;", "getLogo", "getPath", "getImgType", "()I", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "getRepeatCount", "getTag", "()Lpro/xworld/app/net/bean/PanelTag;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lpro/xworld/app/net/bean/PanelTag;)Lpro/xworld/app/net/bean/Panel;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Panel {

    @SerializedName("height")
    private final Integer height;

    @SerializedName("img_type")
    private final int imgType;

    @SerializedName(TokenDetailActivity.TOKEN_LOGO)
    private final String logo;

    @SerializedName("name")
    private final String name;

    @SerializedName(a.PATH_ATTR)
    private final String path;

    @SerializedName("repeat_count")
    private final Integer repeatCount;

    @SerializedName("tag")
    private final PanelTag tag;

    @SerializedName("width")
    private final Integer width;

    public Panel(String str, String str2, String str3, int i10, Integer num, Integer num2, Integer num3, PanelTag panelTag) {
        this.name = str;
        this.logo = str2;
        this.path = str3;
        this.imgType = i10;
        this.width = num;
        this.height = num2;
        this.repeatCount = num3;
        this.tag = panelTag;
    }

    public static /* synthetic */ Panel copy$default(Panel panel, String str, String str2, String str3, int i10, Integer num, Integer num2, Integer num3, PanelTag panelTag, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = panel.name;
        }
        if ((i11 & 2) != 0) {
            str2 = panel.logo;
        }
        if ((i11 & 4) != 0) {
            str3 = panel.path;
        }
        if ((i11 & 8) != 0) {
            i10 = panel.imgType;
        }
        if ((i11 & 16) != 0) {
            num = panel.width;
        }
        if ((i11 & 32) != 0) {
            num2 = panel.height;
        }
        if ((i11 & 64) != 0) {
            num3 = panel.repeatCount;
        }
        if ((i11 & 128) != 0) {
            panelTag = panel.tag;
        }
        Integer num4 = num3;
        PanelTag panelTag2 = panelTag;
        Integer num5 = num;
        Integer num6 = num2;
        return panel.copy(str, str2, str3, i10, num5, num6, num4, panelTag2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getImgType() {
        return this.imgType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getRepeatCount() {
        return this.repeatCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PanelTag getTag() {
        return this.tag;
    }

    @NotNull
    public final Panel copy(String name, String logo, String path, int imgType, Integer width, Integer height, Integer repeatCount, PanelTag tag) {
        return new Panel(name, logo, path, imgType, width, height, repeatCount, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Panel)) {
            return false;
        }
        Panel panel = (Panel) other;
        return Intrinsics.areEqual(this.name, panel.name) && Intrinsics.areEqual(this.logo, panel.logo) && Intrinsics.areEqual(this.path, panel.path) && this.imgType == panel.imgType && Intrinsics.areEqual(this.width, panel.width) && Intrinsics.areEqual(this.height, panel.height) && Intrinsics.areEqual(this.repeatCount, panel.repeatCount) && Intrinsics.areEqual(this.tag, panel.tag);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final int getImgType() {
        return this.imgType;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getRepeatCount() {
        return this.repeatCount;
    }

    public final PanelTag getTag() {
        return this.tag;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.logo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.path;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.imgType) * 31;
        Integer num = this.width;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.repeatCount;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        PanelTag panelTag = this.tag;
        return iHashCode6 + (panelTag != null ? panelTag.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Panel(name=" + this.name + ", logo=" + this.logo + ", path=" + this.path + ", imgType=" + this.imgType + ", width=" + this.width + ", height=" + this.height + ", repeatCount=" + this.repeatCount + ", tag=" + this.tag + ')';
    }

    public /* synthetic */ Panel(String str, String str2, String str3, int i10, Integer num, Integer num2, Integer num3, PanelTag panelTag, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? 0 : i10, num, num2, num3, panelTag);
    }
}
