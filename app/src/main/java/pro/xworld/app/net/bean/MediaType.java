package pro.xworld.app.net.bean;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lpro/xworld/app/net/bean/MediaType;", "", "<init>", "(Ljava/lang/String;I)V", ShareConstants.IMAGE_URL, "MP4_GIF", "GIF", ShareConstants.VIDEO_URL, "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MediaType[] $VALUES;

    @SerializedName(RichContent.RICH_TYPE_IMAGE)
    public static final MediaType IMAGE = new MediaType(ShareConstants.IMAGE_URL, 0);

    @SerializedName("mp4gif")
    public static final MediaType MP4_GIF = new MediaType("MP4_GIF", 1);

    @SerializedName(RichContent.RICH_TYPE_GIF)
    public static final MediaType GIF = new MediaType("GIF", 2);

    @SerializedName("video")
    public static final MediaType VIDEO = new MediaType(ShareConstants.VIDEO_URL, 3);

    private static final /* synthetic */ MediaType[] $values() {
        return new MediaType[]{IMAGE, MP4_GIF, GIF, VIDEO};
    }

    static {
        MediaType[] mediaTypeArr$values = $values();
        $VALUES = mediaTypeArr$values;
        $ENTRIES = b.enumEntries(mediaTypeArr$values);
    }

    private MediaType(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }
}
