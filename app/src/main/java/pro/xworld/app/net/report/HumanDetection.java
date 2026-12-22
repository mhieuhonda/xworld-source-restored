package pro.xworld.app.net.report;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.detection.FaceDetectionActivity;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00018BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJR\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0017J\u0010\u0010!\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b!\u0010\u0015J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010*R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0017\"\u0004\b,\u0010*R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u00100R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u00106¨\u00069"}, d2 = {"Lpro/xworld/app/net/report/HumanDetection;", "Landroid/os/Parcelable;", "", "id", "type", "", FaceDetectionActivity.a.RESULT_KEY, "url", "", "expired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", PushMessagingService.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "()Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)Lpro/xworld/app/net/report/HumanDetection;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getType", "setType", "Ljava/util/List;", "getTasks", "setTasks", "(Ljava/util/List;)V", "getUrl", "setUrl", "Ljava/lang/Long;", "getExpired", "setExpired", "(Ljava/lang/Long;)V", "CREATOR", "a", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HumanDetection implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("expired_ts")
    private Long expired;

    @SerializedName("id")
    private String id;

    @SerializedName(FaceDetectionActivity.a.RESULT_KEY)
    private List<String> tasks;

    @SerializedName("type")
    private String type;

    @SerializedName("url")
    private String url;

    /* JADX INFO: renamed from: pro.xworld.app.net.report.HumanDetection$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public HumanDetection createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HumanDetection(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public HumanDetection[] newArray(int i10) {
            return new HumanDetection[i10];
        }
    }

    public HumanDetection() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HumanDetection copy$default(HumanDetection humanDetection, String str, String str2, List list, String str3, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = humanDetection.id;
        }
        if ((i10 & 2) != 0) {
            str2 = humanDetection.type;
        }
        if ((i10 & 4) != 0) {
            list = humanDetection.tasks;
        }
        if ((i10 & 8) != 0) {
            str3 = humanDetection.url;
        }
        if ((i10 & 16) != 0) {
            l10 = humanDetection.expired;
        }
        Long l11 = l10;
        List list2 = list;
        return humanDetection.copy(str, str2, list2, str3, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<String> component3() {
        return this.tasks;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getExpired() {
        return this.expired;
    }

    @NotNull
    public final HumanDetection copy(String id2, String type, List<String> tasks, String url, Long expired) {
        return new HumanDetection(id2, type, tasks, url, expired);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HumanDetection)) {
            return false;
        }
        HumanDetection humanDetection = (HumanDetection) other;
        return Intrinsics.areEqual(this.id, humanDetection.id) && Intrinsics.areEqual(this.type, humanDetection.type) && Intrinsics.areEqual(this.tasks, humanDetection.tasks) && Intrinsics.areEqual(this.url, humanDetection.url) && Intrinsics.areEqual(this.expired, humanDetection.expired);
    }

    public final Long getExpired() {
        return this.expired;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getTasks() {
        return this.tasks;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.tasks;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.expired;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    public final void setExpired(Long l10) {
        this.expired = l10;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setTasks(List<String> list) {
        this.tasks = list;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "HumanDetection(id=" + this.id + ", type=" + this.type + ", tasks=" + this.tasks + ", url=" + this.url + ", expired=" + this.expired + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.type);
        parcel.writeStringList(this.tasks);
        parcel.writeString(this.url);
        Long l10 = this.expired;
        parcel.writeLong(l10 != null ? l10.longValue() : 0L);
    }

    public HumanDetection(String str, String str2, List<String> list, String str3, Long l10) {
        this.id = str;
        this.type = str2;
        this.tasks = list;
        this.url = str3;
        this.expired = l10;
    }

    public /* synthetic */ HumanDetection(String str, String str2, List list, String str3, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : l10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HumanDetection(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), Long.valueOf(parcel.readLong()));
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
