package net.mikaelzero.mojito.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lnet/mikaelzero/mojito/bean/ViewPagerBean;", "", "url", "", "targetUrl", "position", "", "showImmediately", "", "viewParams", "Lnet/mikaelzero/mojito/bean/ViewParams;", "(Ljava/lang/String;Ljava/lang/String;IZLnet/mikaelzero/mojito/bean/ViewParams;)V", "getPosition", "()I", "getShowImmediately", "()Z", "getTargetUrl", "()Ljava/lang/String;", "getUrl", "getViewParams", "()Lnet/mikaelzero/mojito/bean/ViewParams;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "mojito_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ViewPagerBean {
    private final int position;
    private final boolean showImmediately;
    private final String targetUrl;

    @NotNull
    private final String url;
    private final ViewParams viewParams;

    public ViewPagerBean(@NotNull String url, String str, int i10, boolean z10, ViewParams viewParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.targetUrl = str;
        this.position = i10;
        this.showImmediately = z10;
        this.viewParams = viewParams;
    }

    public static /* synthetic */ ViewPagerBean copy$default(ViewPagerBean viewPagerBean, String str, String str2, int i10, boolean z10, ViewParams viewParams, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = viewPagerBean.url;
        }
        if ((i11 & 2) != 0) {
            str2 = viewPagerBean.targetUrl;
        }
        if ((i11 & 4) != 0) {
            i10 = viewPagerBean.position;
        }
        if ((i11 & 8) != 0) {
            z10 = viewPagerBean.showImmediately;
        }
        if ((i11 & 16) != 0) {
            viewParams = viewPagerBean.viewParams;
        }
        ViewParams viewParams2 = viewParams;
        int i12 = i10;
        return viewPagerBean.copy(str, str2, i12, z10, viewParams2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowImmediately() {
        return this.showImmediately;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ViewParams getViewParams() {
        return this.viewParams;
    }

    @NotNull
    public final ViewPagerBean copy(@NotNull String url, String targetUrl, int position, boolean showImmediately, ViewParams viewParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new ViewPagerBean(url, targetUrl, position, showImmediately, viewParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewPagerBean)) {
            return false;
        }
        ViewPagerBean viewPagerBean = (ViewPagerBean) other;
        return Intrinsics.areEqual(this.url, viewPagerBean.url) && Intrinsics.areEqual(this.targetUrl, viewPagerBean.targetUrl) && this.position == viewPagerBean.position && this.showImmediately == viewPagerBean.showImmediately && Intrinsics.areEqual(this.viewParams, viewPagerBean.viewParams);
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getShowImmediately() {
        return this.showImmediately;
    }

    public final String getTargetUrl() {
        return this.targetUrl;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final ViewParams getViewParams() {
        return this.viewParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        String str = this.targetUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.position) * 31;
        boolean z10 = this.showImmediately;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int i10 = (iHashCode2 + r12) * 31;
        ViewParams viewParams = this.viewParams;
        return i10 + (viewParams != null ? viewParams.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ViewPagerBean(url=" + this.url + ", targetUrl=" + ((Object) this.targetUrl) + ", position=" + this.position + ", showImmediately=" + this.showImmediately + ", viewParams=" + this.viewParams + ')';
    }

    public /* synthetic */ ViewPagerBean(String str, String str2, int i10, boolean z10, ViewParams viewParams, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, i10, z10, (i11 & 16) != 0 ? null : viewParams);
    }
}
