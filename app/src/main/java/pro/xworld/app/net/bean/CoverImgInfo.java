package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lpro/xworld/app/net/bean/CoverImgInfo;", "", "url", "", "h", "", "w", "<init>", "(Ljava/lang/String;II)V", "getUrl", "()Ljava/lang/String;", "getH", "()I", "getW", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CoverImgInfo {

    @SerializedName("h")
    private final int h;

    @SerializedName("url")
    private final String url;

    @SerializedName("w")
    private final int w;

    public CoverImgInfo(String str, int i10, int i11) {
        this.url = str;
        this.h = i10;
        this.w = i11;
    }

    public static /* synthetic */ CoverImgInfo copy$default(CoverImgInfo coverImgInfo, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = coverImgInfo.url;
        }
        if ((i12 & 2) != 0) {
            i10 = coverImgInfo.h;
        }
        if ((i12 & 4) != 0) {
            i11 = coverImgInfo.w;
        }
        return coverImgInfo.copy(str, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getW() {
        return this.w;
    }

    @NotNull
    public final CoverImgInfo copy(String url, int h10, int w10) {
        return new CoverImgInfo(url, h10, w10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoverImgInfo)) {
            return false;
        }
        CoverImgInfo coverImgInfo = (CoverImgInfo) other;
        return Intrinsics.areEqual(this.url, coverImgInfo.url) && this.h == coverImgInfo.h && this.w == coverImgInfo.w;
    }

    public final int getH() {
        return this.h;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getW() {
        return this.w;
    }

    public int hashCode() {
        String str = this.url;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.h) * 31) + this.w;
    }

    @NotNull
    public String toString() {
        return "CoverImgInfo(url=" + this.url + ", h=" + this.h + ", w=" + this.w + ')';
    }

    public /* synthetic */ CoverImgInfo(String str, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11);
    }
}
