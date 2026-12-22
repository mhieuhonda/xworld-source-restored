package pro.xworld.app.net.bean;

import androidx.camera.video.b;
import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\"\u001a\u00020\u000bJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010*\u001a\u00020\u0005HÆ\u0003Jl\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0005HÖ\u0001J\t\u00101\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00062"}, d2 = {"Lpro/xworld/app/net/bean/ProductProgressData;", "", "taskId", "", "duration", "", "curDuration", "title", "", "titleKey", "baseBuild", "", "accBuild", ServerProtocol.DIALOG_PARAM_STATE, "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;I)V", "getTaskId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDuration", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurDuration", "getTitle", "()Ljava/lang/String;", "getTitleKey", "getBaseBuild", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAccBuild", "getState", "()I", "setState", "(I)V", "getContributeValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;I)Lpro/xworld/app/net/bean/ProductProgressData;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductProgressData {

    @SerializedName("acc_build")
    private final Double accBuild;

    @SerializedName("base_build")
    private final Double baseBuild;

    @SerializedName("cur_duration")
    private final Integer curDuration;

    @SerializedName("duration")
    private final Integer duration;

    @SerializedName(ServerProtocol.DIALOG_PARAM_STATE)
    private int state;

    @SerializedName("duration_task_id")
    private final Long taskId;

    @SerializedName("title")
    private final String title;

    @SerializedName("title_key")
    private final String titleKey;

    public ProductProgressData(Long l10, Integer num, Integer num2, String str, String str2, Double d10, Double d11, int i10) {
        this.taskId = l10;
        this.duration = num;
        this.curDuration = num2;
        this.title = str;
        this.titleKey = str2;
        this.baseBuild = d10;
        this.accBuild = d11;
        this.state = i10;
    }

    public static /* synthetic */ ProductProgressData copy$default(ProductProgressData productProgressData, Long l10, Integer num, Integer num2, String str, String str2, Double d10, Double d11, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l10 = productProgressData.taskId;
        }
        if ((i11 & 2) != 0) {
            num = productProgressData.duration;
        }
        if ((i11 & 4) != 0) {
            num2 = productProgressData.curDuration;
        }
        if ((i11 & 8) != 0) {
            str = productProgressData.title;
        }
        if ((i11 & 16) != 0) {
            str2 = productProgressData.titleKey;
        }
        if ((i11 & 32) != 0) {
            d10 = productProgressData.baseBuild;
        }
        if ((i11 & 64) != 0) {
            d11 = productProgressData.accBuild;
        }
        if ((i11 & 128) != 0) {
            i10 = productProgressData.state;
        }
        Double d12 = d11;
        int i12 = i10;
        String str3 = str2;
        Double d13 = d10;
        return productProgressData.copy(l10, num, num2, str, str3, d13, d12, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCurDuration() {
        return this.curDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getBaseBuild() {
        return this.baseBuild;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getAccBuild() {
        return this.accBuild;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @NotNull
    public final ProductProgressData copy(Long taskId, Integer duration, Integer curDuration, String title, String titleKey, Double baseBuild, Double accBuild, int state) {
        return new ProductProgressData(taskId, duration, curDuration, title, titleKey, baseBuild, accBuild, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductProgressData)) {
            return false;
        }
        ProductProgressData productProgressData = (ProductProgressData) other;
        return Intrinsics.areEqual(this.taskId, productProgressData.taskId) && Intrinsics.areEqual(this.duration, productProgressData.duration) && Intrinsics.areEqual(this.curDuration, productProgressData.curDuration) && Intrinsics.areEqual(this.title, productProgressData.title) && Intrinsics.areEqual(this.titleKey, productProgressData.titleKey) && Intrinsics.areEqual((Object) this.baseBuild, (Object) productProgressData.baseBuild) && Intrinsics.areEqual((Object) this.accBuild, (Object) productProgressData.accBuild) && this.state == productProgressData.state;
    }

    public final Double getAccBuild() {
        return this.accBuild;
    }

    public final Double getBaseBuild() {
        return this.baseBuild;
    }

    public final double getContributeValue() {
        Double d10 = this.baseBuild;
        double dDoubleValue = b.AUDIO_AMPLITUDE_NONE;
        double dDoubleValue2 = d10 != null ? d10.doubleValue() : 0.0d;
        Double d11 = this.accBuild;
        if (d11 != null) {
            dDoubleValue = d11.doubleValue();
        }
        return dDoubleValue2 + dDoubleValue;
    }

    public final Integer getCurDuration() {
        return this.curDuration;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final int getState() {
        return this.state;
    }

    public final Long getTaskId() {
        return this.taskId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public int hashCode() {
        Long l10 = this.taskId;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Integer num = this.duration;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.curDuration;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleKey;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d10 = this.baseBuild;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.accBuild;
        return ((iHashCode6 + (d11 != null ? d11.hashCode() : 0)) * 31) + this.state;
    }

    public final void setState(int i10) {
        this.state = i10;
    }

    @NotNull
    public String toString() {
        return "ProductProgressData(taskId=" + this.taskId + ", duration=" + this.duration + ", curDuration=" + this.curDuration + ", title=" + this.title + ", titleKey=" + this.titleKey + ", baseBuild=" + this.baseBuild + ", accBuild=" + this.accBuild + ", state=" + this.state + ')';
    }
}
