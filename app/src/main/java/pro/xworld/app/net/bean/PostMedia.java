package pro.xworld.app.net.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 L2\u00020\u0001:\u0001LB\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0010\u0010\u0014J\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u000205J\u0006\u00107\u001a\u000205J\u0006\u00108\u001a\u000205J\u0018\u00109\u001a\u00020:2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u000bH\u0016J\b\u0010<\u001a\u00020\u000bH\u0016J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tHÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\u0017\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000fHÆ\u0003J\u0081\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000fHÆ\u0001J\u0013\u0010G\u001a\u0002052\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020\u000bHÖ\u0001J\t\u0010K\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R\u001e\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R,\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006M"}, d2 = {"Lpro/xworld/app/net/bean/PostMedia;", "Landroid/os/Parcelable;", "type", "Lpro/xworld/app/net/bean/MediaType;", "cover", "", "url", "origin", "standbyUrl", "", "h", "", "w", "duration", "headers", "", "<init>", "(Lpro/xworld/app/net/bean/MediaType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIILjava/util/Map;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getType", "()Lpro/xworld/app/net/bean/MediaType;", "setType", "(Lpro/xworld/app/net/bean/MediaType;)V", "getCover", "()Ljava/lang/String;", "setCover", "(Ljava/lang/String;)V", "getUrl", "setUrl", "getOrigin", "setOrigin", "getStandbyUrl", "()Ljava/util/List;", "setStandbyUrl", "(Ljava/util/List;)V", "getH", "()I", "setH", "(I)V", "getW", "setW", "getDuration", "setDuration", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getCoverThumb", "getWHRatio", "", "isLongPic", "", "isGif", "isMp4Gif", "isVideo", "writeToParcel", "", PushMessagingService.KEY_FLAGS, "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Post.kt\npro/xworld/app/net/bean/PostMedia\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,575:1\n216#2,2:576\n*S KotlinDebug\n*F\n+ 1 Post.kt\npro/xworld/app/net/bean/PostMedia\n*L\n399#1:576,2\n*E\n"})
public final /* data */ class PostMedia implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("cover")
    private String cover;

    @SerializedName("duration")
    private int duration;

    @SerializedName("h")
    private int h;

    @SerializedName("headers")
    private Map<String, String> headers;

    @SerializedName("origin")
    private String origin;

    @SerializedName("standby_url")
    private List<String> standbyUrl;

    @SerializedName("type")
    private MediaType type;

    @SerializedName("url")
    private String url;

    @SerializedName("w")
    private int w;

    /* JADX INFO: renamed from: pro.xworld.app.net.bean.PostMedia$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lpro/xworld/app/net/bean/PostMedia$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lpro/xworld/app/net/bean/PostMedia;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lpro/xworld/app/net/bean/PostMedia;", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<PostMedia> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public PostMedia createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PostMedia(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public PostMedia[] newArray(int size) {
            return new PostMedia[size];
        }
    }

    public PostMedia() {
        this(null, null, null, null, null, 0, 0, 0, null, UnixStat.DEFAULT_LINK_PERM, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostMedia copy$default(PostMedia postMedia, MediaType mediaType, String str, String str2, String str3, List list, int i10, int i11, int i12, Map map, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            mediaType = postMedia.type;
        }
        if ((i13 & 2) != 0) {
            str = postMedia.cover;
        }
        if ((i13 & 4) != 0) {
            str2 = postMedia.url;
        }
        if ((i13 & 8) != 0) {
            str3 = postMedia.origin;
        }
        if ((i13 & 16) != 0) {
            list = postMedia.standbyUrl;
        }
        if ((i13 & 32) != 0) {
            i10 = postMedia.h;
        }
        if ((i13 & 64) != 0) {
            i11 = postMedia.w;
        }
        if ((i13 & 128) != 0) {
            i12 = postMedia.duration;
        }
        if ((i13 & 256) != 0) {
            map = postMedia.headers;
        }
        int i14 = i12;
        Map map2 = map;
        int i15 = i10;
        int i16 = i11;
        List list2 = list;
        String str4 = str2;
        return postMedia.copy(mediaType, str, str4, str3, list2, i15, i16, i14, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    public final List<String> component5() {
        return this.standbyUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getW() {
        return this.w;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    public final Map<String, String> component9() {
        return this.headers;
    }

    @NotNull
    public final PostMedia copy(MediaType type, String cover, String url, String origin, List<String> standbyUrl, int h10, int w10, int duration, Map<String, String> headers) {
        return new PostMedia(type, cover, url, origin, standbyUrl, h10, w10, duration, headers);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostMedia)) {
            return false;
        }
        PostMedia postMedia = (PostMedia) other;
        return this.type == postMedia.type && Intrinsics.areEqual(this.cover, postMedia.cover) && Intrinsics.areEqual(this.url, postMedia.url) && Intrinsics.areEqual(this.origin, postMedia.origin) && Intrinsics.areEqual(this.standbyUrl, postMedia.standbyUrl) && this.h == postMedia.h && this.w == postMedia.w && this.duration == postMedia.duration && Intrinsics.areEqual(this.headers, postMedia.headers);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCoverThumb() {
        return this.cover;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getH() {
        return this.h;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final List<String> getStandbyUrl() {
        return this.standbyUrl;
    }

    public final MediaType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getW() {
        return this.w;
    }

    public final float getWHRatio() {
        int i10;
        int i11 = this.w;
        if (i11 <= 0 || (i10 = this.h) <= 0) {
            return 0.0f;
        }
        return i11 / i10;
    }

    public int hashCode() {
        MediaType mediaType = this.type;
        int iHashCode = (mediaType == null ? 0 : mediaType.hashCode()) * 31;
        String str = this.cover;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.origin;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.standbyUrl;
        int iHashCode5 = (((((((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.h) * 31) + this.w) * 31) + this.duration) * 31;
        Map<String, String> map = this.headers;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final boolean isGif() {
        return MediaType.GIF == this.type;
    }

    public final boolean isLongPic() {
        return false;
    }

    public final boolean isMp4Gif() {
        return MediaType.MP4_GIF == this.type;
    }

    public final boolean isVideo() {
        return MediaType.VIDEO == this.type;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setDuration(int i10) {
        this.duration = i10;
    }

    public final void setH(int i10) {
        this.h = i10;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setOrigin(String str) {
        this.origin = str;
    }

    public final void setStandbyUrl(List<String> list) {
        this.standbyUrl = list;
    }

    public final void setType(MediaType mediaType) {
        this.type = mediaType;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setW(int i10) {
        this.w = i10;
    }

    @NotNull
    public String toString() {
        return "PostMedia(type=" + this.type + ", cover=" + this.cover + ", url=" + this.url + ", origin=" + this.origin + ", standbyUrl=" + this.standbyUrl + ", h=" + this.h + ", w=" + this.w + ", duration=" + this.duration + ", headers=" + this.headers + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        int iOrdinal;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        MediaType mediaType = this.type;
        if (mediaType == null) {
            iOrdinal = -1;
        } else {
            Intrinsics.checkNotNull(mediaType);
            iOrdinal = mediaType.ordinal();
        }
        parcel.writeInt(iOrdinal);
        parcel.writeString(this.cover);
        parcel.writeString(this.url);
        parcel.writeString(this.origin);
        parcel.writeStringList(this.standbyUrl);
        parcel.writeInt(this.h);
        parcel.writeInt(this.w);
        parcel.writeInt(this.duration);
        Map<String, String> map = this.headers;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        Intrinsics.checkNotNull(map);
        parcel.writeInt(map.size());
        Map<String, String> map2 = this.headers;
        Intrinsics.checkNotNull(map2);
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public PostMedia(MediaType mediaType, String str, String str2, String str3, List<String> list, int i10, int i11, int i12, Map<String, String> map) {
        this.type = mediaType;
        this.cover = str;
        this.url = str2;
        this.origin = str3;
        this.standbyUrl = list;
        this.h = i10;
        this.w = i11;
        this.duration = i12;
        this.headers = map;
    }

    public /* synthetic */ PostMedia(MediaType mediaType, String str, String str2, String str3, List list, int i10, int i11, int i12, Map map, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : mediaType, (i13 & 2) != 0 ? null : str, (i13 & 4) != 0 ? null : str2, (i13 & 8) != 0 ? null : str3, (i13 & 16) != 0 ? null : list, (i13 & 32) != 0 ? 0 : i10, (i13 & 64) != 0 ? 0 : i11, (i13 & 128) != 0 ? 0 : i12, (i13 & 256) != 0 ? null : map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostMedia(@NotNull Parcel parcel) {
        this(null, null, null, null, null, 0, 0, 0, null, UnixStat.DEFAULT_LINK_PERM, null);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i10 = parcel.readInt();
        this.type = i10 == -1 ? null : MediaType.values()[i10];
        this.cover = parcel.readString();
        this.url = parcel.readString();
        this.origin = parcel.readString();
        this.standbyUrl = parcel.createStringArrayList();
        this.h = parcel.readInt();
        this.w = parcel.readInt();
        this.duration = parcel.readInt();
        int i11 = parcel.readInt();
        if (i11 > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i12 = 0; i12 < i11; i12++) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (string != null && string2 != null) {
                    linkedHashMap.put(string, string2);
                }
            }
            this.headers = linkedHashMap;
        }
    }
}
