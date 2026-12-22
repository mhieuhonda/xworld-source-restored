package pro.xworld.app.net.bean;

import a2.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003JF\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lpro/xworld/app/net/bean/PopBean;", "", "url", "", "popId", "", "focus", "", "name", "skip", "<init>", "(Ljava/lang/String;Ljava/lang/Long;ILjava/lang/String;J)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getPopId", "()Ljava/lang/Long;", "setPopId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getFocus", "()I", "setFocus", "(I)V", "getName", "setName", "getSkip", "()J", "setSkip", "(J)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;ILjava/lang/String;J)Lpro/xworld/app/net/bean/PopBean;", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PopBean {

    @SerializedName("focus")
    private int focus;

    @SerializedName("name")
    private String name;

    @SerializedName("popup_id")
    private Long popId;

    @SerializedName("countdown_secs")
    private long skip;

    @SerializedName("task_url")
    private String url;

    public PopBean() {
        this(null, null, 0, null, 0L, 31, null);
    }

    public static /* synthetic */ PopBean copy$default(PopBean popBean, String str, Long l10, int i10, String str2, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = popBean.url;
        }
        if ((i11 & 2) != 0) {
            l10 = popBean.popId;
        }
        if ((i11 & 4) != 0) {
            i10 = popBean.focus;
        }
        if ((i11 & 8) != 0) {
            str2 = popBean.name;
        }
        if ((i11 & 16) != 0) {
            j10 = popBean.skip;
        }
        long j11 = j10;
        return popBean.copy(str, l10, i10, str2, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getPopId() {
        return this.popId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFocus() {
        return this.focus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSkip() {
        return this.skip;
    }

    @NotNull
    public final PopBean copy(String url, Long popId, int focus, String name, long skip) {
        return new PopBean(url, popId, focus, name, skip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopBean)) {
            return false;
        }
        PopBean popBean = (PopBean) other;
        return Intrinsics.areEqual(this.url, popBean.url) && Intrinsics.areEqual(this.popId, popBean.popId) && this.focus == popBean.focus && Intrinsics.areEqual(this.name, popBean.name) && this.skip == popBean.skip;
    }

    public final int getFocus() {
        return this.focus;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getPopId() {
        return this.popId;
    }

    public final long getSkip() {
        return this.skip;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.popId;
        int iHashCode2 = (((iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31) + this.focus) * 31;
        String str2 = this.name;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + k.a(this.skip);
    }

    public final void setFocus(int i10) {
        this.focus = i10;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPopId(Long l10) {
        this.popId = l10;
    }

    public final void setSkip(long j10) {
        this.skip = j10;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "PopBean(url=" + this.url + ", popId=" + this.popId + ", focus=" + this.focus + ", name=" + this.name + ", skip=" + this.skip + ')';
    }

    public PopBean(String str, Long l10, int i10, String str2, long j10) {
        this.url = str;
        this.popId = l10;
        this.focus = i10;
        this.name = str2;
        this.skip = j10;
    }

    public /* synthetic */ PopBean(String str, Long l10, int i10, String str2, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : l10, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? 3L : j10);
    }
}
