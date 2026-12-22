package pro.xworld.app.net.bean;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.bean.rich.RichContent;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lpro/xworld/app/net/bean/PostContent;", "", "cfmtVersion", "", "title", FirebaseAnalytics.Param.CONTENT, "", "Lpro/xworld/app/net/bean/rich/RichContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCfmtVersion", "()Ljava/lang/String;", "getTitle", "getContent", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PostContent {

    @SerializedName("cfmt_version")
    private final String cfmtVersion;

    @SerializedName(FirebaseAnalytics.Param.CONTENT)
    private final List<RichContent> content;

    @SerializedName("title")
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public PostContent(String str, String str2, List<? extends RichContent> list) {
        this.cfmtVersion = str;
        this.title = str2;
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostContent copy$default(PostContent postContent, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = postContent.cfmtVersion;
        }
        if ((i10 & 2) != 0) {
            str2 = postContent.title;
        }
        if ((i10 & 4) != 0) {
            list = postContent.content;
        }
        return postContent.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCfmtVersion() {
        return this.cfmtVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<RichContent> component3() {
        return this.content;
    }

    @NotNull
    public final PostContent copy(String cfmtVersion, String title, List<? extends RichContent> content) {
        return new PostContent(cfmtVersion, title, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostContent)) {
            return false;
        }
        PostContent postContent = (PostContent) other;
        return Intrinsics.areEqual(this.cfmtVersion, postContent.cfmtVersion) && Intrinsics.areEqual(this.title, postContent.title) && Intrinsics.areEqual(this.content, postContent.content);
    }

    public final String getCfmtVersion() {
        return this.cfmtVersion;
    }

    public final List<RichContent> getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.cfmtVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<RichContent> list = this.content;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostContent(cfmtVersion=" + this.cfmtVersion + ", title=" + this.title + ", content=" + this.content + ')';
    }
}
