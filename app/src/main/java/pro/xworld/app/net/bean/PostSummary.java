package pro.xworld.app.net.bean;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0018\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JN\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u000bHÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lpro/xworld/app/net/bean/PostSummary;", "", "haveRealTitle", "", "title", "", "text", "mediaList", "", "Lpro/xworld/app/net/bean/PostMedia;", "showType", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getHaveRealTitle", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTitle", "()Ljava/lang/String;", "getText", "getMediaList", "()Ljava/util/List;", "getShowType", "()I", "getVideo", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)Lpro/xworld/app/net/bean/PostSummary;", "equals", "other", "hashCode", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Post.kt\npro/xworld/app/net/bean/PostSummary\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,575:1\n295#2,2:576\n*S KotlinDebug\n*F\n+ 1 Post.kt\npro/xworld/app/net/bean/PostSummary\n*L\n298#1:576,2\n*E\n"})
public final /* data */ class PostSummary {

    @SerializedName("have_real_title")
    private final Boolean haveRealTitle;

    @SerializedName("media_list")
    private final List<PostMedia> mediaList;

    @SerializedName("show_type")
    private final int showType;

    @SerializedName("text")
    private final String text;

    @SerializedName("title")
    private final String title;

    public PostSummary(Boolean bool, String str, String str2, List<PostMedia> list, int i10) {
        this.haveRealTitle = bool;
        this.title = str;
        this.text = str2;
        this.mediaList = list;
        this.showType = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostSummary copy$default(PostSummary postSummary, Boolean bool, String str, String str2, List list, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = postSummary.haveRealTitle;
        }
        if ((i11 & 2) != 0) {
            str = postSummary.title;
        }
        if ((i11 & 4) != 0) {
            str2 = postSummary.text;
        }
        if ((i11 & 8) != 0) {
            list = postSummary.mediaList;
        }
        if ((i11 & 16) != 0) {
            i10 = postSummary.showType;
        }
        int i12 = i10;
        String str3 = str2;
        return postSummary.copy(bool, str, str3, list, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getHaveRealTitle() {
        return this.haveRealTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<PostMedia> component4() {
        return this.mediaList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getShowType() {
        return this.showType;
    }

    @NotNull
    public final PostSummary copy(Boolean haveRealTitle, String title, String text, List<PostMedia> mediaList, int showType) {
        return new PostSummary(haveRealTitle, title, text, mediaList, showType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostSummary)) {
            return false;
        }
        PostSummary postSummary = (PostSummary) other;
        return Intrinsics.areEqual(this.haveRealTitle, postSummary.haveRealTitle) && Intrinsics.areEqual(this.title, postSummary.title) && Intrinsics.areEqual(this.text, postSummary.text) && Intrinsics.areEqual(this.mediaList, postSummary.mediaList) && this.showType == postSummary.showType;
    }

    public final Boolean getHaveRealTitle() {
        return this.haveRealTitle;
    }

    public final List<PostMedia> getMediaList() {
        return this.mediaList;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PostMedia getVideo() {
        List<PostMedia> list = this.mediaList;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((PostMedia) next).isVideo()) {
                obj = next;
                break;
            }
        }
        return (PostMedia) obj;
    }

    public int hashCode() {
        Boolean bool = this.haveRealTitle;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PostMedia> list = this.mediaList;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.showType;
    }

    @NotNull
    public String toString() {
        return "PostSummary(haveRealTitle=" + this.haveRealTitle + ", title=" + this.title + ", text=" + this.text + ", mediaList=" + this.mediaList + ", showType=" + this.showType + ')';
    }

    public /* synthetic */ PostSummary(Boolean bool, String str, String str2, List list, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, str2, list, (i11 & 16) != 0 ? 0 : i10);
    }
}
