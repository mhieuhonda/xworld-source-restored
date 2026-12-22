package io.adjoe.utils.widget.notification.htmlparser;

import com.tapjoy.TJAdUnitConstants;
import he.f;
import io.adjoe.internal.imageloader.AdjoeImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import r7.e;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018J\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "", "", TJAdUnitConstants.String.HTML, "clone", "(Ljava/lang/String;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "a", "Ljava/lang/String;", "getHtml", "()Ljava/lang/String;", "setHtml", "(Ljava/lang/String;)V", "", "b", "Ljava/lang/Integer;", "getPrimaryColor", "()Ljava/lang/Integer;", "primaryColor", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "c", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "getImageLoader", "()Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "Builder", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeHtmlParserParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public String html;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Integer primaryColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final AdjoeImageLoader imageLoader;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00002\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "", "<init>", "()V", "", TJAdUnitConstants.String.HTML, "setHtml", "(Ljava/lang/String;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "", "primaryColor", "setPrimaryColor", "(Ljava/lang/Integer;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "setImageLoader", "(Lio/adjoe/internal/imageloader/AdjoeImageLoader;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", e.DEFAULT_BUILD_METHOD, "()Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28130a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f28131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AdjoeImageLoader f28132c;

        @NotNull
        public final AdjoeHtmlParserParams build() {
            return new AdjoeHtmlParserParams(this.f28130a, this.f28131b, this.f28132c, null);
        }

        @NotNull
        public final Builder setHtml(@NotNull String html) {
            Intrinsics.checkNotNullParameter(html, "html");
            this.f28130a = z.replace$default(html, "<br />", f.LINE_SEPARATOR_UNIX, false, 4, (Object) null);
            return this;
        }

        @NotNull
        public final Builder setImageLoader(AdjoeImageLoader imageLoader) {
            this.f28132c = imageLoader;
            return this;
        }

        @NotNull
        public final Builder setPrimaryColor(Integer primaryColor) {
            this.f28131b = primaryColor;
            return this;
        }
    }

    public AdjoeHtmlParserParams(String str, Integer num, AdjoeImageLoader adjoeImageLoader) {
        this.html = str;
        this.primaryColor = num;
        this.imageLoader = adjoeImageLoader;
    }

    @NotNull
    public final AdjoeHtmlParserParams clone(@NotNull String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        return new AdjoeHtmlParserParams(html, this.primaryColor, this.imageLoader);
    }

    @NotNull
    public final String getHtml() {
        return this.html;
    }

    public final AdjoeImageLoader getImageLoader() {
        return this.imageLoader;
    }

    public final Integer getPrimaryColor() {
        return this.primaryColor;
    }

    public final void setHtml(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.html = str;
    }

    public AdjoeHtmlParserParams(String str, Integer num, AdjoeImageLoader adjoeImageLoader, DefaultConstructorMarker defaultConstructorMarker) {
        this.html = str;
        this.primaryColor = num;
        this.imageLoader = adjoeImageLoader;
    }
}
